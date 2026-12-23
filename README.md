# Movie Catalog API

Manage a small movie catalog through a REST interface backed by an in-memory database.

**Java 17 · Spring Boot · H2**

## How it works

The controller maps `/api/movies` to list, create, read, update and delete operations. Service and repository classes separate application logic from persistence.

## Run locally

Use Java 17 and Maven. Check the placement of `application.properties` and supply `DB_PASSWORD` through the environment if needed.

```powershell
mvn clean package
mvn spring-boot:run
```

## What to check

Request `GET http://localhost:8080/api/movies`. Create a record with a title and genre, fetch it by ID and confirm it disappears after deletion.

## Scope and limitations

The embedded database resets on restart. Maven compiled the sources, but this copy has no automated test suite.

## Example request

With the API running, create a fictional record in the local catalog.

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/movies -ContentType 'application/json' -Body '{"title":"Night Train","genre":"Drama"}'
```
