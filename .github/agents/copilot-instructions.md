# AUTO_API_SCREENPLAY Development Guidelines

Auto-generated from all feature plans. Last updated: 2026-03-19

## Active Technologies
- Java 17 + Gradle, Serenity BDD, Cucumber JVM, Serenity Screenplay REST, Rest Assured, Jackson, JUnit 5, AssertJ (001-order-lifecycle-api)
- External API responses plus versioned fixture files in `src/test/resources/testdata/`; scenario state kept in actor memory only (001-order-lifecycle-api)

## Project Structure

```text
build.gradle
settings.gradle
serenity.conf
src/test/java/com/foodtech/automation/{abilities,hooks,interactions,models,questions,runners,stepdefinitions,tasks,utils}
src/test/resources/{features/orders,testdata/{auth,orders},config}
```

## Commands

- Start backend with deterministic workshop data: `cd ../FoodTech-Kitchen-Services2 && SPRING_PROFILES_ACTIVE=test ./gradlew bootRun`
- Run automation suite: `./gradlew clean test aggregate -Denvironment=local`

## Code Style

Java 17: Keep step definitions thin, store scenario state in actor memory, and put HTTP details in Screenplay interactions and tasks.

## Recent Changes
- 001-order-lifecycle-api: Added Java 17 + Gradle, Serenity BDD, Cucumber JVM, Serenity Screenplay REST, Rest Assured, Jackson, JUnit 5, AssertJ

<!-- MANUAL ADDITIONS START -->
<!-- MANUAL ADDITIONS END -->
