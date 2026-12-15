# Especificación de Requisitos de Software (SRS v1.0) — SIGES-LAB

## 1. Requisitos Funcionales
| ID | Descripción | Origen | Prioridad | Criterio de Aceptación | Estado |
|---|---|---|---|---|---|
| **RF-01** | Registrar equipos en el inventario con ID único, nombre y categoría. | Entrevista Encargado | Alta | El equipo aparece en tabla como `DISPONIBLE` y rechaza IDs duplicados. | Implementado |
| **RF-02** | Registrar préstamos validando matrícula (6-10 dígitos) y disponibilidad del equipo. | RN-01, RN-02 | Alta | Genera folio `PR-XXXXXX` y cambia estado del equipo a `PRESTADO`. | Implementado |
| **RF-03** | Registrar devolución por folio liberando el equipo en el pool. | Observación Lab | Alta | El préstamo pasa a `DEVUELTO` y el equipo vuelve a `DISPONIBLE`. | Implementado |
| **RF-04** | Crear y actualizar estado de tickets de soporte (`ABIERTO` -> `EN_PROCESO` -> `RESUELTO`). | RN-03 | Media | Asigna prioridad automática (`CRITICA`, `ALTA`, `MEDIA`) según tipo. | Implementado |

## 2. Requisitos No Funcionales (Medibles)
| ID | Categoría | Especificación Verificable | Criterio de Medición | Estado |
|---|---|---|---|---|
| **RNF-01** | Rendimiento | El tiempo de registro y persistencia CSV de una operación no debe exceder **200 ms** en local. | Medido mediante ejecución de suite JUnit (`mvn test` < 2 s total). | Verificado |
| **RNF-02** | Confiabilidad | El sistema debe mantener el **100%** de integridad del inventario tras reiniciar la aplicación. | Carga exitosa desde `sigeslab_datos.csv` sin pérdida de registros. | Verificado |
| **RNF-03** | Seguridad | Cero credenciales, tokens o contraseñas embebidas en el código fuente. | Validado automáticamente en el paso 4 del pipeline `ci-cd.yml`. | Verificado |
| **RNF-04** | Mantenibilidad | Cobertura de pruebas unitarias sobre las reglas de negocio principales (>= 10 casos de prueba). | 10/10 pruebas JUnit 5 aprobadas en CI. | Verificado |
