# Country Routing Service

Spring Boot REST service that calculates land routes between countries.
Documentation located at 'Backend Developer Test Java.pdf'


### Prerequisites
- Java 21
- Maven 3.14

## Quick Start
### Build
```bash
# On Mac/Linux
./mvnw clean package

# On Windows
mvnw.cmd clean package
```

### Run
```bash
# On Mac/Linux
./mvnw spring-boot:run

# On Windows
mvnw.cmd spring-boot:run
```

Test:
```bash
curl http://localhost:8080/routing/CZE/ITA
```

Expected response:
```json
{"route":["CZE","AUT","ITA"]}
```

## API
### GET /routing/{origin}/{destination}
Returns the shortest land route between two countries.
**Response:**
```json
{
  "route": ["CZE", "AUT", "ITA"]
}
```

**Error cases:**
- Returns 400 if no land route exists

### Examples
Czech Republic to Italy:
```bash
curl http://localhost:8080/routing/CZE/ITA
```

Response:
```json
{"route":["CZE","AUT","ITA"]}
```

No land route (Australia to Brazil):
```bash
curl http://localhost:8080/routing/RUS/CAN
```
Response: `400 Bad Request`

## Implementation
The service uses BFS (Breadth-First Search) to find the shortest path between countries. 
Country border data is loaded from `countries.json` on application startup.
