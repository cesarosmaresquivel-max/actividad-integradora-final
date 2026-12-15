# Patrones de Diseño, Acoplamiento, Cohesión y Refactorización

## 1. Patrones Implementados
1. **Object Pool (`com.sigeslab.patron.PoolEquipos`):** Gestiona un conjunto finito de equipos reutilizables (`adquirirEquipo` / `liberarEquipo`), evitando crear instancias duplicadas y garantizando exclusión mutua lógica sobre recursos físicos.
2. **Simple Factory (`com.sigeslab.patron.TicketFactory`):** Encapsula la lógica de creación de `TicketSoporte`, asignando automáticamente el prefijo `TCK-` y la prioridad (`CRITICA`, `ALTA`, `MEDIA`) según el tipo de incidencia.

## 2. Análisis de Acoplamiento y Cohesión
* **`PoolEquipos`:** Alta cohesión funcional (solo administra disponibilidad de inventario) y bajo acoplamiento (depende únicamente de `Equipo`).
* **`RepositorioCSV`:** Alta cohesión de persistencia; permite sustituirse por una base de datos SQL sin alterar `GestorLaboratorioService`.
* **`VentanaPrincipal`:** Desacoplada de la persistencia; interactúa exclusivamente con la fachada de servicio `GestorLaboratorioService`.

## 3. Refactorización Significativa Documentada
* **Antes:** La validación de formato de matrícula y la persistencia CSV estaban mezcladas dentro de los `ActionListener` de la interfaz Swing, impidiendo probar la lógica sin abrir ventanas gráficas.
* **Después:** Se extrajeron las validaciones al constructor de `Prestamo` y la persistencia a `RepositorioCSV`, permitiendo ejecutar las 10 pruebas unitarias en entorno headless (Ubuntu en GitHub Actions) como prueba de regresión automatizada.
