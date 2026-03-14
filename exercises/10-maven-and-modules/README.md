# Lesson 10: Maven & Build Systems

## What is Maven?

Maven is the standard build tool for Java projects. If you've ever wondered "how do Java projects manage to use hundreds of libraries without manually downloading JAR files," the answer is Maven (or its competitor Gradle, which we won't cover here).

Maven does three things:

1. **Build automation** -- It compiles your code, runs your tests, and packages your application into a deployable artifact (a JAR or WAR file). You don't write shell scripts to do this; Maven handles it.

2. **Dependency management** -- You declare which libraries you need (e.g., "I need JUnit version 5.10.1"), and Maven downloads them, along with everything *those* libraries need, and puts them on your classpath.

3. **Project structure convention** -- Maven defines a standard directory layout. Every Maven project looks the same:

```
my-project/
  pom.xml                    # The project descriptor
  src/
    main/
      java/                  # Your application code
        com/mycompany/App.java
      resources/              # Non-code files (config, templates)
    test/
      java/                  # Your test code
        com/mycompany/AppTest.java
      resources/              # Test-specific resources
  target/                    # Build output (generated, never committed to git)
```

### Convention Over Configuration

Maven's philosophy is "convention over configuration." If you follow the standard layout, you need almost zero configuration. Put your code in `src/main/java`, your tests in `src/test/java`, and Maven just works.

This is why every Java project you'll encounter looks structurally similar. It's not coincidence -- it's Maven's conventions.

### The Maven Lifecycle

When you run a Maven command like `mvn package`, you're invoking a *lifecycle phase*. Maven has a default lifecycle with these key phases, executed in order:

| Phase       | What it does |
|-------------|-------------|
| `validate`  | Checks the project is correct and all needed info is available |
| `compile`   | Compiles the source code (`src/main/java` -> `target/classes`) |
| `test`      | Runs unit tests using a test framework (JUnit, etc.) |
| `package`   | Packages compiled code into a JAR/WAR file in `target/` |
| `verify`    | Runs integration tests and checks |
| `install`   | Copies the packaged artifact to your local Maven repository (`~/.m2/repository`) |
| `deploy`    | Copies the artifact to a remote repository for others to use |

**Key insight**: Phases are cumulative. Running `mvn package` runs validate, compile, test, AND package. Running `mvn install` runs all of the above PLUS install. You never need to run `mvn compile package` -- just `mvn package` is enough.

There's also a separate `clean` lifecycle:
- `mvn clean` -- Deletes the `target/` directory (all build output)
- `mvn clean package` -- Cleans first, then runs the full build through package

Always use `mvn clean` when you suspect stale build artifacts are causing problems.

---

## The POM File

POM stands for Project Object Model. The `pom.xml` file is Maven's configuration file -- it describes your project.

### GAV Coordinates

Every Maven artifact (library, project, plugin) is identified by three coordinates, called **GAV**:

```xml
<groupId>com.wealthfront</groupId>      <!-- Organization or project group (reverse domain) -->
<artifactId>backend-core</artifactId>    <!-- The specific project/module name -->
<version>2.3.1</version>                 <!-- The version -->
```

Think of GAV as a mailing address:
- **groupId** = city (e.g., `org.apache.commons`, `com.google.guava`)
- **artifactId** = street address (e.g., `commons-lang3`, `guava`)
- **version** = apartment number (e.g., `3.14.0`, `33.0.0-jre`)

When you depend on a library, you specify its GAV coordinates, and Maven knows exactly which JAR to download from the repository.

### Packaging Types

```xml
<packaging>jar</packaging>   <!-- Default: a Java ARchive, used for libraries and apps -->
<packaging>war</packaging>   <!-- Web ARchive: for web applications deployed to a server -->
<packaging>pom</packaging>   <!-- No compiled code: used for parent/aggregator POMs -->
```

Most projects use `jar`. Parent POMs that only exist to share configuration use `pom`.

### Properties

Properties let you define variables and reference them throughout the POM:

