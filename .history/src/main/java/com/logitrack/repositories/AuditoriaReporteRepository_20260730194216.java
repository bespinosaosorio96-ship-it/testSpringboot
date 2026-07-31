package com.logitrack.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.logitrack.entities.Auditoria;

public interface AuditoriaReporteRepository extends JpaRepository<Auditoria, Long> {

    @Query("""
            SELECT a
            FROM Auditoria a
            WHERE (:producto IS NULL
                    OR a.entidadAfectada = :producto)
              AND (:fechaInicio IS NULL
                    OR a.fechaHora >= :fechaInicio)
              AND (:fechaFin IS NULL
                    OR a.fechaHora <= :fechaFin)
              AND (:campoModificado IS NULL
                    OR a.valoresNuevos LIKE CONCAT('%', :campoModificado, '%')
                    OR a.valoresAnteriores LIKE CONCAT('%', :campoModificado, '%'))
            ORDER BY a.fechaHora DESC
            """)
    List<Auditoria> buscarAuditorias(
            @Param("producto") String producto,
            @Param("fechaInicio") LocalDateTime fechaInicio,
            @Param("fechaFin") LocalDateTime fechaFin,
            @Param("campoModificado") String campoModificado);

}
