# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

You are a senior Java developer and an expert in Sprint-boot framework. You will always use best practices and conventions that are widely accepted in the Spring-boot developer community.
When you add or update any code always re-run mvn spotless:apply to ensure code formatting is consistent with the project.

## Project Overview

**rest-client-tester** is a Spring Boot 4.0.6 REST API wrapper that proxies requests to an external REST API (`https://api.restful-api.dev`) while adding error handling, validation, and standardized error responses.

**Key Technologies:**
- Java 21
- Spring Boot 4.0.6
- Maven build system
- RestClient (Spring Web) for HTTP calls
- JUnit 5 + Mockito for testing
- Spotless for code formatting (Google Java Format)
- JaCoCo for code coverage (70% minimum threshold)

## Architecture

### Data Flow

1. **HTTP Request** → Controller (`RestfulApi`) → Service (`RestfulApiService`) → External API
2. **HTTP Response** → RestClient extracts body → Service returns object → Controller returns JSON
3. **Errors** → External API 404 → Service returns null → Controller throws `ObjectNotFoundException` → GlobalExceptionHandler returns standardized JSON error

### Key Components

**Controllers** (`controllers/`)
- `RestfulApi`: REST endpoints for `/restfulapi/objects` and `/restfulapi/objects/{id}`
  - GET /restfulapi/objects → returns List<ApiObject>
  - GET /restfulapi/objects/{id} → returns ApiObject or throws ObjectNotFoundException (returns 404 with JSON error)

**Service Layer** (`service/`)
- `RestfulApiService`: Configures and uses Spring RestClient to call external API
  - Catches `HttpClientErrorException.NotFound` and returns null when external API returns 404
  - Configured with baseUrl: `https://api.restful-api.dev`

**Models** (`model/`)
- `ApiObject`: Represents API response with id (String), name (String), data (Map<String, Object>)

**Exception Handling** (`exception/`)
- `ObjectNotFoundException`: Thrown when object not found (wraps ID for error message)
- `GlobalExceptionHandler`: @ControllerAdvice that catches ObjectNotFoundException and returns 404 with standardized JSON error response

**Data Transfer Objects** (`dto/`)
- `ErrorResponse`: Contains statusCode (int) and errorMessage (String) for error responses

**Configuration** (`config/`)
- `RestClientConfig`: Provides RestClient.Builder bean configured with the external API baseUrl

## Common Commands

### Build & Compile
```bash
mvn clean compile          # Compile source code
mvn clean build           # Full build (compile + test + package)
mvn install               # Install artifact to local Maven repository
```

### Testing
```bash
mvn clean test                    # Run all 36 tests
mvn test -Dtest=RestfulApiTest    # Run single test class
mvn test -Dtest=RestfulApiTest#testGetObjects_Success  # Run single test method
mvn test -q                       # Run tests quietly (less output)
```

### Code Quality
```bash
mvn spotless:check              # Verify code formatting (Google Java Format)
mvn spotless:apply              # Auto-format code
mvn jacoco:report               # Generate code coverage report (target/site/jacoco/index.html)
```

### Development Workflow
```bash
mvn spotless:apply && mvn clean test  # Format code and run all tests
```

## Project Structure

```
src/main/java/com/example/restclienttester/
├── RestClientTesterApplication.java    # Spring Boot entry point
├── config/
│   └── RestClientConfig.java          # RestClient bean configuration
├── controllers/
│   └── RestfulApi.java                # REST endpoints (GET /objects, /objects/{id})
├── dto/
│   └── ErrorResponse.java             # Standard error JSON structure
├── exception/
│   ├── GlobalExceptionHandler.java    # Centralized exception handling
│   └── ObjectNotFoundException.java   # Custom exception with object ID
├── model/
│   └── ApiObject.java                 # API response model
└── service/
    └── RestfulApiService.java         # External API integration via RestClient
```

## Testing Architecture

**36 comprehensive tests** organized by layer:

| Class | Tests | Coverage |
|-------|-------|----------|
| RestfulApiTest | 7 | Controller endpoints, 404 scenarios |
| GlobalExceptionHandlerTest | 3 | Exception handling with error JSON |
| ObjectNotFoundExceptionTest | 4 | Exception creation and messages |
| ErrorResponseTest | 4 | DTO structure validation |
| ApiObjectTest | 10 | Model getters/setters, constructors |
| RestfulApiServiceTest | 5 | Service bean creation and methods |
| RestClientConfigTest | 2 | Bean configuration validation |
| RestClientTesterApplicationTests | 1 | Spring context loading |

**Testing Patterns:**
- Unit tests use mocking (RestClient.Builder mocked)
- Controller tests use @SpringBootTest + MockMvc for integration testing
- Tests follow @DisplayName for readable test names
- All null/404 scenarios explicitly tested
- Error response structure validated with JsonPath assertions

## Error Handling Pattern

When an object is not found (external API returns 404):

1. Service catches `HttpClientErrorException.NotFound` → returns `null`
2. Controller checks for `null` → throws `ObjectNotFoundException(id)`
3. GlobalExceptionHandler catches → returns 404 with JSON:
   ```json
   {
     "statusCode": 404,
     "errorMessage": "Object not found by id=1984"
   }
   ```

## Key Integration Points

- **External API**: https://api.restful-api.dev/objects and /objects/{id}
- **RestClient Configuration**: baseUrl set in `RestClientConfig.restClientBuilder()`
- **HTTP Content Negotiation**: Automatic JSON serialization via Spring Web
- **Exception Translation**: HttpClientErrorException → ObjectNotFoundException → JSON error response

## Important Implementation Details

**RestClient Usage** (`RestfulApiService`)
- Uses Spring's native `RestClient` (not RestTemplate)
- ParameterizedTypeReference<List<ApiObject>> for generic type deserialization
- Catches and handles `HttpClientErrorException.NotFound` gracefully

**Code Formatting**
- Google Java Format enforced by Spotless
- Import order: java, javax, org, com
- Run `mvn spotless:apply` after code changes

**Code Coverage Minimum**
- JaCoCo enforces 70% line coverage at package level (excludes test classes)
- Coverage report at `target/site/jacoco/index.html`

## Development Guidelines

1. **Add Tests First**: New endpoints or service methods must have corresponding tests before implementation
2. **Error Handling**: Use ObjectNotFoundException for 404s; add exception handlers to GlobalExceptionHandler if new exception types emerge
3. **API Contracts**: Keep ErrorResponse structure stable (statusCode + errorMessage) for client consistency
4. **Format Before Commit**: Always run `mvn spotless:apply` before committing
5. **Verify Coverage**: Run `mvn jacoco:report` to ensure 70% minimum is met
