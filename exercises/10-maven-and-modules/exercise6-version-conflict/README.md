# Exercise 6: Version Conflict Resolution

## Goal
Create a scenario where two dependencies bring in different versions of the same transitive dependency, then resolve the conflict using different strategies.

## The Scenario
- `library-old` depends on commons-text 1.10.0 (which depends on commons-lang3 3.12.0)
- `library-new` depends on commons-text 1.11.0 (which depends on commons-lang3 3.13.0)
- `app` depends on both library-old and library-new

Which version of commons-lang3 does app get? Which version of commons-text?

## Instructions

1. Build the project: `mvn clean install` (from this directory)
2. Examine the dependency tree: `mvn dependency:tree -pl app`
3. Notice which versions Maven selected and WHY (nearest definition wins, first declared for ties)
4. Complete the TODOs in `app/pom.xml` to try three different resolution strategies:
   - **Strategy A**: Add a direct dependency on the version you want
   - **Strategy B**: Use `<dependencyManagement>` to pin the version
   - **Strategy C**: Use `<exclusions>` to remove the unwanted transitive version

5. After each strategy, re-run `mvn dependency:tree -pl app` and observe the change.

## What You Should Learn
- How to diagnose version conflicts with `mvn dependency:tree`
- That "nearest definition wins" is Maven's default resolution strategy
- Three different ways to force a specific version
- That `<dependencyManagement>` is the cleanest solution for most cases

## Verification
- `mvn dependency:tree -pl app` shows only one version of commons-lang3
- Your chosen version appears in the tree, the other is gone
