
# Manual de instalación – RB Operations

## 1. Objetivo

Documentar el procedimiento para instalar, compilar, probar y ejecutar localmente RB Operations, prototipo académico desarrollado en Java para la validación de operaciones DAILY y PLANT RECONT.

## 2. Requisitos previos

Se requiere:

- Java Development Kit (JDK) 17.
- Apache Maven compatible con el proyecto.
- Git para clonar el repositorio.
- Conexión a Internet para descargar las dependencias.
- Terminal de comandos o PowerShell.

Consultar [Requerimientos técnicos](requirements.md).

## 3. Preparación del entorno

### 3.1 Verificar Java

Abrir una terminal y ejecutar:

```bash
java -version
javac -version
```

Ambos comandos deben mostrar Java 17.

### 3.2 Verificar Maven

Ejecutar:

```bash
mvn -version
```

Verificar que Maven esté disponible y utilice Java 17.

### 3.3 Verificar Git

```bash
git --version
```

## 4. Descargar el proyecto

Clonar el repositorio:

```bash
git clone https://github.com/nextoriusx/rb-operations-java.git
```

Ingresar al directorio:

```bash
cd rb-operations-java
```

Seleccionar la rama de integración:

```bash
git checkout develop
```

Actualizar el código:

```bash
git pull origin develop
```

## 5. Instalar dependencias y compilar

Desde la carpeta raíz del proyecto, ejecutar:

```bash
mvn clean compile
```

Maven descargará las dependencias declaradas en `pom.xml` y compilará el código fuente.

Para generar el paquete del proyecto:

```bash
mvn clean package
```

Si la configuración de empaquetado lo permite, el artefacto generado estará en la carpeta `target/`.

## 6. Ejecutar pruebas manualmente

Ejecutar la suite de pruebas automatizadas desde la terminal:

```bash
mvn clean test
```

Las pruebas se implementan con JUnit 5.

En la validación documentada de la Fase III se obtuvieron:

- Tests run: 9
- Failures: 0
- Errors: 0
- Skipped: 0
- Resultado: BUILD SUCCESS

Estos resultados corresponden a las ejecuciones verificadas, no garantizan el resultado de futuras modificaciones.

## 7. Ejecutar la aplicación local

El prototipo utiliza un servidor HTTP implementado en Java.

### 7.1 Configurar la clave de laboratorio

En Windows PowerShell:

```powershell
$env:RB_DEMO_API_KEY="clave-academica-local-de-16-caracteres"
```

En Linux o macOS:

```bash
export RB_DEMO_API_KEY="clave-academica-local-de-16-caracteres"
```

Usar una clave de prueba diferente de cualquier credencial real.

### 7.2 Compilar el código

```bash
mvn clean compile
```

### 7.3 Iniciar el servidor

Con Maven y las dependencias disponibles en el classpath, ejecutar la clase principal:

```bash
java -cp target/classes mx.academic.rb.ApiServer
```

Nota: este comando presupone que las dependencias necesarias para iniciar el servidor están incluidas en el classpath o no son necesarias en tiempo de ejecución. Si Maven incorpora dependencias externas, debe ajustarse el classpath según `pom.xml`.

### 7.4 Acceder al servicio

Dirección local de referencia:

`http://127.0.0.1:8080`

Endpoints documentados:

- `/api/v1/daily`
- `/api/v1/plant-recont`

El uso de cada endpoint depende de los métodos HTTP y los datos JSON definidos en el código.

## 8. Verificar el funcionamiento

Con el servidor ejecutándose, utilizar una herramienta HTTP como curl o Postman.

Ejemplo académico para DAILY:

```bash
curl -X POST http://127.0.0.1:8080/api/v1/daily \
  -H "Content-Type: application/json" \
  -H "X-API-Key: CLAVE_CONFIGURADA" \
  -d '{"projectId":"DEMO","shiftId":"DS","idempotencyKey":"demo-001","productiveMinutes":300,"clientDelayMinutes":420,"contractorDelayMinutes":0,"neutralMinutes":0,"meters":20}'
```

Reemplazar `CLAVE_CONFIGURADA` por la clave de prueba.

Este ejemplo utiliza sintaxis de terminal Bash. Para PowerShell se recomienda utilizar `curl.exe` y ajustar las comillas del JSON según corresponda.

El resultado esperado para una solicitud válida es una respuesta JSON que confirme la aceptación del registro.

## 9. Implementación local

La implementación académica se realiza en el equipo local con Java 17.

Procedimiento:

1. Instalar JDK 17.
2. Descargar el repositorio.
3. Configurar las variables de entorno.
4. Ejecutar las pruebas con Maven.
5. Compilar el proyecto.
6. Iniciar el servidor HTTP.
7. Enviar solicitudes de prueba con datos sintéticos.
8. Registrar capturas y resultados.

No se requiere una base de datos independiente, debido a que la versión actual utiliza almacenamiento temporal en memoria.

## 10. Implementación en producción

La versión actual es un prototipo académico y no debe utilizarse para operaciones productivas reales.

Antes de considerar un despliegue productivo se requieren, entre otros:

- Autenticación y autorización por usuario y rol.
- HTTPS/TLS.
- Almacenamiento persistente.
- Validaciones de seguridad adicionales.
- Monitoreo y registro de errores.
- Respaldo y recuperación de información.
- Pruebas de integración y aceptación.

## 11. Solución de problemas

### Java no reconocido

Verificar que JDK 17 esté instalado y configurado en las variables de entorno.

### Maven no reconocido

Verificar su instalación y la configuración de PATH.

### Dependencias no disponibles

Comprobar la conexión a Internet y volver a ejecutar:

```bash
mvn clean test
```

### Puerto ocupado

Comprobar si otro proceso está utilizando el puerto 8080. Detener el proceso conflictivo o modificar la configuración del servidor si el código permite cambiar el puerto.

### Error de autenticación

Comprobar la variable `RB_DEMO_API_KEY` y la cabecera `X-API-Key`.

## 12. Evidencias de validación

Pruebas de integración continua verificadas:

- GitHub Actions: ejecución satisfactoria.
- Travis CI: ejecución satisfactoria.
- JUnit 5: nueve pruebas aprobadas.

Estas pruebas verifican la compilación y las pruebas automatizadas, pero no sustituyen la demostración manual del servidor.

## 13. Referencias

- [README del proyecto](../README.md)
- [Requerimientos técnicos](requirements.md)
- [Arquitectura](architecture.mmd)
- [Repositorio GitHub](https://github.com/nextoriusx/rb-operations-java)
