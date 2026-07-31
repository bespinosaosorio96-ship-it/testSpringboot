# Módulo de Reportes - LogiTrack

## Descripción

Durante esta sesión se desarrolló el módulo de **Reportes** de LogiTrack, permitiendo consultar la información de movimientos de inventario y auditorías mediante servicios y endpoints REST protegidos con Spring Security.

## Funcionalidades implementadas

### Reportes de Movimientos

Se implementó un reporte que permite consultar los movimientos de inventario aplicando filtros como:

- Tipo de movimiento.
- Producto.
- Bodega.
- Fecha inicial.
- Fecha final.

La información mostrada incluye:

- Fecha del movimiento.
- Tipo de movimiento.
- Usuario responsable.
- Bodega de origen.
- Bodega de destino.
- Producto.
- Cantidad.

### Reportes de Auditorías

Se implementó un reporte para consultar las auditorías registradas por el sistema, permitiendo filtrar por:

- Entidad afectada.
- Fechas.
- Campo modificado.

Cada registro muestra:

- Tipo de operación.
- Fecha y hora.
- Usuario.
- Entidad afectada.
- Identificador de la entidad.
- Valores anteriores.
- Valores nuevos.

## Componentes desarrollados

Se implementaron los siguientes archivos para el módulo de reportes:

- `MovimientoReporteDto`
- `AuditoriaReporteDto`
- `MovimientoReporteRepository`
- `AuditoriaReporteRepository`
- `ReporteService`
- `ReporteController`

## Seguridad

Los endpoints de reportes fueron protegidos mediante Spring Security para que únicamente los usuarios autorizados puedan acceder a la información.

## Usuario para pruebas

Para probar los reportes se puede utilizar el siguiente usuario administrador:

**Usuario**

```text
admin
```

**Contraseña**

```text
Admin123
```

Con este usuario se pueden realizar las pruebas de todos los endpoints del módulo de reportes desde Swagger o Postman.