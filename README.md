# KH Completion API

A REST API for **KH Completion**, an unofficial, fan-made companion for **Kingdom Hearts II Final Mix**. It organizes game worlds, treasure chests, items, enemies, and enemy drops so fans can find information in one place.

> **v1.0.0 scope:** Read-only game data. Tracking collected chests or personal completion progress is **not** implemented yet.

## Features

- List Kingdom Hearts II Final Mix worlds.
- Find treasure chests and their items by world.
- List enemies and filter them by world and/or dropped item.
- Store item image URLs for the frontend.
- Version the PostgreSQL schema and reference data with Flyway.
- Explore the API through Swagger UI.

The initial game dataset includes **16 worlds**, **301 treasure chests**, and **68 regular enemies**. Bosses, Mushroom XIII, and Organization XIII are outside the current enemy catalog. The treasure list excludes the 14 Roxas prologue chests that are not recorded in Jiminy's Journal.

## Tech stack

- Java 21
- Spring Boot 4.x
- Spring Web, Spring Data JPA, Hibernate
- PostgreSQL 17
- Flyway
- Maven
- Docker Compose
- springdoc OpenAPI / Swagger UI

## Run locally

**Requirements:** Java 21, Maven (or the Maven Wrapper if included in the repository), and Docker with Docker Compose.

1. Start PostgreSQL from the repository root:

   ```bash
   docker compose up -d
   ```

2. Configure database settings if necessary. The local defaults used by the project are:

   | Setting | Default |
      | --- | --- |
   | Database | `kh_completion` |
   | Username | `kh_user` |
   | Password | `kh_password` |
   | Host / port | `localhost:5432` |

   The Spring configuration uses the environment variables `DB_USERNAME` and `DB_PASSWORD` for credentials. Do not use the development credentials in production.

3. Run the application:

   ```bash
   ./mvnw spring-boot:run
   ```

   On Windows, use `mvnw.cmd spring-boot:run`. If the repository does not include the Maven Wrapper, use `mvn spring-boot:run`.

The API runs at **`http://localhost:8080`** by default. Flyway applies pending migrations on startup. Keep previously applied migration files unchanged; add a new versioned migration for updates.

## Endpoints

The API uses the `/kh-api` prefix.

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/kh-api/worlds` | List all worlds. |
| `GET` | `/kh-api/chests?worldId=1` | List chests and their associated items for a world. |
| `GET` | `/kh-api/enemies` | List enemies and their associated data. |
| `GET` | `/kh-api/enemies?worldId=1` | Filter enemies by world. |
| `GET` | `/kh-api/enemies?itemId=1` | Filter enemies by drop item. |
| `GET` | `/kh-api/enemies?worldId=1&itemId=1` | Combine both filters. |

IDs are database-generated and may differ between installations.

**Example — chests for a world**

```bash
curl "http://localhost:8080/kh-api/chests?worldId=1"
```

A chest response contains its `id`, `location`, and an associated `item` with its name and image URL. The web app uses this information to display the treasure list.

Swagger UI is available when the application is running and springdoc is enabled (typically at `http://localhost:8080/swagger-ui/index.html`).

## Data and migrations

Schema and reference data live in `src/main/resources/db/migration`.

- World data and images.
- Item and chest reference data.
- Enemy, enemy-world, and enemy-drop associations.
- Item image URL updates.

Image URLs such as `/images/items/potion.png` refer to static assets served by the **frontend**, not binary images stored in PostgreSQL.

## Project status

**v1.0.0** provides the data foundation for browsing worlds, treasure chests, items, and enemies. Possible future work includes tracking collected chests, saving individual progress, and completion statistics. These are not part of this release.

## Disclaimer

KH Completion is an unofficial fan project. It is not affiliated with, endorsed by, or sponsored by Square Enix or Disney. Kingdom Hearts and related names, characters, and assets belong to their respective owners.
