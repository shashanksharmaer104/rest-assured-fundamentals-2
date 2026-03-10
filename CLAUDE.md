# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a REST Assured API testing project for the Video Game API (https://videogamedb.uk). It demonstrates fundamental API testing concepts using REST Assured with JUnit 4.

## Build Commands

```bash
# Run all tests
mvn test

# Run a specific test class
mvn test -Dtest=VideoGameTests

# Run a single test method
mvn test -Dtest=VideoGameTests#getAllGames

# Run a specific test class with methods
mvn test -Dtest=MyFirstVideoGameClass
```

## Architecture

The project follows a layered test architecture:

- **Base Configuration** (`config/VideoGameConfig`): Contains `@BeforeClass` setup that configures REST Assured with base URI (`https://videogamedb.uk/`), base path (`/api/v2/`), default content type, headers, and logging filters. All test classes extend this.

- **Endpoint Interface** (`config/VideoGameEndpoints`): Defines URL constants like `ALL_VIDEO_GAMES` and `SINGLE_VIDEO_GAME` with path parameters.

- **Test Classes**: Extend `VideoGameConfig` to inherit the base configuration. Test methods use REST Assured's Given-When-Then syntax for HTTP requests.

## Key Dependencies

- JUnit 4.13.2
- REST Assured 5.5.0
- Jackson Databind 2.14.2 (JSON processing)
- JSON Schema Validator 5.5.0

## Testing Patterns

- Tests use static imports from `io.restassured.RestAssured` (`given()`, `when()`, `get()`, `post()`, `put()`, `delete()`, `then()`)
- Request/response logging via `.log().all()` or `RequestLoggingFilter`/`ResponseLoggingFilter`
- Path parameters use `.pathParam("name", value)`
- Content type is set via `.contentType()` or in base config
