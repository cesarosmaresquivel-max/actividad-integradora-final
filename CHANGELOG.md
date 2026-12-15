# Registro de Cambios Relevantes
1. **Cambio 1 (`feat/modelo-patrones`):** Implementación de `PoolEquipos` y `TicketFactory` para desacoplar reglas de asignación y priorización.
2. **Cambio 2 (`refactor/persistencia-csv`):** Separación de lectura/escritura CSV de la UI Swing para habilitar pruebas automatizadas en CI.
3. **Cambio 3 (`fix/validacion-matricula`):** Incorporación de validación regex `\d{6,10}` en `Prestamo` tras detectar aceptación de cadenas vacías en pruebas límite.
