package com.catalogos.api.repository;

import com.catalogos.api.model.Periodo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PeriodoRepository extends JpaRepository<Periodo, Long> {

    /**
     * Busca periodos cuyo nombre contenga el texto indicado (sin distinguir mayúsculas).
     * Usa JPQL - el equivalente Java de LINQ en .NET.
     * Equivalente SQL: SELECT nombre FROM periodo WHERE LOWER(nombre) LIKE LOWER('%q%')
     */
    @Query("SELECT p.nombre FROM Periodo p WHERE LOWER(p.nombre) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<String> findNombreContaining(@Param("q") String q);

    /**
     * Devuelve todos los nombres sin filtro.
     */
    @Query("SELECT p.nombre FROM Periodo p")
    List<String> findAllNombres();
}
