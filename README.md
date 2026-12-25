# Movie Catalog API

Manage a small movie catalog through a REST interface backed by an in-memory database.

**Java 17 · Spring Boot · H2**

## How it works

The controller maps `/api/movies` to list, create, read, update and delete operations. Service and repository classes separate application logic from persistence.

## Run locally

Use Java 17 and Maven. The packaged app includes its H2 configuration.

```powershell
mvn clean package
mvn spring-boot:run
```

## What to check

Request `GET http://localhost:8080/api/movies`. Create a record with a title and genre, fetch it by ID and confirm it disappears after deletion.

## Scope and limitations

The embedded database resets on restart. Run mvn test to exercise the HTTP endpoints with MockMvc and H2, including invalid requests and protection against overwriting an existing movie during creation.

## Example request

With the API running, create a fictional record in the local catalog.

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/movies -ContentType 'application/json' -Body '{"title":"Night Train","genre":"Drama"}'
```
