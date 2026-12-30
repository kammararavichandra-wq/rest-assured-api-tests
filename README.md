# REST Assured API Tests

API tests for https://restful-booker.herokuapp.com (a free practice API) using REST Assured, Java, TestNG and Maven.

## How to run
Needs Java 17 or later, Maven and internet access.

    mvn clean test

Report: `target/surefire-reports/index.html`

## Project structure
| File | Job |
|---|---|
| `pom.xml` | Lists the libraries (REST Assured, TestNG) |
| `testng.xml` | Lists the test classes to run |
| `base/BaseApiTest.java` | Base URL, headers, test data, create booking, get token |
| `tests/BookingTest.java` | The tests |

## Tests
| Test | Method | Expected |
|---|---|---|
| Create a booking | POST | 200 and correct data |
| Get a booking | GET | 200 and correct data |
| Update a booking | PUT | 200 and new data |
| Delete a booking | DELETE | 201, then GET gives 404 |
| Delete without token | DELETE | 403 |
| Login with wrong password | POST | "Bad credentials" message |