```xml
<properties>
    <java.version>17</java.version>
    <junit.version>5.10.1</junit.version>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
</properties>

<!-- Later, reference with ${...} -->
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>${junit.version}</version>
</dependency>
```

This is essential for keeping versions consistent. Define a version once in properties, reference it everywhere.

### Parent POMs

A POM can declare a parent, inheriting its configuration:

```xml
<parent>
    <groupId>com.wealthfront</groupId>
    <artifactId>backend-parent</artifactId>
    <version>1.0.0</version>
</parent>
```

The child inherits:
- Properties
- Dependency management (version declarations)
- Plugin configuration
- Repository declarations

This is how organizations enforce consistent builds across hundreds of projects.

---

## Dependencies

### Declaring Dependencies

To use an external library, add it to the `<dependencies>` section:

```xml
<dependencies>
    <dependency>
        <groupId>org.apache.commons</groupId>
        <artifactId>commons-lang3</artifactId>
        <version>3.14.0</version>
    </dependency>
</dependencies>
```

Maven will:
1. Check your local repository (`~/.m2/repository`) for this JAR
2. If not found, download it from Maven Central (or your configured repositories)
3. Add it to your classpath so your code can `import` classes from it

### Dependency Scopes

Not all dependencies are needed at all times. Scopes control when a dependency is available:

| Scope       | Compile classpath | Test classpath | Runtime classpath | Packaged in JAR/WAR | Use case |
|-------------|:-:|:-:|:-:|:-:|---|
| `compile`   | Yes | Yes | Yes | Yes | Default. Most dependencies. |
| `provided`  | Yes | Yes | No  | No  | Available at compile time but provided by the runtime environment (e.g., servlet API in a web container) |
| `runtime`   | No  | Yes | Yes | Yes | Not needed to compile, but needed to run (e.g., JDBC drivers) |
| `test`      | No  | Yes | No  | No  | Only for testing (JUnit, Mockito) |
| `system`    | Yes | Yes | No  | No  | Like provided, but you specify the JAR path. **Avoid this.** |

**The most common mistake**: forgetting `<scope>test</scope>` on test dependencies. If JUnit is compile-scoped, it ships with your production code.

```xml
<!-- CORRECT -->
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.1</version>
    <scope>test</scope>
</dependency>

<!-- WRONG: JUnit will be included in your production artifact -->
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.1</version>
</dependency>
```

### Transitive Dependencies

This is where Maven gets powerful -- and confusing.

If your project depends on library A, and library A depends on library B, then **your project automatically gets library B**. This is called a *transitive dependency*.

```
Your Project -> Guava 33.0.0 -> (internally uses) failureaccess 1.0.2
```

You never declared `failureaccess` in your POM, but it's on your classpath because Guava needs it. This is usually what you want.

But transitive dependencies can cause problems:

```
Your Project -> Library-X -> commons-lang3 version 3.10
Your Project -> Library-Y -> commons-lang3 version 3.14
```

Now you have a **version conflict**. Which version of commons-lang3 ends up on your classpath?

### Dependency Mediation: "Nearest Definition Wins"

Maven's rule for resolving version conflicts:

**The version declared closest to your project in the dependency tree wins.**

```
Your Project -> A -> B -> commons-lang3:3.10  (depth 3)
Your Project -> C -> commons-lang3:3.14        (depth 2)
```

Here, `commons-lang3:3.14` wins because it's at depth 2 (closer to your project) vs depth 3.

**For ties (same depth), the first one declared in your POM wins.**

```
Your Project -> A -> commons-lang3:3.10  (depth 2, declared first in POM)
Your Project -> B -> commons-lang3:3.14  (depth 2, declared second in POM)
```

Here, `commons-lang3:3.10` wins because A is declared before B in your `<dependencies>` section.

**This is a major source of bugs.** You might get an older version of a library silently, and things break at runtime with `NoSuchMethodError` or `ClassNotFoundException`.

### The Dependency Tree

To see what Maven actually resolved:

```bash
mvn dependency:tree
```

