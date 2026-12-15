# Manual de Usuario — SIGES-LAB v1.0.0

## 1. Propósito y Requisitos
Guía operativa para encargados de laboratorio de cómputo. Requiere Java 17 o superior en Windows, Linux o macOS.

## 2. Acceso e Inicio
Ejecute `SIGES-LAB-1.0.0.jar` (o el script `ejecutar_sigeslab.bat` / `.sh`). No requiere usuario ni contraseña inicial; el inventario base carga automáticamente.

## 3. Procedimientos Paso a Paso
* **Pestaña 1 (Inventario de Equipos):** Capture `ID` (ej. `EQ-05`), `Nombre` y seleccione la `Categoría`. Presione **Registrar Equipo**.
* **Pestaña 2 (Préstamos y Devoluciones):** Ingrese un `ID Equipo` en estado `DISPONIBLE`, la `Matrícula` (6 a 10 dígitos) y el nombre del `Alumno`. Presione **Prestar Equipo** y conserve el folio `PR-XXXXXX` generado para la devolución.
* **Pestaña 3 (Soporte Técnico):** Seleccione tipo (`HARDWARE`, `RED`, `SOFTWARE`), laboratorio y descripción de al menos 5 caracteres. Presione **Generar Ticket**.

## 4. Errores Frecuentes y Soluciones
* *"El equipo no está disponible o no existe"*: Verifique en la Pestaña 1 que el estado sea `DISPONIBLE`.
* *"La matrícula debe contener entre 6 y 10 dígitos numéricos"*: Elimine letras o guiones de la matrícula.
