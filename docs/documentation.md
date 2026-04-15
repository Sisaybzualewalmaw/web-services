<div align="center">
<!-- Place Woldia University logo image here -->
<!-- Example: ![Woldia University Logo](./woldia-logo.png) -->

┌─────────────────────────────────────┐
│                                     │
│                                     │
│           ![alt text](image-1.png)                          │
│                                     │
└─────────────────────────────────────┘

## WOLDIA UNIVERSITY

### INSTITUTE OF TECHNOLOGY

### SCHOOL OF COMPUTING

### DEPARTMENT OF SOFTWARE ENGINEERING
**COURSE CODE:** Seng5127

**COURSE NAME:** WEB SERVICE
## INDIVIDUAL ASSIGNMENT

# SOAP WEB SERVICE
| | |
|:---|:---|
| **Name:** | SISAY BZUALEW |
| **ID:** | 147285 |
| **Submitted to:** | Instructor Demeke G. |
| **Date:** | April 15, 2026 |
| **Location:** | Woldia, Ethiopia |

</div>

# ShapeTool SOAP Web Service – Documentation

## 1. Project Overview
ShapeTool is a SOAP-based web service that calculates the area of five geometric shapes.
It is built using **Spring Boot + Spring-WS** following a **contract-first** approach.
## 2. XSD Design and Schema Structure

File: `src/main/resources/schemas/shapetools.xsd`

- **Namespace:** `http://example.com/shapetool`
- **elementFormDefault:** `qualified` — all elements must use the namespace

### Custom Type
```xml
<xs:simpleType name="positiveDouble">
    <xs:restriction base="xs:double">
        <xs:minExclusive value="0"/>
    </xs:restriction>
</xs:simpleType>
```
This restriction prevents zero or negative input values.
### Elements Defined
Each operation has a request and response element:
| Element | Fields |
|---|---|
| circleAreaRequest | radius (positiveDouble) |
| squareAreaRequest | side (positiveDouble) |
| rectangleAreaRequest | length, width (positiveDouble) |
| parallelogramAreaRequest | base, height (positiveDouble) |
| triangleAreaRequest | base, height (positiveDouble) |
| *Response (all) | area (xs:double) |
## 3. WSDL and Service Operations

File: `src/main/resources/wsdl/shapetool.wsdl`  
Auto-generated at runtime: `http://localhost:8080/ws/shapetool.wsdl`

- **Style:** document/literal (SOAP standard compliant)
- **Transport:** HTTP
- **Endpoint:** `http://localhost:8080/ws`
### Operations
| Operation | Input | Output |
|---|---|---|
| circleArea | radius | area |
| squareArea | side | area |
| rectangleArea | length, width | area |
| parallelogramArea | base, height | area |
| triangleArea | base, height | area |
## 4. Implementation

Framework: **Spring Boot 2.7.18 + Spring-WS 3.1.8**  
Language: **Java 11**

### Key Files
| File | Purpose |
|---|---|
| `ShapeToolEndpoint.java` | Handles all 5 SOAP operations and math logic |
| `WebServiceConfig.java` | Registers servlet, generates WSDL, loads XSD |
| `SoapFaultResolver.java` | Converts exceptions to SOAP Fault responses |
| `DemoApplication.java` | Spring Boot entry point |

### Math Formulas Used
| Shape | Formula |
|---|---|
| Circle | π × r² |
| Square | s² |
| Rectangle | l × w |
| Parallelogram | b × h |
| Triangle | 0.5 × b × h |
## 5. Validation Strategy

Validation happens at two levels:

1. **XSD level** — `positiveDouble` type rejects zero and negative values at the schema level
2. **Java level** — Each endpoint method checks `<= 0` and throws `IllegalArgumentException`
## 6. SOAP Fault Handling

`SoapFaultResolver.java` extends `SoapFaultMappingExceptionResolver`.  
When an `IllegalArgumentException` is thrown (e.g. negative input), it is automatically
converted into a proper SOAP Fault response:

```xml
<soapenv:Fault>
    <faultcode>soapenv:Server</faultcode>
    <faultstring>radius must be positive</faultstring>
</soapenv:Fault>

## 7. How to Run

```bash
"C:\apache-maven-3.9.14-bin\apache-maven-3.9.14\bin\mvn.cmd" spring-boot:run
```

Then open: `http://localhost:8080/ws/shapetool.wsdl`


## 8. How to Test (SoapUI)

1. Open SoapUI → New SOAP Project
2. Paste WSDL URL: `http://localhost:8080/ws/shapetool.wsdl`
3. SoapUI auto-generates requests for all 5 operations
4. Fill in values and click Send
5. Test fault handling by sending a negative value
