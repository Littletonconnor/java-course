# Exercise 7: SNAPSHOT Workflow

## Goal
Understand how SNAPSHOT versions work in a multi-module project and how `mvn install` makes local changes available to other modules.

## Instructions

This exercise is primarily about running commands and observing behavior.

### Part 1: Initial Build
1. Build everything: `mvn clean install` from this directory
2. Check that `core-1.0.0-SNAPSHOT.jar` exists in `~/.m2/repository/com/example/core/1.0.0-SNAPSHOT/`
3. Build consumer alone: `mvn clean package -pl consumer`
   - This works because core is in the local repo from step 1

### Part 2: Modify Core Without Installing
1. Edit `core/src/main/java/com/example/core/Greeter.java` -- change the greeting message
2. Try building consumer alone: `mvn clean package -pl consumer`
   - The consumer still uses the OLD version of core from ~/.m2/repository!
   - Your local change is NOT picked up because you didn't run `mvn install` on core

### Part 3: Install and Observe
1. Install core: `mvn clean install -pl core`
2. Now build consumer: `mvn clean package -pl consumer`
   - NOW the consumer picks up your changes

### Part 4: Reactor Build (The Easy Way)
1. Build from parent: `mvn clean package` (from this directory)
   - The reactor builds core first, then consumer uses the freshly built core
   - No need for `mvn install` -- the reactor handles it

## Key Takeaway
- SNAPSHOT versions in your local repo are updated when you run `mvn install`
- Building a single module (`-pl module`) uses the LAST INSTALLED version
- Building from the parent uses the reactor, which always has the latest code
- This is why most developers build from the project root, not individual modules
