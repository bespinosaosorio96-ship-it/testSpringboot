package com.logitrack.test_examen;


import java.time.LocalDateTime;

import com.logitrack.enums.TipoMovimiento;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovimientoReporteDto {

    private Long id;

    private LocalDateTime fecha;

    private TipoMovimiento tipoMovimiento;

    private String usuarioResponsable;

    private String bodegaOrigen;

    private String bodegaDestino;

    private String producto;

    private Integer cantidad;

}