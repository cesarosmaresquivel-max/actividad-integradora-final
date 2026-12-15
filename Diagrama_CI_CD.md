# Diagrama del Flujo CI/CD — SIGES-LAB

```mermaid
flowchart LR
    A[Push / PR a main o develop] --> B[Checkout Código]
    B --> C[Setup JDK 17 + Maven]
    C --> D[mvn clean test - JUnit 5]
    D --> E[Análisis Estático de Seguridad]
    E --> F[mvn package - JAR Ejecutable]
    F --> G{¿Es Tag v*?}
    G -- Sí --> H[Publicar GitHub Release v1.0.0]
    G -- No --> I[Guardar Artefacto en Actions]
```
