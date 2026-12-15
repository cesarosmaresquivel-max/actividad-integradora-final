# Procedimiento de Reversión de Versión (Rollback)
1. Identificar el último tag estable en Git (`git tag -l`).
2. Revertir el commit defectuoso en `main` mediante `git revert <commit-hash>` o desplegar el `.jar` del Release anterior (`v0.9.0`).
3. Restaurar copia de respaldo de `database/sigeslab_datos.csv`.
