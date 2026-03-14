# Exercise 1: Create Your First POM

## Goal
Create a simple Maven project from scratch, understand the POM file structure, and build it.

## Instructions

1. Look at the `pom.xml` in this directory. It has TODO comments where you need to fill in values.
2. Complete the `src/main/java/com/example/App.java` file.
3. Build the project: `mvn clean package`
4. Run it: `java -cp target/my-first-app-1.0.0.jar com.example.App`

## What You Should Learn
- The minimum required elements in a POM file
- How Maven compiles Java source files
- Where Maven puts build output (`target/` directory)
- What `mvn clean package` actually does (clean + validate + compile + test + package)

## Verification
After running `mvn clean package`, you should see:
- `target/classes/com/example/App.class` (compiled class)
- `target/my-first-app-1.0.0.jar` (packaged JAR)
- `BUILD SUCCESS` in the Maven output