Output looks like:
```
[INFO] com.mycompany:my-app:jar:1.0.0
[INFO] +- com.google.guava:guava:jar:33.0.0-jre:compile
[INFO] |  +- com.google.guava:failureaccess:jar:1.0.2:compile
[INFO] |  +- com.google.guava:listenablefuture:jar:9999.0-empty-to-avoid-conflict-with-guava:compile
[INFO] +- org.apache.commons:commons-lang3:jar:3.14.0:compile
[INFO] +- org.junit.jupiter:junit-jupiter:jar:5.10.1:test
```

Read it like a tree:
- `+-` means a direct dependency
- `|  +-` means a transitive dependency (brought in by the parent above)
- The format is `groupId:artifactId:packaging:version:scope`

### Excluding Transitive Dependencies

When a transitive dependency causes problems, exclude it:

```xml
<dependency>
    <groupId>com.example</groupId>
    <artifactId>library-x</artifactId>
    <version>2.0.0</version>
    <exclusions>
        <exclusion>
            <groupId>org.apache.commons</groupId>
            <artifactId>commons-lang3</artifactId>
        </exclusion>
    </exclusions>
</dependency>
```

Now `library-x` won't bring in its version of commons-lang3. You'll need to declare the version you want directly in your POM.

### Optional Dependencies

A library author can mark a dependency as optional:

```xml
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.16.0</version>
    <optional>true</optional>
</dependency>
```

Optional dependencies are NOT transitive. If library A marks Jackson as optional, your project does NOT automatically get Jackson. You only get it if you explicitly declare it yourself.

This is used when a library has features that only work if you also have certain other libraries. The main library works without them, but if you add them, extra features light up.

---

## Multi-Module Projects

### Why Multi-Module?

Real-world Java applications are rarely a single project. They're split into modules for:

1. **Separation of concerns** -- `core` module has domain logic, `web` module has HTTP handling, `batch` module has scheduled jobs
2. **Shared code** -- Multiple applications share a `common` module
3. **Independent release cycles** -- The API client library releases separately from the server
4. **Build speed** -- Only rebuild changed modules, not the entire monolith
5. **Team boundaries** -- Different teams own different modules

### Project Structure

```
my-company-backend/
  pom.xml                          # Parent/aggregator POM
  backend-core/
    pom.xml                        # Child module POM
    src/main/java/...
  backend-api/
    pom.xml                        # Child module POM
    src/main/java/...
  backend-batch/
    pom.xml                        # Child module POM
    src/main/java/...
```

### Parent POM vs Aggregator POM

These are two distinct concepts that are often combined into one POM:

**Parent POM**: Provides shared configuration that child modules inherit.
```xml
<!-- Children inherit from this -->
<parent>
    <groupId>com.mycompany</groupId>
    <artifactId>my-parent</artifactId>
    <version>1.0.0</version>
</parent>
```

**Aggregator POM**: Lists modules so you can build them all at once.
```xml
<!-- Build all these modules together -->
<modules>
    <module>backend-core</module>
    <module>backend-api</module>
    <module>backend-batch</module>
</modules>
```

In most projects, the top-level POM is BOTH a parent and an aggregator. But they can be separate. A parent POM might exist in a different repository from the modules that inherit from it.

### The Parent POM

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.mycompany</groupId>
    <artifactId>my-backend</artifactId>
    <version>1.0.0-SNAPSHOT</version>
    <packaging>pom</packaging>       <!-- IMPORTANT: parent/aggregator POMs use "pom" packaging -->

    <modules>
        <module>backend-core</module>
        <module>backend-api</module>
    </modules>

    <properties>
        <java.version>17</java.version>
        <guava.version>33.0.0-jre</guava.version>
        <junit.version>5.10.1</junit.version>
    </properties>

    <dependencyManagement>
        <!-- Versions declared here, but NOT included as dependencies -->
        <dependencies>
            <dependency>
                <groupId>com.google.guava</groupId>
                <artifactId>guava</artifactId>
                <version>${guava.version}</version>
            </dependency>
        </dependencies>
    </dependencyManagement>
