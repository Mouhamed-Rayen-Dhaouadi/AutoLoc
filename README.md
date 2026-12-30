<p align="center"><img src="https://raw.githubusercontent.com/Mouhamed-Rayen-Dhaouadi/Mouhamed-Rayen-Dhaouadi/main/assets/autoloc.svg" width="600" alt="AutoLoc, back end for a car rental agency" /></p>

# AutoLoc

A REST API for a car rental agency, built with Spring Boot at ESPRIT. It manages agencies, vehicles, clients, bookings, contracts, payments, maintenance, equipment and employees.

**Stack:** Java 17, Spring Boot 4, Spring Data JPA, MySQL, MapStruct, Lombok, springdoc (Swagger).

## Design choices

The goal was to practise SOLID principles and design patterns on a real domain.

| Pattern | Where | Why |
|---|---|---|
| **Strategy** | `service/tarification` | Four pricing rules. A new one is a new class: no existing code changes. |
| **Factory** | `factory` | Creates PDF or Excel invoices without tying the caller to a class. |
| **Interface segregation** | `service/isp` | Reading, changing, notifying and reporting on vehicles are separate contracts. |
| **DTO and mapper** | `web/dto`, `web/mapper` | The employee API does not expose the database entity. |
| **Global error handler** | `web/exception` | Errors are handled in one place: 400 for invalid data, 404 for a missing id, 409 for a broken business rule. |
| **Aspects (AOP)** | `config` | Logging, timing (slow above 1000 ms) and error tracing for every service method, without touching the services. |
| **Scheduled tasks** | `scheduler` | At midnight, ended rentals free their vehicle. At 8:00, contracts ending within two days are logged. |

### Pricing rules

| `typeTarif` | Price |
|---|---|
| `standard` | daily rate × days |
| `weekend` | 10% off |
| `entreprise` | 15% off |
| `longueDuree` | 20% off |

## API

Each resource has the same five operations: list, read one, create, update and delete.

`/agences` `/vehicules` `/clients` `/reservations` `/contrats` `/paiements` `/maintenances` `/equipements` `/employes`

Two more groups:

- `/gestion` assigns an employee or a vehicle to an agency, and adds or removes vehicle equipment.
- `/recherches` exposes the derived-query searches (by brand, category, price, dates, sorted).

Example, the price of vehicle 1 for ten days at the long-term rate:

```
GET /tarifications/calculer/1?jours=10&typeTarif=longueDuree
```

## Run it

You need Java 17 and MySQL on port 3306. Set your own database user and password in `src/main/resources/application.properties`, then:

```bash
./mvnw spring-boot:run      # on Windows: mvnw.cmd spring-boot:run
```

The API starts on `http://localhost:8081`, with its documentation at `/swagger-ui/index.html`. The database is created on the first start.

Run the tests with `./mvnw test`. They use an in-memory H2 database, so MySQL is not needed.
