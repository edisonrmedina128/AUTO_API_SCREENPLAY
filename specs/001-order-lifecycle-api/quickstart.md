# Quickstart: Baseline Order Lifecycle Validation

## Prerequisites

- Java 17 installed
- Gradle available locally, or Gradle Wrapper added during implementation
- The sibling backend repository present at `../FoodTech-Kitchen-Services2`

## 1. Start the system under test with deterministic workshop data

```bash
cd /home/edison-reinoso/Escritorio/sofka/semana6/FoodTech-Kitchen-Services2
SPRING_PROFILES_ACTIVE=test ./gradlew bootRun
```

Why this profile:

- keeps execution isolated from local development data
- aligns the runtime configuration with the workshop validation flow

Important note:

- plain `bootRun` does not load `src/test/java`, so `TestAuthDataConfig` is not applied automatically
- create the stable operator once through the public auth endpoint before running the automation

Stable operator setup:

```bash
curl -i -H 'Content-Type: application/json' \
  -d '{"username":"jdoe","email":"jdoe@example.com","password":"abc123"}' \
  http://localhost:8080/api/auth/register
```

Stable operator account:

- Identifier: `jdoe@example.com`
- Password: `abc123`

## 2. Configure the automation suite

Create or update the local config file planned for the automation project:

```properties
api.base.url=http://localhost:8080
api.user.identifier=jdoe@example.com
api.user.password=abc123
```

Recommended location:

```text
src/test/resources/config/application-local.properties
```

## 3. Run the baseline scenario

From the automation repository root:

```bash
cd /home/edison-reinoso/Escritorio/sofka/semana6/AUTO_API_SCREENPLAY
./gradlew clean test aggregate -Denvironment=local
```

Expected business flow:

1. Sign in as the stable operator
2. Create a mixed-item order for one workshop table
3. Query station tasks to discover the generated `orderId`
4. Start one task through the public API
5. Re-check order status and confirm `PENDING -> IN_PREPARATION`

## 4. Review the Serenity report

Open the generated report after execution:

```text
target/site/serenity/index.html
```

The report should make these outcomes obvious:

- sign-in succeeded
- the order was accepted and task count was returned
- the created order appeared in station task queries
- one task moved into active preparation
- the order status changed from pending to in preparation

## 5. Troubleshooting

- If login fails, confirm the backend is running on `http://localhost:8080`
- If login fails on a fresh backend start, register the stable operator again with the public auth endpoint shown above
- If task queries do not find the order, confirm the fixture table number and
  product mix match the planned test data
- If the report is noisy, verify REST logging is limited to failures and
  business-relevant evidence
