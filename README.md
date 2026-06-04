# PetClinic — Pruebas de Integración con H2

## Features

### 1. Unit Test → Tag v1.0.0
### 2. Integration Test → Tag v2.0.0

```bash
./mvnw clean test "-Dspring.profiles.active=h2"
```

---

## Integrantes y asignaciones

| Integrante | Pruebas de integración |
|---|---|
| Gabriel Haro Vargas | `testAssignSpecialtyToVet`, `testRemoveSpecialtyFromVet`, `testAssignDuplicate_ShouldFail` |
| Harold Santibañez | `testFindSpecialtiesByVet`, `testFindVetsBySpecialty`, `testFindSpecialtiesByVet_Empty` |
| Sayuri Travezaño | `testSetPrimarySpecialty`, `testSetPrimarySpecialty_OnlyOnePrimary`, `testSetPrimarySpecialty_NotAssigned` |

---

## Descripción

Proyecto Spring Boot basado en el sistema PetClinic. En esta entrega se implementaron pruebas de integración reales contra una base de datos H2 en memoria, sin el uso de mocks (`@Mock`, `@MockBean`, `Mockito.when`). Cada prueba trabaja directamente sobre los datos semilla definidos en `schema.sql` y `data.sql`, verificando el comportamiento real de la capa de servicios y la tabla `vet_specialties`.

---

## Trabajo por integrante

### Gabriel Haro Vargas
**Asignación A — Gestión de asignaciones (vet_specialties)**

Implementó `VetService` y `VetServiceImpl` usando `JdbcTemplate` para operar directamente sobre la tabla `vet_specialties`, y las siguientes pruebas de integración en `VetServiceTest`:

- `testAssignSpecialtyToVet` — asigna una especialidad a un vet y verifica la fila en `vet_specialties`.
- `testRemoveSpecialtyFromVet` — quita la asignación y confirma que desaparece.
- `testAssignDuplicate_ShouldFail` — re-asignar la misma PK compuesta `(vet_id, specialty_id)` lanza `DataIntegrityViolationException`.

**Git log:**

_(insertar captura de `git log --all --graph --oneline`)_

**Ejecución verde:**

_(insertar captura de `./mvnw clean test "-Dspring.profiles.active=h2"` con BUILD SUCCESS)_

---

### Harold Santibañez
**Asignación B — Consultas (vet_specialties)**

_(completar descripción)_

- `testFindSpecialtiesByVet` — `findSpecialtiesByVet(3)` devuelve las 2 especialidades semilla (surgery, dentistry).
- `testFindVetsBySpecialty` — `findVetsBySpecialty(1)` (radiology) devuelve los vets 2 y 5.
- `testFindSpecialtiesByVet_Empty` — un vet sin asignaciones (vet 1) devuelve lista vacía.

**Git log:**

_(insertar captura de `git log --all --graph --oneline`)_

**Ejecución verde:**

_(insertar captura de `./mvnw clean test "-Dspring.profiles.active=h2"` con BUILD SUCCESS)_

---

### Sayuri Travezaño
**Asignación C — Especialidad principal (is_primary)**

_(completar descripción)_

- `testSetPrimarySpecialty` — marca `is_primary=true` y verifica persistencia.
- `testSetPrimarySpecialty_OnlyOnePrimary` — al marcar una nueva principal, las demás del vet quedan en `false`.
- `testSetPrimarySpecialty_NotAssigned` — lanza excepción si la especialidad no está asignada al vet.

**Git log:**

_(insertar captura de `git log --all --graph --oneline`)_

**Ejecución verde:**

_(insertar captura de `./mvnw clean test "-Dspring.profiles.active=h2"` con BUILD SUCCESS)_

---

## Conflictos resueltos

| Integrante | Archivo en conflicto | Descripción del conflicto y resolución |
|---|---|---|
| Gabriel Haro Vargas | No hay archivo | Primero en mergear, sin conflictos |
| Harold Santibañez | No hay archivo | _(completar)_ |
| Sayuri Travezaño | No hay archivo | _(completar)_ |
