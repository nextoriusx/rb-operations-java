
# Manual del administrador – RB Operations

**Proyecto:** RB Operations  
**Institución:** Universidad Tecmilenio  
**Asignatura:** Taller de productividad basada en herramientas tecnológicas  
**Etapa:** Fase IV – Resultados  
**Versión:** 1.0 – Prototipo académico  
**Entorno:** Java 17, Apache Maven, JUnit 5, GitHub Actions y Travis CI

---

## 1. Objetivo

Establecer los procedimientos básicos para administrar, configurar, verificar y mantener el prototipo académico RB Operations.

Este manual está dirigido al responsable técnico encargado de ejecutar la aplicación localmente, mantener el código fuente y supervisar las pruebas automatizadas.

El sistema utiliza exclusivamente datos sintéticos y no está autorizado para operaciones productivas de Master Drilling.

## 2. Descripción general

RB Operations es un prototipo desarrollado en Java para validar información operativa relacionada con proyectos de perforación Raise Boring.

Contempla dos dominios funcionales:

### 2.1 DAILY

Permite validar registros de turnos operativos mediante:

- Verificación de turnos completos de 720 minutos.
- Rechazo de registros cuya duración no cumpla las reglas establecidas.
- Prevención de duplicidades mediante claves de operación.
- Cálculo de rendimiento operativo en metros por hora.
- Almacenamiento temporal en memoria.

### 2.2 PLANT RECONT

Permite realizar conciliaciones entre inventario físico y contable, calculando las diferencias de cantidades registradas.

El alcance corresponde a una demostración académica y no constituye una integración con inventarios corporativos.

## 3. Requisitos de administración

Para preparar el entorno se requiere:

| Componente | Requisito |
|---|---|
| Java | JDK 17 |
| Maven | Versión compatible con el proyecto |
| Git | Cliente Git |
| Sistema operativo | Windows o Linux compatible |
| Editor | VS Code u otro editor de código |
| Internet | Necesario para descargar dependencias y acceder a GitHub |
| Repositorio | nextoriusx/rb-operations-java |

El administrador debe contar con permisos suficientes para ejecutar comandos locales y gestionar el repositorio conforme a los accesos autorizados.

## 4. Administración del repositorio

El código fuente está alojado en:

https://github.com/nextoriusx/rb-operations-java

### 4.1 Estructura de ramas

- `master`: rama principal del repositorio.
- `develop`: rama utilizada para integrar cambios.
- `feature/*`: ramas destinadas a funcionalidades específicas.
- `docs/*`: ramas destinadas a modificaciones de documentación.

### 4.2 Procedimiento de actualización

1. Acceder al repositorio.
2. Seleccionar la rama `develop`.
3. Crear una rama para los cambios propuestos.
4. Realizar las modificaciones correspondientes.
5. Crear un Pull Request hacia `develop`.
6. Revisar los resultados de integración continua.
7. Integrar el Pull Request cuando cumpla los criterios establecidos.

No se recomienda modificar directamente las ramas principales sin una revisión previa.

## 5. Configuración del entorno

### 5.1 Verificar Java

Ejecutar:

```bash
java -version
javac -version
```

Ambos comandos deben identificar una instalación compatible con Java 17.

### 5.2 Verificar Maven

```bash
mvn -version
```

Comprobar que Maven detecte el JDK configurado.

### 5.3 Obtener el proyecto

```bash
git clone https://github.com/nextoriusx/rb-operations-java.git
cd rb-operations-java
git checkout develop
```

### 5.4 Compilar

```bash
mvn clean compile
```

### 5.5 Ejecutar pruebas

```bash
mvn clean test
```

La última ejecución documentada del proyecto registró:

- 9 pruebas ejecutadas.
- 9 pruebas aprobadas.
- 0 fallos.
- 0 errores.
- 0 pruebas omitidas.

Estos resultados corresponden a la ejecución verificada, no garantizan que futuras modificaciones estén libres de defectos.

## 6. Configuración de seguridad académica

El prototipo utiliza una clave temporal de laboratorio mediante la variable de entorno:

`RB_DEMO_API_KEY`

### 6.1 Configuración en Linux

```bash
export RB_DEMO_API_KEY='clave-aleatoria-de-laboratorio'
```

### 6.2 Configuración en PowerShell

```powershell
$env:RB_DEMO_API_KEY="clave-aleatoria-de-laboratorio"
```

La clave utilizada deberá ser ficticia, no reutilizada y suficientemente compleja.

### 6.3 Restricciones

- No publicar claves reales en GitHub.
- No incorporar información confidencial.
- No utilizar credenciales corporativas.
- Mantener la API limitada al entorno local.
- No exponer los servicios directamente a Internet.

