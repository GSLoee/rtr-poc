# RTR PACS Message Transformation - Spring Boot Microservices PoC

## Project Overview

This is a **Proof of Concept (PoC)** Spring Boot microservice system that transforms financial institution CSV messages into ISO 20022 PACS.008 (FIToFI Customer Credit Transfer) messages and validates them according to RTR (Real-Time Rail) and ISO 20022 business rules.

## Architecture

```
CSV File
   ↓
csv-to-pacs008-service (port 8081)
   - Parse CSV
   - Map to PACS.008 structure
   - Validate against rule engine
   - Generate PACS.008 or PACS.002 error response
   ↓
pacs-orchestrator-service (port 8082)
   - Receive PACS.008
   - Re-validate using rule engine
   - Generate PACS.002 positive (ACCP) or negative (RJCT)
```

## Microservice Summary

### Service 1: CSV-to-PACS.008 (Port 8081)
- Reads CSV file (`financial-institution-message.csv`)
- Maps CSV rows to PACS.008 transaction structure
- Validates against XSD schema + JSON rule engine
- Returns PACS.008 XML if valid
- Returns PACS.002 rejection (RJCT) if validation fails
- Forwards valid PACS.008 to orchestrator service

### Service 2: PACS Orchestrator (Port 8082)
- Accepts PACS.008 XML messages
- Re-validates using independent rule engine
- Returns PACS.002 acknowledgment (ACCP for success, RJCT for failure)
- Acts as central validation and routing hub

## Dependencies

| Dependency | Version | Purpose |
|------------|---------|---------|
| Spring Boot Starter Web | 3.1.4 | REST API endpoints & Spring MVC |
| Spring Boot Starter Validation | 3.1.4 | Bean validation |
| Spring Boot Starter Actuator | 3.1.4 | Health & metrics |
| Spring Boot Starter Log4j2 | 3.1.4 | Logging |
| Jackson Databind | 3.1.4 | JSON parsing (rules) |
| Apache Commons CSV | 1.10.0 | CSV parsing |
| Jakarta XML Bind (JAXB) | 4.0.0 | XML marshalling/unmarshalling |
| JAXB Runtime | 4.0.3 | JAXB implementation |
| Jakarta XML XPath API | 2.0.0 | XPath rule evaluation |
| SpringDoc OpenAPI | 2.1.0 | Auto API documentation |
| Lombok | Latest | Boilerplate removal |
| Maven Compiler Plugin | 3.10.1 | Java 17 compilation |
| Maven Surefire Plugin | 3.0.0-M7 | Test execution |

## Build Instructions

### Prerequisites
- Java 17 (Eclipse Temurin JDK 17.0.17+10 or compatible)
- Maven 3.8.6+ OR use Maven Wrapper (included)

### Build Both Services

#### Windows (Using Maven Wrapper - Recommended)

```powershell
cd "C:\Users\gurno\OneDrive\Documents\RTR TESTING\csv-to-pacs008-service"
.\mvnw.cmd -q -DskipTests clean package

cd "..\pacs-orchestrator-service"
.\mvnw.cmd -q -DskipTests clean package
```

#### Linux/Mac (Using Maven Wrapper)

```bash
cd ~/RTR\ TESTING/csv-to-pacs008-service
./mvnw -q -DskipTests clean package

cd ../pacs-orchestrator-service
./mvnw -q -DskipTests clean package
```

#### Using Local Maven Installation

```powershell
cd "C:\Users\gurno\OneDrive\Documents\RTR TESTING\csv-to-pacs008-service"
mvn -q -DskipTests clean package

cd "..\pacs-orchestrator-service"
mvn -q -DskipTests clean package
```

## Run Instructions

### Terminal 1: Start CSV-to-PACS.008 Service

```powershell
cd "C:\Users\gurno\OneDrive\Documents\RTR TESTING\csv-to-pacs008-service"
java -jar target/csv-to-pacs008-service-0.0.1-SNAPSHOT.jar
```

