# Exercise 4: Multi-Module Project

## Goal
Create a multi-module Maven project with a parent POM and two child modules where one depends on the other.

## Instructions

1. Complete the parent `pom.xml` in this directory:
   - Set packaging to `pom`
   - Declare both child modules (`core` and `app`)
   - Set common properties (Java 17, UTF-8 encoding)

2. Complete `core/pom.xml`:
   - Declare the parent
   - Add commons-lang3 as a dependency
   - The core module provides a `StringProcessor` utility class

3. Complete `app/pom.xml`:
   - Declare the parent
   - Depend on the `core` module (using `${project.version}`)
   - The app module uses `StringProcessor` from core

4. Build from the parent directory: `mvn clean package`

## What You Should Learn
- How to structure a multi-module project
- How child modules inherit from a parent POM
- How one module depends on another module in the same project
- That Maven builds modules in dependency order (core before app)
- The reactor build concept

## Verification
- `mvn clean package` from this directory should build both modules
- Maven output should show: Reactor Build Order: parent, core, app
- `app/target/` should contain the app JAR
