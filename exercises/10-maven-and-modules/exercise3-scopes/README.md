# Exercise 3: Dependency Scopes

## Goal
Understand how dependency scopes affect when libraries are available on the classpath.

## Instructions

1. Look at the `pom.xml` -- it has three dependencies with different scopes.
2. Complete `App.java` which uses the compile-scoped dependency.
3. Complete `AppTest.java` which uses the test-scoped dependency.
4. Try the experiments below to see scopes in action.

## Experiments

### Experiment A: Test scope is not available in main code
Try importing `org.junit.jupiter.api.Test` in `App.java` (in src/main/java).
Run `mvn compile`. It should FAIL because JUnit has test scope.

### Experiment B: Compile scope is available everywhere
The commons-lang3 dependency has compile scope (default).
Use it in both `App.java` and `AppTest.java`. Both should work.

### Experiment C: Provided scope compiles but isn't packaged
The javax.servlet-api has provided scope. You can import it in your code,
and `mvn compile` works. But run `mvn package` and look inside the JAR --
the servlet API is NOT included. The runtime environment (e.g., Tomcat) provides it.

### Experiment D: Runtime scope
Change commons-lang3 to runtime scope. Now `mvn compile` fails because
you can't import it in source code. But if you used it only via reflection
or a service loader, it would be available at runtime.

## Verification
- `mvn clean test` should pass with the correct scopes
- Experiment A should produce a compilation error
- After packaging, inspect the JAR: `jar tf target/scope-exercise-1.0.0.jar`