</project>
```

### A Child Module POM

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>com.mycompany</groupId>
        <artifactId>my-backend</artifactId>
        <version>1.0.0-SNAPSHOT</version>
    </parent>

    <artifactId>backend-core</artifactId>
    <!-- groupId and version are inherited from parent -->

    <dependencies>
        <dependency>
            <groupId>com.google.guava</groupId>
            <artifactId>guava</artifactId>
            <!-- No version! Inherited from parent's dependencyManagement -->
        </dependency>
    </dependencies>
</project>
```

### What Children Inherit From Parents

| Inherited | Example |
|-----------|---------|
| groupId | Unless overridden in child |
| version | Unless overridden in child |
| Properties | `${guava.version}` available in children |
| Dependency management | Version declarations without forcing inclusion |
| Plugin configuration | Compiler settings, test configuration, etc. |
| Repository declarations | Where to download artifacts from |

### Inter-Module Dependencies

Module B can depend on Module A:

```xml
<!-- In backend-api's pom.xml -->
<dependencies>
    <dependency>
        <groupId>com.mycompany</groupId>
        <artifactId>backend-core</artifactId>
        <version>${project.version}</version>  <!-- Same version as parent -->
    </dependency>
</dependencies>
```

Maven builds modules in dependency order. If `backend-api` depends on `backend-core`, Maven builds `backend-core` first.

---

## Dependency Management

### The `<dependencyManagement>` Section

This is one of the most confusing parts of Maven, so let's be very clear:

**`<dependencies>`** = "Include these libraries in this module."

**`<dependencyManagement>`** = "If any module in this project needs these libraries, use these versions. But don't actually include them unless a module explicitly asks."

Think of `<dependencyManagement>` as a menu. It lists available items and their prices (versions). But nobody gets food until they order (declare the dependency in their own `<dependencies>` section).

```xml
<!-- Parent POM -->
<dependencyManagement>
    <dependencies>
        <!-- This does NOT add Guava to any module -->
        <dependency>
            <groupId>com.google.guava</groupId>
            <artifactId>guava</artifactId>
            <version>33.0.0-jre</version>
        </dependency>
        <dependency>
            <groupId>org.apache.commons</groupId>
            <artifactId>commons-lang3</artifactId>
            <version>3.14.0</version>
        </dependency>
    </dependencies>
</dependencyManagement>
```

```xml
<!-- Child module: only gets Guava, NOT commons-lang3 -->
<dependencies>
    <dependency>
        <groupId>com.google.guava</groupId>
        <artifactId>guava</artifactId>
        <!-- No version needed! Parent's dependencyManagement provides it -->
    </dependency>
</dependencies>
```

### BOM (Bill of Materials)

A BOM is a special POM that ONLY contains `<dependencyManagement>`. Its purpose is to be imported by other projects to get consistent versions.

Spring Boot, AWS SDK, and Jackson all publish BOMs:

```xml
<dependencyManagement>
    <dependencies>
        <!-- Import Spring Boot's BOM -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-dependencies</artifactId>
            <version>3.2.1</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>

<!-- Now you can use any Spring Boot dependency without specifying versions -->
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
        <!-- Version comes from the BOM -->
    </dependency>
</dependencies>
```

The `<type>pom</type>` and `<scope>import</scope>` are what make this a BOM import rather than a regular dependency.

### Why This Matters

Imagine you have 50 modules. Without dependency management, each module declares its own version of Guava. Some use 32.0, some use 33.0. You get version conflicts, mysterious runtime errors, and a debugging nightmare.

With dependency management in the parent POM, you declare Guava's version ONCE. All 50 modules use the same version. Upgrading Guava means changing ONE line in ONE file.

---

## Version Resolution -- THE CRITICAL SECTION

This is the part that trips up even experienced Java developers. When Maven builds your project, it needs to decide which version of every single dependency ends up on your classpath. Here's the exact algorithm:

### Step 1: Direct Dependencies (Highest Priority)

If the module's own `<dependencies>` section declares a specific version, that version wins. Period. No negotiation.

