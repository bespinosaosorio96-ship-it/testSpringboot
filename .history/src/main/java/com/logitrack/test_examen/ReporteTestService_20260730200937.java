package com.logitrack.test_examen;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.logitrack.entities.Auditoria;
import com.logitrack.entities.DetalleMovimiento;
import com.logitrack.entities.Movimiento;
import com.logitrack.enums.TipoMovimiento;
import com.logitrack.repositories.AuditoriaReporteRepository;
import com.logitrack.repositories.MovimientoReporteRepository;

@Service
public class ReporteTestService {

    private final MovimientoReporteRepository movimientoReporteRepository;
    private final AuditoriaReporteRepository auditoriaReporteRepository;

    public ReporteTestService(MovimientoReporteRepository movimientoReporteRepository,
                          AuditoriaReporteRepository auditoriaReporteRepository) {
        this.movimientoReporteRepository = movimientoReporteRepository;
        this.auditoriaReporteRepository = auditoriaReporteRepository;
    }

    public List<MovimientoReporteDto> obtenerMovimientos(
            Long bodegaId,
            Long productoId,
            TipoMovimiento tipoMovimiento,
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin) {

        if (fechaInicio != null && fechaFin != null && fechaInicio.isAfter(fechaFin)) {
            throw new IllegalArgumentException(
                    "La fecha de inicio no puede ser posterior a la fecha final.");
        }

        List<Movimiento> movimientos = movimientoReporteRepository.buscarMovimientos(
                bodegaId,
                productoId,
                tipoMovimiento,
                fechaInicio,
                fechaFin);

        List<MovimientoReporteDto> respuesta = new ArrayList<>();

        for (Movimiento movimiento : movimientos) {

            for (DetalleMovimiento detalle : movimiento.getDetalles()) {

                respuesta.add(new MovimientoReporteDto(
                        movimiento.getId(),
                        movimiento.getFecha(),
                        movimiento.getTipo(),
                        movimiento.getUsuarioResponsable().getNombre(),
                        movimiento.getBodegaOrigen() != null
                                ? movimiento.getBodegaOrigen().getNombre()
                                : null,
                        movimiento.getBodegaDestino() != null
                                ? movimiento.getBodegaDestino().getNombre()
                                : null,
                        detalle.getProducto().getNombre(),
                        detalle.getCantidad()));
            }
        }

        return respuesta;
    }

    public List<AuditoriaReporteDto> obtenerAuditorias(
            String producto,
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin,
            String campoModificado) {

        if (fechaInicio != null && fechaFin != null && fechaInicio.isAfter(fechaFin)) {
            throw new IllegalArgumentException(
                    "La fecha de inicio no puede ser posterior a la fecha final.");
        }

        List<Auditoria> auditorias = auditoriaReporteRepository.buscarAuditorias(
                producto,
                fechaInicio,
                fechaFin,
                campoModificado);

        List<AuditoriaReporteDto> respuesta = new ArrayList<>();

        for (Auditoria auditoria : auditorias) {

            respuesta.add(new AuditoriaReporteDto(
                    auditoria.getId(),
                    auditoria.getTipoOperacion(),
                    auditoria.getFechaHora(),
                    auditoria.getUsuario(),
                    auditoria.getEntidadAfectada(),
                    auditoria.getEntidadId(),
                    campoModificado,
                    auditoria.getValoresAnteriores(),
                    auditoria.getValoresNuevos()));
        }

        return respuesta;
    }

}