La clave académica no constituye un sistema completo de autenticación y autorización.

## 7. Administración del servidor local

La aplicación incorpora un servidor HTTP Java para ejecutar servicios REST locales.

### 7.1 Iniciar el servidor

Una vez compilado el código y configurada la variable de entorno:

```bash
java -cp out mx.academic.rb.ApiServer
```

Este comando corresponde al procedimiento de compilación manual que genera las clases en `out`. Antes de ejecutarlo, consultar las instrucciones de instalación para garantizar que se dispone de las clases compiladas y dependencias necesarias.

### 7.2 Dirección local

El entorno académico documenta la siguiente dirección:

`http://127.0.0.1:8080`

### 7.3 Servicios documentados

**DAILY**

`POST /api/v1/daily`

**PLANT RECONT**

`POST /api/v1/plant-recont`

Los servicios intercambian datos en formato JSON.

### 7.4 Detención

Para detener una ejecución manual del servidor, utilizar `Ctrl + C` en la terminal donde se inició.

Al finalizar el proceso, los registros almacenados temporalmente en memoria pueden perderse.

## 8. Administración de pruebas automatizadas

El proyecto utiliza JUnit 5 y Apache Maven.

### 8.1 Ejecutar todas las pruebas

```bash
mvn clean test
```

### 8.2 Interpretar resultados

Revisar los siguientes indicadores:

- Tests run: total de pruebas ejecutadas.
- Failures: pruebas con resultados no esperados.
- Errors: errores durante la ejecución.
- Skipped: pruebas omitidas.
- BUILD SUCCESS: ejecución Maven satisfactoria.
- BUILD FAILURE: error de compilación, pruebas u otra fase del proceso.

La validación debe repetirse después de modificaciones al código.

### 8.3 Gestión de fallos

Cuando una prueba falle:

1. Revisar el registro de ejecución.
2. Identificar la prueba afectada.
3. Analizar el cambio que originó el problema.
4. Corregir el código o los datos de prueba.
5. Ejecutar nuevamente Maven.
6. Documentar el resultado en GitHub Issues.

No debe declararse una validación exitosa si existen pruebas fallidas o errores sin resolver.

## 9. Administración de integración continua

RB Operations utiliza GitHub Actions y Travis CI para automatizar comprobaciones técnicas.

### 9.1 GitHub Actions

El administrador debe:

1. Abrir la pestaña `Actions`.
2. Seleccionar el workflow de pruebas Maven.
3. Revisar el resultado de ejecución.
4. Consultar los logs si existe un error.
5. Verificar que las comprobaciones estén aprobadas antes de integrar cambios.

### 9.2 Travis CI

Acceder a:

https://app.travis-ci.com/

Seleccionar el repositorio `nextoriusx/rb-operations-java`.

Revisar:

- Rama procesada.
- Commit asociado.
- Estado del build.
- Versión de Java.
- Registro de compilación.
- Resultado de pruebas.

### 9.3 Evidencia validada

La ejecución manual documentada de Travis CI corresponde al Build #1, completado satisfactoriamente con Java 17 y Maven.

Se registraron nueve pruebas JUnit 5 aprobadas, sin fallos ni errores.

**Evidencia:**

https://app.travis-ci.com/github/nextoriusx/rb-operations-java/builds/279346599

## 10. Administración de documentación

La documentación se organiza dentro del directorio `docs`.

Los archivos contemplados incluyen:

- `architecture.mmd`: diagrama de arquitectura.
- `requirements.md`: requisitos técnicos.
- `installation.md`: procedimiento de instalación.
- `configuration.md`: configuración de la aplicación.
- `user-guide.md`: manual del usuario.
- `admin-guide.md`: manual del administrador.

El administrador debe mantener estos documentos actualizados cuando cambien los procedimientos, componentes o requisitos.

Los documentos propuestos que todavía no existan deben conservarse como pendientes hasta su incorporación.

## 11. Control de incidencias

Las incidencias del proyecto se administran mediante GitHub Issues.

### 11.1 Registro

Cada incidencia debe contener:

- Descripción del problema.
- Análisis técnico.
- Solución propuesta.
- Prioridad.
- Dependencias.
- Criterios de aceptación.
- Evidencia de resolución.

### 11.2 Seguimiento

Utilizar el tablero de proyecto para identificar actividades pendientes, en progreso, en revisión y completadas.

No cerrar incidencias sin evidencias suficientes para justificar el cumplimiento de sus criterios de aceptación.

## 12. Mantenimiento preventivo

Se recomienda realizar las siguientes actividades:

