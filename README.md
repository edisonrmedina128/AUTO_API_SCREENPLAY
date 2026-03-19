# FoodTech Kitchen API Automation

This repository automates the workshop order lifecycle for `../FoodTech-Kitchen-Services2` with Java 17, Gradle, Serenity BDD, Cucumber, and Screenplay-style REST interactions.

## Scenario covered

The baseline scenario signs in with the seeded operator, submits a mixed order, discovers the created order through station tasks, starts the first task, and verifies that the order status changes from `PENDING` to `IN_PREPARATION`.

## Prerequisites

- Java 17+ available in `JAVA_HOME`
- The backend repository available at `../FoodTech-Kitchen-Services2`
- The backend started with the `test` profile so the seeded operator exists

## Start the backend

From the backend repository:

```bash
cd ../FoodTech-Kitchen-Services2
SPRING_PROFILES_ACTIVE=test ./gradlew bootRun
```

The automation expects the API at `http://localhost:8080` by default.

When the backend is started with plain `bootRun`, the `src/test/java` seed config is not loaded. Create the stable operator once through the public auth endpoint before running the scenario:

```bash
curl -i -H 'Content-Type: application/json' \
  -d '{"username":"jdoe","email":"jdoe@example.com","password":"abc123"}' \
  http://localhost:8080/api/auth/register
```

## Run the automation

From this repository:

```bash
./gradlew clean test aggregate -Denvironment=local
```

You can override configuration with system properties or environment variables:

```bash
API_BASE_URL=http://localhost:8080 ./gradlew clean test aggregate
```

## Test data

- Stable operator: `jdoe@example.com` / `abc123`
- Mixed order fixture: `T-API-01` with `Coca Cola` and `Pizza`

## Serenity reports

After execution, open the generated report:

```bash
xdg-open target/site/serenity/index.html
```