```xml
<!-- This module WILL use Guava 32.0.0 regardless of anything else -->
<dependencies>
    <dependency>
        <groupId>com.google.guava</groupId>
        <artifactId>guava</artifactId>
        <version>32.0.0-jre</version>
    </dependency>
</dependencies>
```

Even if the parent's `<dependencyManagement>` says version 33.0.0, even if a transitive dependency brings in 31.0.0, this module uses 32.0.0.

### Step 2: Dependency Management in This Module's POM

If the module doesn't declare a version directly, Maven checks the module's own `<dependencyManagement>` section.

```xml
<!-- Module-level dependency management -->
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>com.google.guava</groupId>
            <artifactId>guava</artifactId>
            <version>33.0.0-jre</version>
        </dependency>
    </dependencies>
</dependencyManagement>

<dependencies>
    <dependency>
        <groupId>com.google.guava</groupId>
        <artifactId>guava</artifactId>
        <!-- Gets version 33.0.0-jre from dependencyManagement above -->
    </dependency>
</dependencies>
```

### Step 3: Dependency Management in Parent POM (Walks Up the Chain)

If the module's own POM doesn't have a version or dependency management entry, Maven walks up the parent POM chain, checking each parent's `<dependencyManagement>`.

```
Module POM -> Parent POM -> Grandparent POM -> ...
```

The first `<dependencyManagement>` entry found wins.

### Step 4: Transitive Dependency Mediation

If no direct declaration or dependency management entry exists anywhere in the parent chain, Maven falls back to transitive dependency mediation:

1. **Nearest definition wins**: The version at the shallowest depth in the dependency tree is chosen.
2. **First declared wins for ties**: If two paths have the same depth, the one whose top-level dependency appears first in the POM wins.

**Important subtlety**: `<dependencyManagement>` OVERRIDES transitive dependency mediation. If your parent POM declares Guava 33.0.0 in `<dependencyManagement>`, it doesn't matter that three transitive paths bring in Guava 31.0.0 -- you get 33.0.0. This is a feature: it lets you control transitive versions.

### Step 5: The Flatten Plugin

In complex multi-module builds, the published POM might not contain the resolved versions (it might contain `${project.version}` or references to parent dependency management). The **flatten-maven-plugin** solves this by creating a "flattened" POM that's published to the repository with all variables resolved and dependency management inlined.

This matters when other projects depend on your published artifacts. Without flattening, they'd need your parent POM to resolve versions. With flattening, the published POM is self-contained.

### Visual Summary

```
Priority (highest to lowest):
  1. Direct version in <dependencies>
  2. <dependencyManagement> in this module
  3. <dependencyManagement> in parent (walks up chain)
  4. Transitive mediation (nearest wins, first declared for ties)
```

---

## SNAPSHOT vs Release Versions

### What SNAPSHOT Means

A SNAPSHOT version (e.g., `1.5.0-SNAPSHOT`) means "this is a work-in-progress build that can change at any time."

```xml
<version>1.5.0-SNAPSHOT</version>  <!-- Development version, changes frequently -->
<version>1.5.0</version>           <!-- Release version, immutable forever -->
```

When Maven sees a SNAPSHOT dependency, it checks the remote repository for a newer version on every build (or based on the update policy). When it sees a release version, it downloads it once and caches it forever.

### Key Differences

| Aspect | SNAPSHOT | Release |
|--------|----------|---------|
| Changes over time? | Yes, frequently | Never |
| Cached locally? | Re-checked periodically | Cached forever |
| Safe for production? | No | Yes |
| Use during development? | Yes | For stable APIs |
| Maven Central allows? | No | Yes |

### Repository Configuration

Most organizations have separate repositories for snapshots and releases:

```xml
<repositories>
    <repository>
        <id>company-releases</id>
        <url>https://nexus.mycompany.com/repository/releases/</url>
        <releases><enabled>true</enabled></releases>
        <snapshots><enabled>false</enabled></snapshots>
    </repository>
    <repository>
        <id>company-snapshots</id>
        <url>https://nexus.mycompany.com/repository/snapshots/</url>
        <releases><enabled>false</enabled></releases>
        <snapshots>
            <enabled>true</enabled>
            <updatePolicy>always</updatePolicy>  <!-- Check for new SNAPSHOTs on every build -->
        </snapshots>
    </repository>
</repositories>
```

