# Exercise 8: Answers

## What `mvn dependency:analyze` reports:

### Unused declared dependencies:
- `com.google.guava:guava:33.0.0-jre` -- declared but no Guava classes are imported
- `com.fasterxml.jackson.core:jackson-databind:2.16.1` -- declared but no Jackson classes are imported

### Fix:
Remove both unused dependencies from the POM. See `pom.xml` in this directory.

## What `mvn dependency:tree` shows:
```
com.example:dependency-analysis:jar:1.0.0
+- org.apache.commons:commons-lang3:jar:3.14.0:compile
+- org.apache.commons:commons-text:jar:1.11.0:compile
|  \- org.apache.commons:commons-lang3:jar:3.14.0:compile (already resolved)
+- com.google.guava:guava:jar:33.0.0-jre:compile
|  +- ... (many transitive Guava dependencies)
+- com.fasterxml.jackson.core:jackson-databind:jar:2.16.1:compile
|  +- ... (jackson-core, jackson-annotations transitives)
+- org.junit.jupiter:junit-jupiter:jar:5.10.1:test
```

Note how Guava and Jackson each bring in their own transitive dependencies.
Removing them eliminates all that transitive baggage too.

## Key commands used:
- `mvn dependency:tree` -- see the full tree
- `mvn dependency:analyze` -- find unused/undeclared dependencies
- `mvn dependency:tree -Dincludes=com.google.guava` -- filter for Guava only
