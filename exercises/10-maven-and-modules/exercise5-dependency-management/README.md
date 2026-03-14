# Exercise 5: Dependency Management

## Goal
Use `<dependencyManagement>` in a parent POM to centralize version declarations, and see how child modules inherit versions without declaring them.

## Instructions

1. Complete the parent `pom.xml`:
   - Add a `<dependencyManagement>` section
   - Declare versions for: commons-lang3 (3.14.0), guava (33.0.0-jre), and junit-jupiter (5.10.1)
   - Do NOT put these in `<dependencies>` -- they go in `<dependencyManagement>` only

2. Complete `core/pom.xml`:
   - Depend on commons-lang3 WITHOUT specifying a version (inherited from parent)
   - Depend on JUnit 5 WITHOUT specifying a version, but WITH test scope

3. Complete `api/pom.xml`:
   - Depend on guava WITHOUT specifying a version
   - Depend on the core module
   - Depend on JUnit 5 WITHOUT specifying a version, but WITH test scope

4. Build: `mvn clean package`

## Key Concept
`<dependencyManagement>` declares versions centrally. Child modules reference dependencies
without versions. This ensures all modules use the same versions of shared libraries.

## Verification
- `mvn clean package` builds successfully
- `mvn dependency:tree -pl core` shows commons-lang3:3.14.0 (version from parent)
- `mvn dependency:tree -pl api` shows guava:33.0.0-jre (version from parent)
- Try changing the guava version in the parent and rebuild -- all modules pick up the new version