Update policies for snapshots:
- `always` -- Check every build (slowest, most up-to-date)
- `daily` -- Check once per day (default)
- `interval:60` -- Check every 60 minutes
- `never` -- Only use what's cached locally

### When to Use Each

**Use SNAPSHOT when:**
- You're actively developing the module
- Other modules in the same codebase depend on it
- You need consumers to automatically get your latest changes

**Use release versions when:**
- The API is stable
- Other teams or projects depend on it
- Deploying to production
- Publishing to a shared repository

---

## When to Bump a Module Version

This is a practical question that comes up daily in multi-module projects. Here are the rules:

### You NEED to Bump the Version When:

1. **You change the module's public API** -- Adding, removing, or changing the signature of public classes, methods, or interfaces that other modules use.

2. **You change behavior that other modules depend on** -- Even if the API signature is the same, if the behavior changes in a way that affects consumers, bump the version.

3. **You fix a bug that consumers need** -- If the bug fix is in a released version that others depend on, they need a new version to pick up the fix.

### You DON'T Need to Bump When:

1. **Internal-only changes** -- Refactoring internal implementation that no other module calls directly.

2. **SNAPSHOT versions** -- If you're on `1.5.0-SNAPSHOT`, you don't need to bump for every change. SNAPSHOT versions are auto-resolved to the latest build.

3. **Test changes** -- Adding or modifying tests doesn't affect consumers.

### The Release Process

```
1.4.0 (current release, in production)
  |
  v
1.5.0-SNAPSHOT (active development)
  |
  v  (ready to release)
1.5.0 (release: remove -SNAPSHOT, tag in git, deploy to release repo)
  |
  v  (start next iteration)
1.6.0-SNAPSHOT (next development cycle)
```

Maven has a release plugin that automates this:
```bash
mvn release:prepare    # Removes -SNAPSHOT, tags, bumps to next SNAPSHOT
mvn release:perform    # Builds the tagged version and deploys it
```

---

## Module Resolution Flow

Let's walk through a concrete scenario that confuses many developers.

### The Setup

You have a multi-module project:
```
my-backend/
  pom.xml (parent, version 1.0.0-SNAPSHOT)
  module-a/
    pom.xml (depends on module-b version 1.5)
  module-b/
    pom.xml (version 1.6-SNAPSHOT locally)
```

### Question: Which version of module-b does module-a use?

**It depends on how you build.**

#### Scenario 1: Building from the parent (`mvn package` in `my-backend/`)

Maven's **reactor** kicks in. The reactor is Maven's multi-module build engine. It:
1. Reads all modules listed in the parent POM
2. Builds a dependency graph
3. Builds modules in dependency order

If both `module-a` and `module-b` are in the reactor, **module-a uses whatever version of module-b is in the reactor** -- that's the local 1.6-SNAPSHOT code, regardless of what version `module-a` declares in its POM.

Wait, that's not quite right. Let me be more precise:

If `module-a` declares a dependency on `module-b` version `1.5` (a release version), and the reactor contains `module-b` at version `1.6-SNAPSHOT`, they are **different versions**. The reactor will NOT substitute `module-b:1.6-SNAPSHOT` for the declared `module-b:1.5`. Module-a will use the released 1.5 from the repository.

**The reactor only substitutes when the version matches.** If `module-a` depends on `module-b` version `${project.version}` (i.e., `1.0.0-SNAPSHOT`, matching the parent), and `module-b` is also at `1.0.0-SNAPSHOT`, then the reactor uses the locally built version.

#### Scenario 2: Building module-a alone (`mvn package -pl module-a`)

There's no reactor context for module-b. Maven resolves `module-b:1.5` from:
1. Your local `~/.m2/repository` cache (if you previously ran `mvn install`)
2. Your configured remote repositories (Nexus, Maven Central)

