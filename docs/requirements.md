
# Requerimientos técnicos – RB Operations

## 1. Descripción

RB Operations es un prototipo académico desarrollado en Java 17 para validar registros operativos DAILY y conciliaciones PLANT RECONT utilizando datos sintéticos.

## 2. Requerimientos de software

| Componente | Requerimiento |
|---|---|
| Sistema operativo | Windows o Linux compatible con Java 17 |
| Java Development Kit | JDK 17 |
| Apache Maven | Versión compatible con el proyecto |
| Git | Cliente Git para clonar el repositorio |
| Editor de código | Visual Studio Code, IntelliJ IDEA o equivalente |
| Navegador | Navegador moderno para consultar GitHub y las plataformas CI |
| JUnit | JUnit 5, administrado mediante Maven |

## 3. Servidores y almacenamiento

### Servidor de aplicación

El prototipo utiliza un servidor HTTP local implementado en Java.

- Dirección de referencia: localhost
- Puerto utilizado en los ejemplos: 8080
- Formato de intercambio: JSON
- Endpoints documentados:
  - /api/v1/daily
  - /api/v1/plant-recont

### Base de datos

La versión académica actual utiliza almacenamiento temporal en memoria.

No requiere instalar MySQL, PostgreSQL ni SQL Server.

La persistencia de datos será considerada en futuras versiones.

### Servidor web

No se requiere un servidor web independiente para ejecutar el prototipo local.

## 4. Dependencias adicionales

Las dependencias de compilación y pruebas se administran mediante el archivo pom.xml.

Para conocer las versiones exactas y los plugins configurados, consultar dicho archivo.

## 5. Requerimientos de hardware

Para un entorno académico local se recomienda:

- Procesador de 64 bits.
- 4 GB de RAM o más.
- 1 GB de espacio libre para herramientas, código y dependencias.
- Conexión a Internet para descargar dependencias y acceder a GitHub.

Estos valores son recomendaciones de trabajo, no requisitos mínimos validados mediante pruebas de rendimiento.

## 6. Integración continua

El repositorio utiliza:

- GitHub Actions para compilación y pruebas automatizadas.
- Travis CI como plataforma adicional de integración continua.
- Apache Maven para ejecutar las pruebas.
- JUnit 5 para validar los componentes desarrollados.

En las verificaciones registradas se ejecutaron nueve pruebas JUnit 5 sin fallos ni errores.

## 7. Limitaciones

El producto es un prototipo académico y no está certificado para producción.

Actualmente no incluye base de datos persistente, autenticación completa por roles, TLS, operación offline ni aprobaciones operativas.

Todas las pruebas y demostraciones deben utilizar información sintética.