Service starts on `http://localhost:8081`

### Terminal 2: Start Orchestrator Service

```powershell
cd "C:\Users\gurno\OneDrive\Documents\RTR TESTING\pacs-orchestrator-service"
java -jar target/pacs-orchestrator-service-0.0.1-SNAPSHOT.jar
```

Service starts on `http://localhost:8082`

## REST API Examples

### Upload CSV to Service 1

```bash
curl -X POST http://localhost:8081/api/v1/csv/upload \
  -F "file=@financial-institution-message.csv"
```

Expected Response (valid PACS.008):
```xml
<?xml version="1.0" encoding="UTF-8"?>
<Pacs008>
  <NbOfTxs>2</NbOfTxs>
  <TtlIntrBkSttlmAmt>300.00</TtlIntrBkSttlmAmt>
  <Tx>
    <InstrId>INSTR-1</InstrId>
    <InstdAmt>100.00</InstdAmt>
    <Ccy>CAD</Ccy>
    <DebtorAccount>12345-00001</DebtorAccount>
    <CreditorAccount>54321-00001</CreditorAccount>
  </Tx>
</Pacs008>
```

### Validate PACS.008 in Service 2

```bash
curl -X POST http://localhost:8082/api/v1/orchestrator/validate \
  -H "Content-Type: application/xml" \
  -d @pacs008_example.xml
```

Expected Response (success):
```xml
<?xml version="1.0" encoding="UTF-8"?>
<Pacs002>
  <Status>ACCP</Status>
</Pacs002>
```

## Rule Engine & JSON Rules

### Rules Implemented (PoC)

The rule engine validates PACS.008 messages against:

| Rule ID | Description | Type |
|---------|-------------|------|
| R4 | Total amount = sum of transactions | FATAL |
| R8 | NbOfTxs must equal transaction count | FATAL |
| D | Currency must be CAD | FATAL |
| C | Debtor & Creditor accounts mandatory | FATAL |

### JSON Rule File

Located in: `src/main/resources/rules/iso20022-rules.json`

```json
[
  { "id": "R4", "description": "Total sum must equal sum of transactions", "type": "FATAL" },
  { "id": "R8", "description": "Number of transactions must match NbOfTxs", "type": "FATAL" },
  { "id": "D", "description": "Settlement currency must be CAD", "type": "FATAL" },
  { "id": "C", "description": "Debtor and Creditor accounts mandatory", "type": "FATAL" }
]
```

### Updating Business Rules

1. Edit `src/main/resources/rules/iso20022-rules.json` in each service
2. Update `src/main/java/{csvpacs|orch}/rules/RuleEngine.java` with validation logic
3. Rebuild: `mvn clean package`

## XSD Schema Validation

PACS message schemas are in `src/main/resources/xsd/`:
- `pacs.008.xsd` - ISO 20022 PACS.008 structure
- `pacs.002.xsd` - ISO 20022 PACS.002 acknowledgment structure

Services use JAXB for XML validation during marshalling/unmarshalling.

## Project Structure

```
RTR TESTING/
├── csv-to-pacs008-service/
│   ├── pom.xml
│   ├── mvnw.cmd / mvnw
│   ├── src/main/java/com/example/csvpacs/
│   │   ├── CsvToPacs008ServiceApplication.java
│   │   ├── controller/UploadController.java
│   │   ├── service/CsvProcessorService.java
│   │   ├── model/pacs/{Pacs008.java, Pacs002.java}
│   │   └── rules/{RuleEngine.java, Rule.java, JsonRuleLoader.java}
│   └── src/main/resources/
│       ├── application.yml
│       ├── rules/iso20022-rules.json
│       ├── xsd/{pacs.008.xsd, pacs.002.xsd}
│       ├── financial-institution-message.csv
│       └── examples/{pacs008_example.xml, pacs002_example.xml}
│
└── pacs-orchestrator-service/
    ├── pom.xml
    ├── mvnw.cmd / mvnw
    ├── src/main/java/com/example/orch/
    │   ├── PacsOrchestratorApplication.java
    │   ├── controller/OrchestratorController.java
    │   ├── service/OrchestratorService.java
    │   ├── model/{Pacs008.java, Pacs002.java}
    │   └── rules/{RuleEngine.java, Rule.java, JsonRuleLoader.java}
    ├── src/main/resources/
    │   ├── application.yml
    │   ├── rules/iso20022-rules.json
    │   └── xsd/pacs.008.xsd
    └── src/test/java/com/example/orch/
        └── service/OrchestratorServiceTest.java
```

