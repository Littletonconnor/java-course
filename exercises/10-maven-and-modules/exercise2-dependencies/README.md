# Exercise 2: Add Dependencies

## Goal
Learn how to declare external dependencies in Maven and use them in your code.

## Instructions

1. Complete the `pom.xml` to add these dependencies:
   - **JUnit 5** (junit-jupiter, version 5.10.1) with test scope
   - **Apache Commons Lang** (commons-lang3, version 3.14.0) with compile scope
2. Complete `App.java` to use Commons Lang's `StringUtils` class
3. Complete `AppTest.java` to write a JUnit 5 test
4. Build and test: `mvn clean test`

## What You Should Learn
- How to find dependency coordinates (search.maven.org)
- The difference between compile and test scope
- That Maven automatically downloads dependencies to ~/.m2/repository
- That test-scoped dependencies are NOT available in src/main/java (try importing JUnit there!)

## Verification
- `mvn clean test` should compile and run your test successfully
- Look in `~/.m2/repository/org/apache/commons/commons-lang3/3.14.0/` -- the JAR is there
