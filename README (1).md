# SIGES-LAB — Sistema de Gestión de Soporte Técnico y Préstamo de Equipos de Laboratorio

**Versión:** `v1.0.0`  
**Autor:** Cesar Osmar Higuera Esquivel  
**Asignatura:** Ingeniería de Software  

---

## Descripción General
**SIGES-LAB** es una aplicación de escritorio desarrollada en **Java 17 (Swing + Maven)** diseñada para automatizar el control de inventario de hardware, la autorización y devolución de préstamos a estudiantes/docentes y la gestión de tickets de soporte técnico en laboratorios de cómputo.

---

## Índice de Entregables Obligatorios

| # | Entregable | Ubicación en el Repositorio |
|---|---|---|
| **1** | **Documentación Técnica y Artefactos IS** | [`01_Documentacion_Tecnica/`](./01_Documentacion_Tecnica/) ([Documento Integrador](./01_Documentacion_Tecnica/01_Documento_Integrador.md)) |
| **2** | **Gestión CI/CD y Control de Versiones** | [`02_Gestion_CI_CD/`](./02_Gestion_CI_CD/) y [`.github/workflows/ci-cd.yml`](./.github/workflows/ci-cd.yml) |
| **3** | **Producto de Software Funcional** | [`03_Software/`](./03_Software/) (Código fuente, pruebas JUnit y scripts) |
| **4** | **Manual de Usuario** | [`04_Manual_de_Usuario/Manual_de_Usuario.md`](./04_Manual_de_Usuario/Manual_de_Usuario.md) |
| **5** | **Registro de Pruebas, Trazabilidad y Calidad** | [`05_Pruebas_y_Calidad/Registro_de_Calidad.xlsx`](./05_Pruebas_y_Calidad/Registro_de_Calidad.xlsx) |
| **6** | **Video Demostrativo (3 min, 720p)** | [`06_Video_Demostrativo/`](./06_Video_Demostrativo/) (Ver enlace en Releases `v1.0.0`) |
| **7** | **Informe Individual de Colaboración Técnica** | [`07_Colaboracion_Tecnica/Informe_de_Colaboracion.md`](./07_Colaboracion_Tecnica/Informe_de_Colaboracion.md) |

---

## Instalación, Configuración y Ejecución Reproducible

### Requisitos Previos
* **Java Development Kit (JDK) 17** o superior.
* **Apache Maven 3.8+** (opcional si ejecutas el `.jar` compilado desde Releases).

### Ejecución desde Código Fuente
```bash
cd 03_Software
mvn clean test
mvn package
java -jar target/SIGES-LAB-1.0.0.jar
```

### Ejecución Directa (Scripts incluidos)
* **Windows:** Ejecutar doble clic en `03_Software/scripts/ejecutar_sigeslab.bat`
* **Linux / macOS:** Ejecutar `bash 03_Software/scripts/ejecutar_sigeslab.sh`
