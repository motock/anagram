# Anagram

A small Spring Boot REST service that finds anagrams for a word or name.

## Prerequisites

- Java 25 or newer
- A Maven wrapper is not bundled; use a local Maven 3.9+ (`mvn`)

Builds with JDK 25. The compiler release is fixed by the `java.version` property
in `pom.xml`.

## Build and test

```bash
mvn -B verify
```

`verify` runs both the unit tests (`*Test`) and the integration tests (`*IT`).

## Run the application

```bash
mvn spring-boot:run
```

The service starts on port `8080` (Spring Boot's default).

## API

### POST /anagrams

Request body:

```json
{ "name": "listen" }
```

Response body:

```json
{ "anagrams": ["enlist", "inlets", "silent", "tinsel"] }
```

Validation errors and missing routes return an error body of the shape
`{timestamp,status,error,message,fieldErrors[]}`.
