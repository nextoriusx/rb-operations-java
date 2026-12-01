# Issues propuestos: textos para GitHub y Zube

**No están creados en remoto.** Crear en repositorio nuevo con sus etiquetas, estimaciones, dependencias, criterios de aceptación y milestone Beta o RC.

## [I01] Seguridad: Crear contratos de autenticación, cuentas, roles y proyectos (diseño, no implementado)

**Milestone:** Beta · **Prioridad:** P0 · **Estimación:** 6 h · **Labels:** security,design · **Requerimientos:** RF-01 · **Bloqueantes:** —

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de —; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Crear contratos de autenticación, cuentas, roles y proyectos (diseño, no implementado).

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I02] Catálogos: Definir catálogo de proyectos, turnos, máquinas y fases sintéticos

**Milestone:** Beta · **Prioridad:** P0 · **Estimación:** 4 h · **Labels:** catalog,design · **Requerimientos:** RF-02 · **Bloqueantes:** I01

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I01; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Definir catálogo de proyectos, turnos, máquinas y fases sintéticos.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I03] DAILY: Validar cierre a 720 minutos, tiempos no negativos y cálculo de rendimiento

**Milestone:** Beta · **Prioridad:** P0 · **Estimación:** 6 h · **Labels:** daily,backend,test · **Requerimientos:** RF-03,RF-05 · **Bloqueantes:** I02

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I02; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Validar cierre a 720 minutos, tiempos no negativos y cálculo de rendimiento.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I04] Sincronización: Probar clave idempotente y 10 reintentos en memoria

**Milestone:** Beta · **Prioridad:** P0 · **Estimación:** 4 h · **Labels:** sync,backend,test · **Requerimientos:** RF-08 · **Bloqueantes:** I03

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I03; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Probar clave idempotente y 10 reintentos en memoria.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I05] PLANT RECONT: Cálculo de diferencias físico−contable; excluir por llegar

**Milestone:** Beta · **Prioridad:** P1 · **Estimación:** 4 h · **Labels:** plant,backend,test · **Requerimientos:** RF-06 · **Bloqueantes:** I02

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I02; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Cálculo de diferencias físico−contable; excluir por llegar.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I06] Arquitectura: Implementar servidor HTTP local y endpoints REST JSON de laboratorio

**Milestone:** Beta · **Prioridad:** P0 · **Estimación:** 7 h · **Labels:** api,backend · **Requerimientos:** IE-02,RD-02 · **Bloqueantes:** I03,I05

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I03,I05; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Implementar servidor HTTP local y endpoints REST JSON de laboratorio.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I07] Calidad: Escribir JUnit5 y configurar .travis.yml

**Milestone:** Beta · **Prioridad:** P0 · **Estimación:** 5 h · **Labels:** ci,test · **Requerimientos:** RNF-10 · **Bloqueantes:** I03,I04,I05

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I03,I04,I05; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Escribir JUnit5 y configurar .travis.yml.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I08] Gestión: Crear issues, ramas develop/master, PR y milestone Beta

**Milestone:** Beta · **Prioridad:** P0 · **Estimación:** 4 h · **Labels:** github,process · **Requerimientos:** RD-04 · **Bloqueantes:** —

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de —; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Crear issues, ramas develop/master, PR y milestone Beta.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I09] Gestión: Integrar Zube con GitHub y guardar URL/capturas

**Milestone:** Beta · **Prioridad:** P0 · **Estimación:** 3 h · **Labels:** zube,process · **Requerimientos:** RD-04 · **Bloqueantes:** I08

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I08; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Integrar Zube con GitHub y guardar URL/capturas.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I10] Integración continua: Activar Travis CI, comprobar build verde con JUnit y guardar URL/capturas

**Milestone:** Beta · **Prioridad:** P0 · **Estimación:** 4 h · **Labels:** travis,ci · **Requerimientos:** RNF-10 · **Bloqueantes:** I07,I08

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I07,I08; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Activar Travis CI, comprobar build verde con JUnit y guardar URL/capturas.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I11] Captura offline: Borradores locales cifrados, cola persistente y vencimiento de autorización

