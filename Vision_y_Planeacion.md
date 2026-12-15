# Visión, Contextualización y Planeación — SIGES-LAB

## 1. Planteamiento del Problema
En los laboratorios de cómputo universitarios, el registro manual en bitácoras físicas ocasiona extravío de equipos, duplicidad de préstamos sobre un mismo recurso y falta de trazabilidad en el seguimiento de fallas técnicas reportadas por docentes y alumnos.

## 2. Justificación y Propuesta de Solución
Desarrollar **SIGES-LAB**, una aplicación de escritorio multiplataforma en Java 17 que centraliza el inventario, bloquea automáticamente equipos prestados mediante un *Object Pool*, clasifica incidencias con un *Simple Factory* y persiste el estado en almacenamiento local CSV sin requerir infraestructura externa compleja.

## 3. Objetivos
* **General:** Implementar un sistema funcional, verificable y mantenible para gestionar préstamos de equipo y soporte técnico en laboratorios de cómputo.
* **Específicos:**
  1. Controlar el ciclo de vida de disponibilidad del inventario (`DISPONIBLE`, `PRESTADO`, `MANTENIMIENTO`).
  2. Validar la identidad del solicitante mediante matrícula numérica de 6 a 10 dígitos.
  3. Automatizar la priorización de tickets de soporte técnico según su categoría (`RED`, `HARDWARE`, `SOFTWARE`).

## 4. Partes Interesadas y Usuarios
* **Encargado de Laboratorio (Usuario Principal):** Administra inventario, autoriza préstamos/devoluciones y gestiona tickets.
* **Estudiantes y Docentes (Usuarios Indirectos):** Solicitan equipos y reportan incidencias técnicas.

## 5. Alcance, Delimitaciones y Viabilidad
* **Alcance:** Gestión local de inventario, préstamos, devoluciones y tickets con persistencia CSV.
* **Delimitación:** No incluye sincronización en la nube ni lectores biométricos en esta versión `v1.0.0`.
* **Viabilidad:** Alta viabilidad técnica y económica al utilizar herramientas Open Source (JDK 17, Maven, JUnit 5, GitHub Actions).

## 6. Metodología y Cronograma
Se aplicó un enfoque **iterativo e incremental** en 4 sprints:
1. **Sprint 1:** Elicitación, SRS v0.1 y casos de uso.
2. **Sprint 2:** Diseño arquitectónico, diagramas UML y prototipos de patrones en Java.
3. **Sprint 3:** Integración de GUI Swing, persistencia CSV y pruebas JUnit 5.
4. **Sprint 4:** Automatización CI/CD en GitHub Actions, validación y liberación `v1.0.0`.
