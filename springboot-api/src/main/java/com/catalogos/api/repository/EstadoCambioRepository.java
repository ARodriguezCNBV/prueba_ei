package com.catalogos.api.repository;

import com.catalogos.api.model.EstadoCambio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EstadoCambioRepository extends JpaRepository<EstadoCambio, Long> {

    /**
     * Busca estados de cambio cuyo nombre contenga el texto indicado (sin distinguir mayúsculas).
     * Usa JPQL - el equivalente Java de LINQ en .NET.
     * Equivalente SQL: SELECT nombre FROM estado_cambio WHERE LOWER(nombre) LIKE LOWER('%q%')
     */
    @Query("SELECT e.nombre FROM EstadoCambio e WHERE LOWER(e.nombre) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<String> findNombreContaining(@Param("q") String q);

    /**
     * Devuelve todos los nombres sin filtro.
     */
    @Query("SELECT e.nombre FROM EstadoCambio e")
    List<String> findAllNombres();
}