## Example PACS.002 Error Response

If validation fails, Service 1 or Service 2 returns PACS.002 rejection:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<Pacs002>
  <Status>RJCT</Status>
  <Reasons>
    <Reason>R8: NbOfTxs must equal number of transactions</Reason>
  </Reasons>
</Pacs002>
```

## Testing

Run unit tests:

```powershell
cd pacs-orchestrator-service
mvn test
```

## Docker (Optional)

Build and run in Docker:

```powershell
docker build -t csv-to-pacs008:latest ./csv-to-pacs008-service
docker build -t pacs-orchestrator:latest ./pacs-orchestrator-service

docker run -p 8081:8081 csv-to-pacs008:latest
docker run -p 8082:8082 pacs-orchestrator:latest
```

## Summary

This PoC demonstrates:
✓ CSV parsing and transformation to ISO 20022  
✓ JSON-driven rule engine with pluggable validation logic  
✓ Microservices architecture with REST APIs  
✓ JAXB XML marshalling/unmarshalling  
✓ XSD schema validation  
✓ Spring Boot best practices  

**Version:** 0.0.1-SNAPSHOT  
**Status:** Proof of Concept  
**Last Updated:** January 28, 2026
- Spring Boot Starter Actuator: health & metrics
- Spring Boot Starter Test: tests
- Spring Boot Starter Log4j2: logging
- Jackson Databind: JSON rule handling
- Apache Commons CSV: CSV parsing
- Jakarta XML Bind (JAXB): marshalling PACS XML
- Jakarta XPath APIs: XML/XPath evaluation
- Springdoc OpenAPI: API docs
- Lombok: boilerplate removal (optional)

How to run (Maven)
1. Build both services:

```bash
cd "csv-to-pacs008-service"
mvn -DskipTests package
cd "../pacs-orchestrator-service"
mvn -DskipTests package
```

2. Run each service (or run from VS Code):

```bash
cd csv-to-pacs008-service
mvn spring-boot:run
# in another terminal
cd pacs-orchestrator-service
mvn spring-boot:run
```

Docker (optional)
- Dockerfiles are not included in PoC; you can containerize each service using standard OpenJDK 17 images.

Example REST calls
- Upload CSV to csv-to-pacs008-service (returns PACS.008 XML or PACS.002 error):

```bash
curl -X POST "http://localhost:8081/api/v1/csv/upload" -F "file=@csv-to-pacs008-service/src/main/resources/financial-institution-message.csv"
```

- Orchestrator validate endpoint (send PACS.008 XML):

```bash
curl -X POST "http://localhost:8082/api/v1/orchestrator/validate" -H "Content-Type: application/xml" --data-binary @csv-to-pacs008-service/src/main/resources/examples/pacs008_example.xml
```

Example outputs
- `csv-to-pacs008-service/src/main/resources/examples/pacs008_example.xml` — example valid PACS.008
- `csv-to-pacs008-service/src/main/resources/examples/pacs002_example.xml` — example negative PACS.002

Notes & next steps
- The PoC provides a minimal rule engine and simplified XSDs. For production you must incorporate the full ISO20022 XSDs for PACS.008 and PACS.002, extend the `RuleEngine` to cover all rules A–H, add participant registry checks, implement XPath-based rules and mapping to RFC error codes, and add end-to-end integration tests.
