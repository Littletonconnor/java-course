# Exercise 8: Dependency Analysis

## Goal
Use Maven's dependency analysis tools to find unused dependencies, undeclared dependencies, and available updates.

## Instructions

### Part 1: Explore the Dependency Tree
1. Build the project: `mvn clean compile`
2. Run: `mvn dependency:tree`
3. Study the output. Identify:
   - Direct dependencies (at depth 1)
   - Transitive dependencies (at depth 2+)
   - Which dependencies brought in which transitive dependencies

### Part 2: Find Problems with dependency:analyze
1. Run: `mvn dependency:analyze`
2. It reports two types of problems:
   - **Used undeclared dependencies**: You're using classes from a transitive dependency directly.
     This is dangerous -- if the parent dependency stops including it, your code breaks.
   - **Unused declared dependencies**: You declared a dependency but don't use any of its classes.
     This bloats your build (but be careful -- some are needed at runtime only).
3. Fix the issues:
   - Add explicit declarations for "used undeclared" dependencies
   - Remove or scope-limit "unused declared" dependencies

### Part 3: Check for Updates
1. Run: `mvn versions:display-dependency-updates`
2. This shows newer versions available for your dependencies
3. Note: don't blindly upgrade! Check changelogs for breaking changes.

### Part 4: Filter the Tree
1. Run: `mvn dependency:tree -Dincludes=org.apache.commons`
   - Shows only Apache Commons dependencies
2. Run: `mvn dependency:tree -Dscope=test`
   - Shows only test-scoped dependencies

## What You Should Learn
- `dependency:tree` is your primary debugging tool for version issues
- `dependency:analyze` catches two common problems
- Always declare dependencies you use directly (don't rely on transitive availability)
- Remove unused dependencies to keep builds clean