**Milestone:** RC · **Prioridad:** P0 · **Estimación:** 12 h · **Labels:** offline,security,future · **Requerimientos:** RF-07,RNF-03 · **Bloqueantes:** I01,I03

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I01,I03; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Borradores locales cifrados, cola persistente y vencimiento de autorización.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I12] Persistencia: Persistir DAILY e inventario en SQL y soportar reinicio seguro

**Milestone:** RC · **Prioridad:** P0 · **Estimación:** 10 h · **Labels:** sql,backend,future · **Requerimientos:** RD-03,RNF-09 · **Bloqueantes:** I06

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I06; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Persistir DAILY e inventario en SQL y soportar reinicio seguro.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I13] Operaciones: Revisión, devolución, aprobación y trazabilidad por rol

**Milestone:** RC · **Prioridad:** P1 · **Estimación:** 8 h · **Labels:** workflow,security,future · **Requerimientos:** RF-10,RNF-08 · **Bloqueantes:** I01,I12

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I01,I12; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Revisión, devolución, aprobación y trazabilidad por rol.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I14] Consulta: Consultas por proyecto y exportación XLSX

**Milestone:** RC · **Prioridad:** P1 · **Estimación:** 7 h · **Labels:** report,future · **Requerimientos:** RF-11,IE-04 · **Bloqueantes:** I12,I13

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I12,I13; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Consultas por proyecto y exportación XLSX.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I15] Seguridad: HTTPS, control granular por proyecto, auditoría y pruebas de acceso

**Milestone:** RC · **Prioridad:** P0 · **Estimación:** 9 h · **Labels:** security,future · **Requerimientos:** RF-01,RNF-01,RNF-02 · **Bloqueantes:** I01,I12

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I01,I12; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** HTTPS, control granular por proyecto, auditoría y pruebas de acceso.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I16] Release: Regresión JUnit, PR release a master, documentación y etiqueta rc-1

**Milestone:** RC · **Prioridad:** P0 · **Estimación:** 6 h · **Labels:** release,qa,future · **Requerimientos:** RNF-10 · **Bloqueantes:** I10,I11,I12,I15

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I10,I11,I12,I15; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Regresión JUnit, PR release a master, documentación y etiqueta rc-1.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I17] Adjuntos: Fotografías y parámetros técnicos por turno

**Milestone:** Backlog futuro · **Prioridad:** P2 · **Estimación:** 6 h · **Labels:** out-of-scope,future · **Requerimientos:** RF-04 · **Bloqueantes:** I03,I12

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I03,I12; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Fotografías y parámetros técnicos por turno.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I18] Conflictos: Reconciliación por versión con revisión humana

**Milestone:** Backlog futuro · **Prioridad:** P1 · **Estimación:** 8 h · **Labels:** out-of-scope,future · **Requerimientos:** RF-09 · **Bloqueantes:** I11,I12

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I11,I12; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Reconciliación por versión con revisión humana.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I19] Despliegue: Instalación y actualización sin pérdida de datos pendientes

**Milestone:** Backlog futuro · **Prioridad:** P2 · **Estimación:** 8 h · **Labels:** out-of-scope,future · **Requerimientos:** RF-12 · **Bloqueantes:** I11,I16

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de I11,I16; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** Instalación y actualización sin pérdida de datos pendientes.

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

## [I20] Integraciones: ERP/AX/D365, sensores, facturación y nómina (excluidos v1)

**Milestone:** Fuera de alcance · **Prioridad:** P2 · **Estimación:** 0 h · **Labels:** out-of-scope · **Requerimientos:** IE-06,RD-07 · **Bloqueantes:** —

**Problema:** las evidencias operativas necesitan trazabilidad desde el requisito hasta el código.

**Análisis:** depende de —; la validación se efectuará con datos sintéticos; no se presume aprobación funcional por la empresa.

**Solución:** ERP/AX/D365, sensores, facturación y nómina (excluidos v1).

**Criterios de aceptación:** código/revisión asociado al issue; pruebas apropiadas; documentación reproducible; sin secretos ni datos reales.

