package com.logitrack.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.logitrack.entities.Movimiento;
import com.logitrack.enums.TipoMovimiento;

public interface MovimientoReporteRepository extends JpaRepository<Movimiento, Long> {

    @Query("""
            SELECT DISTINCT m
            FROM Movimiento m
            LEFT JOIN m.detalles d
            WHERE (:bodegaId IS NULL
                    OR m.bodegaOrigen.id = :bodegaId
                    OR m.bodegaDestino.id = :bodegaId)
              AND (:productoId IS NULL
                    OR d.producto.id = :productoId)
              AND (:tipoMovimiento IS NULL
                    OR m.tipo = :tipoMovimiento)
              AND (:fechaInicio IS NULL
                    OR m.fecha >= :fechaInicio)
              AND (:fechaFin IS NULL
                    OR m.fecha <= :fechaFin)
            ORDER BY m.fecha DESC
            """)
    List<Movimiento> buscarMovimientos(
            @Param("bodegaId") Long bodegaId,
            @Param("productoId") Long productoId,
            @Param("tipoMovimiento") TipoMovimiento tipoMovimiento,
            @Param("fechaInicio") LocalDateTime fechaInicio,
            @Param("fechaFin") LocalDateTime fechaFin);

}