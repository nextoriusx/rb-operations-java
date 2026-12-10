
# Guía de contribución y mantenimiento – RB Operations

## 1. Objetivo

Establecer los procedimientos para administrar cambios, documentar incidencias, ejecutar pruebas y mantener la trazabilidad del prototipo académico RB Operations.

Proyecto desarrollado para la Fase IV – Resultados de Universidad Tecmilenio.

## 2. Tecnologías

- Java 17
- Apache Maven
- JUnit 5
- Git y GitHub
- GitHub Actions
- Travis CI
- API REST local

## 3. Organización del repositorio

- `master`: rama principal de referencia.
- `develop`: rama de integración.
- `feature/*`: desarrollo de nuevas funcionalidades.
- `docs/*`: actualización de documentación.
- `release/*`: preparación de versiones candidatas.

## 4. Procedimiento para realizar cambios

1. Seleccionar una actividad registrada en GitHub Issues.
2. Identificar el objetivo y los criterios de aceptación.
3. Crear una rama a partir de `develop`.
4. Realizar los cambios necesarios.
5. Ejecutar las pruebas correspondientes.
6. Registrar los cambios mediante un commit.
7. Crear un Pull Request hacia `develop`.
8. Revisar los resultados de integración continua.
9. Integrar los cambios si cumplen los criterios definidos.
10. Actualizar el estado del Issue.

## 5. Convenciones de commits

Utilizar mensajes claros y descriptivos.

Ejemplos:

- `feat: add DAILY validation`
- `fix: prevent duplicate records`
- `test: add JUnit 5 validation`
- `docs: update installation guide`
- `ci: update Maven test workflow`

## 6. Gestión de incidencias

Cada Issue debe incluir:

- Descripción del problema o requerimiento.
- Análisis.
- Solución propuesta.
- Prioridad.
- Dependencias.
- Criterios de aceptación.
- Resultado esperado.

Los Issues se organizan mediante etiquetas, responsables y milestones Beta o RC.

## 7. Validación automatizada

Antes de integrar cambios, ejecutar:

```bash
mvn -B clean test
```

Comprobar:

- Compilación exitosa.
- Ejecución de JUnit 5.
- Cero fallos.
- Cero errores.

La ejecución previamente validada registró nueve pruebas aprobadas.

## 8. Integración continua

El proyecto utiliza GitHub Actions y Travis CI para verificar automáticamente la compilación y las pruebas.

Antes de completar un Pull Request, revisar los resultados disponibles en la sección Checks.

## 9. Mantenimiento de documentación

Actualizar los documentos correspondientes cuando cambien los requisitos, componentes o procedimientos:

- `README.md`
- `docs/architecture.mmd`
- `docs/requirements.md`
- `docs/installation.md`
- `docs/configuration.md`
- `docs/user-guide.md`
- `docs/admin-guide.md`

## 10. Seguridad y restricciones

RB Operations es un prototipo académico.

- Utilizar exclusivamente datos sintéticos.
- No incluir información confidencial.
- No publicar credenciales ni claves privadas.
- No utilizar el prototipo en producción.
- Documentar las limitaciones de seguridad.
- Mantener las claves de laboratorio fuera del código fuente.

## 11. Criterios para aceptar contribuciones

Una contribución podrá integrarse cuando:

- El cambio esté documentado.
- Se hayan ejecutado las pruebas aplicables.
- No existan fallos de compilación.
- Los resultados de CI sean satisfactorios.
- Se mantenga la trazabilidad en GitHub.
- Se respeten las limitaciones académicas del proyecto.

## 12. Alcance

Este documento establece un procedimiento académico de colaboración y mantenimiento. No constituye un procedimiento autorizado para los sistemas productivos de Master Drilling.
