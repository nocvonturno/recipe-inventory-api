# Recipe Inventory API

Spring Boot REST API for managing recipes, ingredients, grocery lists, and user inventory.

## Tech Stack

- Java 21
- Spring Boot 4.0.1
- PostgreSQL
- Spring Data JPA
- SpringDoc OpenAPI (Swagger UI)
- Lombok

## Getting Started

### Prerequisites

- Java 21+
- Maven 3.8+
- PostgreSQL

### Local Development

1. Clone the repository
2. Copy `application.properties` from `src/main/resources/` and update credentials:

   ```bash
   cp src/main/resources/application.properties src/main/resources/application.properties.local
   ```

3. Update `application.properties.local` with your local PostgreSQL connection details
4. Build and run:

   ```bash
   mvn spring-boot:run
   ```

   The application starts on `http://localhost:8091`.

5. Swagger UI is available at `http://localhost:8091/swagger-ui.html`

### Docker

Build and run with a mounted volume for uploaded images:

```bash
docker build -t recipe-inventory-api .
docker run -p 8091:8091 \
  -v /host/path:/app/uploads \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/recipe_inventory_db \
  recipe-inventory-api
```

## API Endpoints

### Recipes

| Method | Path | Description |
|--------|------|-------------|
| GET | `/recipes` | List all recipes (paginated) |
| GET | `/recipes/{id}` | Get recipe by ID |
| POST | `/recipes` | Create a new recipe |
| PUT | `/recipes/{id}` | Update a recipe |
| DELETE | `/recipes/{id}` | Delete a recipe |
| GET | `/recipes/search?searchText=` | Search recipes by title, description, cuisine |
| GET | `/recipes/autocomplete/cuisine?query=` | Autocomplete cuisine types |

### Ingredients

| Method | Path | Description |
|--------|------|-------------|
| GET | `/ingredients` | List all ingredients (paginated) |
| GET | `/ingredients/{id}` | Get ingredient by ID |
| POST | `/ingredients` | Create a new ingredient |
| PUT | `/ingredients/{id}` | Update an ingredient |
| DELETE | `/ingredients/{id}` | Delete an ingredient |

### Grocery Lists

| Method | Path | Description |
|--------|------|-------------|
| GET | `/grocery-lists` | List all grocery lists (paginated) |
| GET | `/grocery-lists/{id}` | Get grocery list by ID |
| POST | `/grocery-lists` | Create a new grocery list |
| PUT | `/grocery-lists/{id}` | Update a grocery list |
| DELETE | `/grocery-lists/{id}` | Delete a grocery list |

### Tags

| Method | Path | Description |
|--------|------|-------------|
| GET | `/tags` | List all tags (paginated) |
| GET | `/tags/{id}` | Get tag by ID |
| POST | `/tags` | Create a new tag |
| PUT | `/tags/{id}` | Update a tag |
| DELETE | `/tags/{id}` | Delete a tag |

### Notes

| Method | Path | Description |
|--------|------|-------------|
| GET | `/notes` | List all notes (paginated) |
| GET | `/notes/{id}` | Get note by ID |
| POST | `/notes` | Create a new note |
| PUT | `/notes/{id}` | Update a note |
| DELETE | `/notes/{id}` | Delete a note |

### Images

| Method | Path | Description |
|--------|------|-------------|
| POST | `/images` | Upload an image (multipart/form-data, field: `file`) |
| GET | `/images/{filename}` | Retrieve an uploaded image |
| DELETE | `/images/{filename}` | Delete an uploaded image |

## Pagination

All list endpoints support pagination and sorting via query parameters:

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `page` | int | `0` | Page number (0-based) |
| `size` | int | `5` | Number of items per page |
| `sort` | string | — | Property to sort by (e.g., `title`) |
| `sort.dir` | string | `asc` | Sort direction: `asc` or `desc` |

### Examples

```
# Page 1, 10 items per page, sorted by title ascending
GET /recipes?page=1&size=10&sort=title&sort.dir=asc

# Page 0, 20 items, sorted by name descending
GET /ingredients?page=0&size=20&sort=name&sort.dir=desc
```

### Response Format

Paginated endpoints return a `PaginatedResponse` object:

```json
{
  "data": [],
  "currentPage": 0,
  "totalPages": 5,
  "totalItems": 50,
  "pageSize": 10,
  "hasNext": true,
  "hasPrevious": false
}
```

## Configuration

| Property | Default | Description |
|----------|---------|-------------|
| `server.port` | `8091` | Server port |
| `upload.dir` | `/app/uploads` | Directory for uploaded images |
| `spring.datasource.url` | — | PostgreSQL connection URL |
| `spring.datasource.username` | — | Database username |
| `spring.datasource.password` | — | Database password |

Override any property via environment variables (e.g., `SERVER_PORT=8091`).
