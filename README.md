# RB Operations – Beta académica (DAILY / PLANT RECONT)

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
La última instrucción ejecuta **ocho pruebas JUnit 5** y requiere Maven e Internet para resolver dependencias la primera vez.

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
