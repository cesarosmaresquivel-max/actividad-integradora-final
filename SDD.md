# Documento de Diseño de Software (SDD) — SIGES-LAB

## 1. Arquitectura General y Estilo Arquitectónico
Se adopta una **Arquitectura en Capas (Layered Architecture)** dividida en 4 niveles desacoplados:
1. **Capa de Presentación (`com.sigeslab.ui`):** Interfaz gráfica Java Swing (`VentanaPrincipal`).
2. **Capa de Servicio (`com.sigeslab.servicio`):** Orquestación de casos de uso y reglas de negocio (`GestorLaboratorioService`).
3. **Capa de Dominio y Patrones (`com.sigeslab.modelo`, `com.sigeslab.patron`):** Entidades (`Equipo`, `Prestamo`, `TicketSoporte`) y patrones (`PoolEquipos`, `TicketFactory`).
4. **Capa de Persistencia (`com.sigeslab.persistencia`):** Almacenamiento en CSV (`RepositorioCSV`).

## 2. Diseño de Seguridad e Integridad
* Validación defensiva en constructores de entidades (`IllegalArgumentException` ante entradas nulas, vacías o matrículas fuera de formato).
* Ausencia total de credenciales hardcodeadas verificada por análisis estático en CI.