| Actividad | Frecuencia recomendada |
|---|---|
| Verificar compilación | Después de cada cambio |
| Ejecutar pruebas JUnit | Después de cada cambio |
| Revisar GitHub Actions | En cada Pull Request |
| Revisar Travis CI | En cada compilación configurada |
| Revisar dependencias | Periódicamente |
| Actualizar documentación | Cuando cambie el proyecto |
| Revisar incidencias | Durante cada ciclo de trabajo |
| Revisar exposición de secretos | Antes de publicar cambios |

Las frecuencias son recomendaciones administrativas, no tareas automatizadas actualmente por el sistema.

## 13. Solución de problemas

### 13.1 Java no reconocido

**Posible causa:** JDK no instalado o variable PATH incorrecta.

**Acción:** verificar la instalación y configurar las variables del entorno.

### 13.2 Maven no reconocido

**Posible causa:** Maven no instalado o configuración PATH incorrecta.

**Acción:** comprobar la instalación y ejecutar nuevamente `mvn -version`.

### 13.3 Fallo de compilación

**Posibles causas:**

- Dependencias no disponibles.
- Errores en el código.
- Incompatibilidad de versiones.

**Acción:** revisar los mensajes de error y validar el archivo `pom.xml`.

### 13.4 Fallo en pruebas JUnit

**Acción:** identificar la prueba fallida, revisar sus condiciones y ejecutar nuevamente las pruebas después de corregir el problema.

### 13.5 Puerto HTTP ocupado

**Posible causa:** otro proceso utiliza el puerto 8080.

**Acción:** identificar el proceso que ocupa el puerto y detenerlo cuando corresponda, o revisar la configuración de la aplicación.

### 13.6 Error de autenticación académica

**Posible causa:** variable `RB_DEMO_API_KEY` ausente o incorrecta.

**Acción:** verificar la variable de entorno y reiniciar el servidor si es necesario.

### 13.7 Datos desaparecidos

**Causa esperada:** almacenamiento temporal en memoria.

**Acción:** volver a utilizar datos sintéticos para las pruebas. La persistencia no forma parte del alcance actual.

## 14. Limitaciones administrativas y de seguridad

El prototipo no incorpora actualmente:

- Base de datos persistente.
- Administración completa de usuarios y roles.
- Autenticación corporativa.
- HTTPS/TLS para la demostración local.
- Funciones de aprobación operativa.
- Sincronización offline.
- Despliegue de producción.
- Integración directa con sistemas corporativos.

Por lo tanto, no debe utilizarse para administrar información real de proyectos o procesos productivos.

## 15. Procedimiento de recuperación

En caso de fallo local:

1. Detener la aplicación.
2. Revisar los logs y el mensaje de error.
3. Verificar las versiones de Java y Maven.
4. Comprobar las variables de entorno.
5. Confirmar que el código corresponde a una revisión válida.
6. Ejecutar `mvn clean test`.
7. Reiniciar el servidor cuando las verificaciones sean satisfactorias.
8. Registrar la incidencia si el error continúa.

La recuperación de datos persistentes no está contemplada, ya que el prototipo utiliza almacenamiento temporal.

## 16. Criterios de aceptación administrativa

El entorno se considerará técnicamente preparado para la demostración cuando:

- [ ] Java 17 esté instalado y configurado.
- [ ] Apache Maven funcione correctamente.
- [ ] El repositorio se encuentre disponible localmente.
- [ ] El código compile sin errores.
- [ ] Las nueve pruebas JUnit se ejecuten satisfactoriamente.
- [ ] La variable académica de API esté configurada.
- [ ] El servidor HTTP local pueda iniciarse.
- [ ] Los endpoints DAILY y PLANT RECONT respondan según sus especificaciones.
- [ ] GitHub Actions y Travis CI presenten verificaciones aprobadas.
- [ ] La documentación se encuentre disponible y actualizada.
- [ ] Las limitaciones del prototipo estén claramente identificadas.

## 17. Referencias

- [Repositorio RB Operations](https://github.com/nextoriusx/rb-operations-java)
- [README del proyecto](../README.md)
- [Arquitectura técnica](architecture.mmd)
- [Requisitos técnicos](requirements.md)
- [Manual de instalación](installation.md)
- [Manual de configuración](configuration.md)
- [Manual del usuario](user-guide.md)
- [Apache Maven](https://maven.apache.org/)
- [JUnit 5](https://junit.org/junit5/)
- [Travis CI](https://www.travis-ci.com/)

---

**Conclusión**

El presente manual establece las actividades necesarias para administrar el entorno académico RB Operations, verificar sus componentes, mantener las pruebas automatizadas y documentar las incidencias.

Su aplicación contribuye a la reproducibilidad, trazabilidad y mantenimiento del prototipo desarrollado durante la Fase IV – Resultados de Universidad Tecmilenio.
