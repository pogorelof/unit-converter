# Unit Converter

A small Spring Boot service for converting values: length, weight, and temperature.
It has a simple web interface (jQuery) and REST API.

## Stack
- Java 17 (Toolchain)
- Spring Boot 3.5 (spring-boot-starter-web)
- Gradle 
- Lombok
- Frontend: HTML/CSS + jQuery

## How to run
### Prerequisites
- JDK 17 installed locally
- Internet access to download dependencies from Maven Central

### Launching via Gradle Wrapper (recommended)
```bash
./gradlew bootRun
```
The application will launch at `http://localhost:8080`.

### Jar assembly and launch
```bash
./gradlew clean build
java -jar build/libs/unit-converter-0.0.1-SNAPSHOT.jar
```

## Web interface
After launching, open `http://localhost:8080/` — the `index.html` page is available with tabs:
- Length
- Weight
- Temperature

The result is displayed on the page below the form.

## REST API
Base path: `/convert`
Request body: JSON with fields:
- `from` — source unit of measurement
- `to` — target unit of measurement
- `value` — value (number)

### Length
POST `/convert/length`

Acceptable units: `mm`, `cm`, `m`, `km`, `in`, `ft`, `yd`, `mi`.

Example request:
```bash
curl -X POST http://localhost:8080/convert/length \
  -H 'Content-Type: application/json' \
  -d '{"from":"m","to":"ft","value":10}'
```
Example answer:
```json
3.280839895
```

### Weight
POST `/convert/weight`

Acceptable units: `mg`, `g`, `kg`, `oz`, `lb`.

Request example:
```bash
curl -X POST http://localhost:8080/convert/weight \
  -H "Content-Type: application/json" \
  -d '{"from":"kg","to":"g","value":2.5}'
```
Response example:
```json
5.511556554621939
```

### Temperature
POST `/convert/temperature`

Acceptable units: `C`, `F`, `K`.

Request example:
```bash
curl -X POST http://localhost:8080/convert/temperature \
  -H "Content-Type: application/json" \
  -d '{"from":"C","to":"F","value":36.6}'
```
Example response:
```json
97.88000000000001
```

### Validation and errors
If unsupported units are specified, the server will return `400 Bad Request` with the message:
```
Incorrect values
```
## Project structure
- `src/main/java/kz/pgrlv/unitconverter/controllers/ConvertController.java` — REST controller (endpoints `/convert/...`).
- `src/main/java/kz/pgrlv/unitconverter/services/ConvertService.java` — conversion business logic.
- `src/main/java/kz/pgrlv/unitconverter/dto/RequestDto.java` — input request model.
- `src/main/resources/static/` — frontend: `index.html`, `script.js`, `style.css`.
- `build.gradle` — Gradle/Java dependencies and configuration.

## Notes
- Default port: `8080` (can be overridden in `application.properties`).
- The project uses Lombok — make sure that Lombok annotation support is enabled in your IDE.

[roadmap.sh](https://roadmap.sh/projects/unit-converter)