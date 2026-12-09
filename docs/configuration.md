
# Manual de configuración – RB Operations

## 1. Objetivo

Documentar la configuración del prototipo académico RB Operations, incluyendo las variables de entorno, el servidor HTTP local, la ejecución de pruebas y la integración continua.

## 2. Entorno de ejecución

El prototipo utiliza:

- Java 17.
- Apache Maven.
- Servidor HTTP local Java.
- API REST con intercambio de datos JSON.
- Almacenamiento temporal en memoria.
- Pruebas JUnit 5.
- GitHub Actions y Travis CI.

No requiere servidor de bases de datos independiente.

## 3. Variable de entorno

### RB_DEMO_API_KEY

Es la clave temporal de laboratorio utilizada para proteger los endpoints del prototipo.

En Windows PowerShell:

```powershell
$env:RB_DEMO_API_KEY="clave-academica-local-de-16-caracteres"
```

En Linux:

```bash
export RB_DEMO_API_KEY="clave-academica-local-de-16-caracteres"
```

La clave debe mantenerse fuera del repositorio y no debe corresponder a credenciales de producción.

Las solicitudes HTTP deberán incluir la cabecera:

`X-API-Key: <clave-configurada>`

## 4. Configuración del servidor HTTP

El servidor se ejecuta localmente mediante la clase:

`mx.academic.rb.ApiServer`

Dirección de referencia:

`http://127.0.0.1:8080`

Endpoints:

- `POST /api/v1/daily`
- `POST /api/v1/plant-recont`

El puerto y las rutas deberán verificarse contra el código fuente antes de modificar la configuración.

## 5. Configuración de Maven

El archivo `pom.xml` administra:

- Configuración de compilación Java.
- Dependencias del proyecto.
- JUnit 5.
- Plugins de compilación y pruebas.

Para verificar el entorno:

```bash
mvn -version
```

Para ejecutar pruebas:

```bash
mvn clean test
```

Para generar el paquete:

```bash
mvn clean package
```

## 6. Configuración de GitHub Actions

La configuración de GitHub Actions se encuentra en:

`.github/workflows/`

Los workflows permiten ejecutar verificaciones automatizadas cuando se realizan cambios en el repositorio o se crean Pull Requests, conforme a los eventos definidos en sus archivos YAML.

## 7. Configuración de Travis CI

El archivo:

`.travis.yml`

contiene la configuración de integración continua para Travis CI.

El entorno validado utiliza OpenJDK 17 y Maven.

La ejecución satisfactoria registrada en la Fase III completó nueve pruebas JUnit 5 sin fallos.

## 8. Configuración del almacenamiento

La versión académica utiliza almacenamiento temporal en memoria.

Esto significa que los registros almacenados pueden perderse cuando finaliza el proceso del servidor.

No existe una configuración de conexión a una base de datos persistente en el alcance documentado.

## 9. Seguridad y limitaciones

El prototipo no incorpora actualmente:

- Autenticación completa por usuarios y roles.
- HTTPS/TLS.
- Base de datos persistente.
- Administración centralizada de secretos.
- Funciones de aprobación operativa.
- Sincronización offline.

La clave de API es un mecanismo limitado de laboratorio y no sustituye una solución integral de seguridad.

## 10. Verificación de configuración

Antes de ejecutar el prototipo:

1. Confirmar Java 17.
2. Confirmar Maven.
3. Verificar que existe `pom.xml`.
4. Configurar `RB_DEMO_API_KEY`.
5. Ejecutar `mvn clean test`.
6. Verificar que la compilación sea satisfactoria.
7. Iniciar el servidor HTTP.
8. Comprobar los endpoints con datos sintéticos.

## 11. Referencias

- [README](../README.md)
- [Requerimientos técnicos](requirements.md)
- [Manual de instalación](installation.md)
- [Arquitectura](architecture.mmd)
