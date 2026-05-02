# Hibernate HQL Movie Demo

Maven project for the FSAD end exam requirement. It demonstrates Hibernate Query Language operations on a `Movie` entity in the package `com.klef.fsad.exam`.

## Features

- `Movie` entity with ID, name, release date, status, genre, director, duration, and rating.
- Insert record using a persistent object with `session.persist(movie)`.
- Update movie name and status by ID using HQL positional parameters.
- MySQL database name: `fsadendexam`.

## Database Configuration

The Hibernate configuration is in `src/main/resources/hibernate.cfg.xml`.

Default credentials:

```text
username: root
password: root
```

Update these values if your MySQL credentials are different.

## Run

```bash
mvn clean compile
mvn exec:java
```

The JDBC URL uses `createDatabaseIfNotExist=true`, so MySQL can create the `fsadendexam` database automatically when the user has permission.
