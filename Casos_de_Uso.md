# Catálogo de Casos de Uso — SIGES-LAB
* **CU-01 Registrar Equipo en Inventario:** Actor: Encargado de Lab. Flujo: Ingresa ID, nombre y categoría -> Sistema valida unicidad y persiste en CSV.
* **CU-02 Autorizar Préstamo de Equipo:** Actor: Encargado de Lab. Precondición: Equipo `DISPONIBLE`. Flujo: Ingresa ID equipo, matrícula y nombre -> `PoolEquipos` adquiere recurso y emite folio.
* **CU-03 Registrar Devolución:** Actor: Encargado de Lab. Flujo: Ingresa folio activo -> `PoolEquipos` libera equipo a `DISPONIBLE`.
* **CU-04 Gestionar Ticket de Soporte:** Actor: Encargado de Lab. Flujo: Selecciona tipo (`HARDWARE`, `RED`, `SOFTWARE`), laboratorio y descripción -> `TicketFactory` instancia ticket con prioridad asignada.
