# Registro de Elicitación y Análisis de Requisitos
* **Técnicas empleadas:** Observación directa en el laboratorio de cómputo, entrevista estructurada con encargado de soporte y análisis documental de bitácoras previas.
* **Hallazgos clave:** El 65% de los retrasos se deben a equipos marcados como disponibles cuando ya fueron entregados y a descripciones ambiguas de fallas de red.
* **Reglas de Negocio:**
  * **RN-01:** Un equipo en estado `PRESTADO` o `MANTENIMIENTO` no puede volver a prestarse hasta ser liberado.
  * **RN-02:** Todo préstamo exige una matrícula válida de 6 a 10 dígitos numéricos.
  * **RN-03:** Las fallas de tipo `RED` reciben automáticamente prioridad `CRITICA`.
