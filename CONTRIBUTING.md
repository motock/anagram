# Contributing

## Prerequisites

JDK 25 is required to build and test this project.

The compiler release is driven by the `java.version` property in `pom.xml`
(currently `25`); the CI workflow in `.github/workflows/verify.yml` provisions
Temurin JDK 25. Do not lower the requirement without also changing both of
those files.

## Building and testing

```bash
mvn -B verify
```

`verify` runs unit tests (`*Test`) and integration tests (`*IT`). To run a
single test class:

```bash
mvn -B test -Dtest=AnagramServiceTest
```

## Source layout

- `src/main/java/com/example/anagram` — application and service code
- `src/test/java/com/example/anagram` — unit (`*Test`) and integration (`*IT`) tests

## Project conventions

- Error responses are produced by `GlobalExceptionHandler` + `ErrorResponse`
  for 400, 404 and 405, with the body
  `{timestamp,status,error,message,fieldErrors[]}`.
- Keep documentation in sync with behavior; `DocumentationContractTest` and
  `JavaVersionDocTest` pin the documented contract.
