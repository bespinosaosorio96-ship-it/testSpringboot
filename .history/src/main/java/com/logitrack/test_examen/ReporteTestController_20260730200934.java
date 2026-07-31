package com.logitrack.test_examen;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.logitrack.enums.TipoMovimiento;

@RestController
@RequestMapping("/api/reportes")
public class ReporteTestController {

    private final ReporteTestService reporteService;

    public ReporteTestController(ReporteTestService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping("/movimientos")
    public ResponseEntity<List<MovimientoReporteDto>> obtenerMovimientos(

            @RequestParam(required = false) Long bodegaId,

            @RequestParam(required = false) Long productoId,

            @RequestParam(required = false) TipoMovimiento tipoMovimiento,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fechaInicio,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fechaFin) {

        LocalDateTime inicio = fechaInicio != null
                ? fechaInicio.atStartOfDay()
                : null;

        LocalDateTime fin = fechaFin != null
                ? fechaFin.atTime(LocalTime.MAX)
                : null;

        List<MovimientoReporteDto> respuesta = reporteService.obtenerMovimientos(
                bodegaId,
                productoId,
                tipoMovimiento,
                inicio,
                fin);

        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/auditorias")
    public ResponseEntity<List<AuditoriaReporteDto>> obtenerAuditorias(

            @RequestParam(required = false) String producto,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fechaInicio,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fechaFin,

            @RequestParam(required = false) String campoModificado) {

        LocalDateTime inicio = fechaInicio != null
                ? fechaInicio.atStartOfDay()
                : null;

        LocalDateTime fin = fechaFin != null
                ? fechaFin.atTime(LocalTime.MAX)
                : null;

        List<AuditoriaReporteDto> respuesta = reporteService.obtenerAuditorias(
                producto,
                inicio,
                fin,
                campoModificado);

        return ResponseEntity.ok(respuesta);
    }

}