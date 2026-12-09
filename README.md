
# RB Operations – Sistema Académico de Gestión Operativa Raise Boring

**Proyecto:** RB Operations  
**Institución:** Universidad Tecmilenio  
**Asignatura:** Taller de productividad basada en herramientas tecnológicas  
**Etapa:** Fase IV – Resultados  
**Tecnologías:** Java 17, Apache Maven, JUnit 5, GitHub Actions y Travis CI  
**Modalidad:** Prototipo académico con datos sintéticos  

## 1. Resumen ejecutivo

RB Operations es un prototipo académico desarrollado en Java para apoyar la validación de información operativa relacionada con proyectos de perforación Raise Boring.

### Problema identificado

Los registros operativos pueden presentar inconsistencias en la duración de turnos, duplicidad de información y diferencias entre inventarios físicos y contables.

Estas situaciones dificultan la integridad de los datos, el análisis del rendimiento operativo y la trazabilidad de los registros.

### Solución desarrollada

El prototipo contempla dos dominios principales:

- **DAILY:** validación de turnos operativos de 720 minutos, cálculo de rendimiento e idempotencia mediante claves de operación.
- **PLANT RECONT:** cálculo de diferencias entre inventario físico y contable.

La solución utiliza Java 17, una API HTTP local y almacenamiento temporal en memoria. Las pruebas automatizadas se ejecutan mediante Maven y JUnit 5.

### Arquitectura

La arquitectura documenta los componentes de aplicación, los endpoints REST, el almacenamiento temporal, el control de versiones y la integración continua.

[Consultar diagrama de arquitectura](docs/architecture.mmd)

El proyecto utiliza GitHub para administrar código, ramas y Pull Requests; Zube para la gestión visual de actividades; y GitHub Actions y Travis CI para ejecutar verificaciones automatizadas.

### Alcance y limitaciones

El prototipo utiliza exclusivamente datos sintéticos. No incorpora actualmente autenticación completa por usuario y rol, base de datos persistente, operación offline, aprobaciones ni despliegue productivo.

## 2. Tabla de contenidos

1. [Resumen ejecutivo](#1-resumen-ejecutivo)
2. [Tabla de contenidos](#2-tabla-de-contenidos)
3. [Alcance Beta implementado](#alcance-beta-implementado)
4. [Limitaciones expresas](#limitaciones-expresas)
5. [Compilar y probar](#compilar-y-probar-java-17)
6. [Iniciar API local](#iniciar-api-local)
7. [Ejemplo de uso](#ejemplo-datos-ficticios)
8. [Integración y control de versiones](#integración-y-workflow-planeados)
9. [Arquitectura técnica](docs/architecture.mmd)
10. [Requerimientos técnicos](docs/requirements.md)
11. [Instalación](docs/installation.md)
12. [Configuración](docs/configuration.md)
13. [Manual del usuario](docs/user-guide.md)
14. [Manual del administrador](docs/admin-guide.md)
15. [Guía de contribución](docs/contributing.md)
16. [Roadmap](docs/roadmap.md)

## Alcance técnico del prototipo Beta

Prototipo aislado con **datos sintéticos** para Fase III de Tecmilenio. Java 17, API HTTP local JSON, servicios por dominio y ocho pruebas JUnit 5. No usa datos, claves, dominios ni infraestructura de Master Drilling.

## Alcance Beta implementado
- DAILY: validación de turno de 720 minutos, cálculo de m/h, idempotencia por clave de operación en memoria.
- PLANT RECONT: diferencia físico menos contable (no suma «por llegar»).
- API POST restringida a localhost, cabecera `X-API-Key` definida por variable de entorno.

## Limitaciones expresas
No hay autenticación por usuario/rol/proyecto, base de datos persistente, captura offline, aprobación, sincronización duradera, HTTPS en esta demo ni aplicación web. No usar en producción. `JsonLite` es un parser acotado de laboratorio para objetos JSON planos; reemplazar por Jackson y validaciones formales en fase GA. La API-key de laboratorio **no** equivale al esquema de seguridad final.

## Compilar y probar (Java 17+)
```bash
javac -d out src/main/java/mx/academic/rb/*.java
java -cp out mx.academic.rb.SmokeTest
mvn -B clean test
```
La última instrucción ejecuta **nueve pruebas JUnit 5** y requiere Maven e Internet para resolver dependencias la primera vez.

## Iniciar API local
```bash
export RB_DEMO_API_KEY='reemplazar-con-clave-aleatoria-de-laboratorio'
java -cp out mx.academic.rb.ApiServer
```
En Windows PowerShell: `$env:RB_DEMO_API_KEY='valor-aleatorio-de-16-o-mas-caracteres'`.

## Ejemplo (datos ficticios)
```bash
curl -X POST http://127.0.0.1:8080/api/v1/daily \
  -H "Content-Type: application/json" -H "X-API-Key: $RB_DEMO_API_KEY" \
  -d '{"projectId":"DEMO","shiftId":"DS","idempotencyKey":"demo-001","productiveMinutes":300,"clientDelayMinutes":420,"contractorDelayMinutes":0,"neutralMinutes":0,"meters":20}'
```
Salida esperada: `{"status":"accepted","totalMinutes":720,"performanceMetersPerHour":4.0,"stored":1}`.

## Integración y workflow planeados
- Rama estable `master` y rama de integración `develop`.
- `feature/<issue>-descripcion` → PR a `develop` → Beta → `release/rc-1` → PR a `master` → RC/GA.
- Milestones: `Beta` (código y pruebas iniciales), `RC` (candidato a liberar); `GA` es hito de aprobación posterior al RC, no evidencia de despliegue.
- Zube: sincronizar GitHub Issues, configurar tablero Kanban y capturar URL real.
- Travis CI: autorizar aplicación GitHub de Travis, habilitar repositorio y verificar `mvn -B clean test` en dashboard.

## Trazabilidad
Ver `docs/backlog.csv`, `docs/architecture.mmd` y `docs/ejecucion.md`. Este paquete puede subirse a un **repositorio nuevo y exclusivo**, sin modificar `Sistema-Citas-Consultorio-Java`.
