
# Manual del usuario – RB Operations

## 1. Introducción

RB Operations es un prototipo académico desarrollado en Java 17 para validar información operativa relacionada con proyectos de perforación Raise Boring.

El sistema utiliza exclusivamente datos sintéticos y no está destinado a operaciones productivas.

## 2. Funcionalidades disponibles

### 2.1 DAILY – Registro de turnos

El módulo DAILY permite:

- Validar turnos operativos de 720 minutos.
- Identificar registros de duración incorrecta.
- Calcular indicadores de rendimiento en metros por hora.
- Evitar registros duplicados mediante una clave de idempotencia.

### 2.2 PLANT RECONT – Conciliación

Permite calcular diferencias entre las cantidades físicas y contables de inventario.

Diferencia = Inventario físico - Inventario contable.

## 3. Acceso al sistema

El prototipo funciona mediante una API HTTP local.

Dirección de referencia:

http://127.0.0.1:8080

El servidor debe estar iniciado previamente.

El sistema no dispone actualmente de interfaz gráfica para usuarios finales.

## 4. Operación DAILY

Endpoint:

POST /api/v1/daily

La solicitud debe contener los datos operativos en formato JSON.

El sistema valida la duración del turno, calcula el rendimiento cuando corresponde y aplica el control de duplicados.

## 5. Operación PLANT RECONT

Endpoint:

POST /api/v1/plant-recont

El usuario proporciona las cantidades físicas y contables en formato JSON.

El sistema calcula la diferencia y devuelve el resultado correspondiente.

## 6. Pruebas automatizadas

Para ejecutar las pruebas:

```bash
mvn clean test
```

La ejecución validada del proyecto registró:

- 9 pruebas ejecutadas.
- 9 pruebas aprobadas.
- 0 fallos.
- 0 errores.

## 7. Limitaciones

- No existe una interfaz web de usuario.
- No hay almacenamiento persistente.
- No se implementan aprobaciones operativas.
- No existe funcionamiento sin conexión.
- La autenticación implementada es limitada y exclusivamente académica.
- Los registros temporales se pierden al reiniciar el servidor.

## 8. Recomendaciones

Utilizar exclusivamente información sintética.

No introducir datos reales, credenciales corporativas ni información confidencial.

Consultar los manuales de instalación y configuración antes de iniciar el servidor.

## 9. Documentación relacionada

- [Manual de instalación](installation.md)
- [Manual de configuración](configuration.md)
- [Requisitos técnicos](requirements.md)
- [Arquitectura](architecture.mmd)