If `module-b:1.5` was never published and never installed locally, the build **fails**.

#### Scenario 3: After `mvn install` on module-b

Running `mvn install` in the `module-b` directory copies `module-b-1.6-SNAPSHOT.jar` to `~/.m2/repository/com/mycompany/module-b/1.6-SNAPSHOT/`.

Now if `module-a` declares a dependency on `module-b:1.6-SNAPSHOT`, it finds it in the local repository. If `module-a` still declares a dependency on `module-b:1.5`, it still uses the 1.5 release -- the local install of 1.6-SNAPSHOT doesn't affect it.

### The `~/.m2/repository` Directory

This is Maven's local cache. Every artifact you've ever used is stored here:

```
~/.m2/repository/
  com/
    google/
      guava/
        guava/
          33.0.0-jre/
            guava-33.0.0-jre.jar
            guava-33.0.0-jre.pom
  org/
    apache/
      commons/
        commons-lang3/
          3.14.0/
            commons-lang3-3.14.0.jar
```

`mvn install` copies YOUR project's artifact here so other local projects can use it.

### The Reactor Build Order

When you build a multi-module project, Maven determines the order:

```bash
$ mvn package
[INFO] Reactor Build Order:
[INFO]   my-backend (parent POM)
[INFO]   backend-core
[INFO]   backend-api          # Depends on backend-core, so built after
[INFO]   backend-batch        # Depends on backend-core, so built after
```

Maven computes a topological sort of the dependency graph. If there's a cycle (A depends on B depends on A), Maven fails with an error.

---

## Common Maven Commands

### Basic Build Commands

```bash
mvn clean compile          # Clean and compile source code
mvn test                   # Compile and run unit tests
mvn package                # Compile, test, and create JAR/WAR
mvn install                # Do everything above + install to local repo
mvn deploy                 # Do everything above + publish to remote repo
```

### Skipping Tests

```bash
mvn package -DskipTests           # Compile tests but don't run them
mvn package -Dmaven.test.skip=true  # Don't compile or run tests
```

### Dependency Analysis

```bash
mvn dependency:tree                    # Show the full dependency tree
mvn dependency:tree -Dincludes=com.google.guava  # Filter for specific dependencies
mvn dependency:analyze                 # Find unused and undeclared dependencies
mvn versions:display-dependency-updates  # Show available version updates
```

### Building Specific Modules

```bash
mvn package -pl backend-core           # Build only backend-core
mvn package -pl backend-api            # Build only backend-api
mvn package -pl backend-api -am        # Build backend-api AND its dependencies (also-make)
mvn package -pl backend-core -amd      # Build backend-core AND modules that depend on it
```

### Useful Flags

```bash
mvn package -T 4           # Build with 4 threads (parallel)
mvn package -T 1C          # Build with 1 thread per CPU core
mvn package -o             # Offline mode (don't check remote repos)
mvn package -U             # Force update of SNAPSHOT dependencies
mvn package -X             # Debug output (very verbose)
mvn package -q             # Quiet mode (only errors)
```

### Troubleshooting

```bash
mvn help:effective-pom     # Show the fully resolved POM (with all inheritance applied)
mvn help:effective-settings  # Show the fully resolved settings.xml
mvn dependency:resolve     # Download all dependencies without building
```

---

## Exercises

The exercises for this lesson are in subdirectories. Each exercise builds on the previous one:

| Exercise | Topic | Directory |
|----------|-------|-----------|
| 1 | Create your first POM | `exercise1-first-pom/` |
| 2 | Add dependencies | `exercise2-dependencies/` |
| 3 | Dependency scopes | `exercise3-scopes/` |
| 4 | Multi-module project | `exercise4-multi-module/` |
| 5 | Dependency management | `exercise5-dependency-management/` |
| 6 | Version conflict resolution | `exercise6-version-conflict/` |
| 7 | SNAPSHOT workflow | `exercise7-snapshot-workflow/` |
| 8 | Dependency analysis | `exercise8-dependency-analysis/` |

Start with exercise 1 and work through them in order. Each exercise has its own README with detailed instructions.
