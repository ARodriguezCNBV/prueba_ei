package com.catalogos.api.service;

import com.catalogos.api.model.*;
import com.catalogos.api.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CatalogoService {

    private final UsuarioRepository usuarioRepository;
    private final EstadoCambioRepository estadoCambioRepository;
    private final PeriodoRepository periodoRepository;

    public CatalogoService(UsuarioRepository usuarioRepository,
                           EstadoCambioRepository estadoCambioRepository,
                           PeriodoRepository periodoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.estadoCambioRepository = estadoCambioRepository;
        this.periodoRepository = periodoRepository;
    }

    /**
     * Valida las credenciales contra la base de datos SQLite.
     * Retorna el usuario si las credenciales son correctas.
     */
    public Optional<Usuario> validarCredenciales(String login, String password) {
        return usuarioRepository.findByLoginAndPassword(login, password);
    }

    /**
     * Obtiene estados de cambio. Si hay filtro, aplica búsqueda parcial con JPQL.
     */
    public List<String> getEstadosCambio(String filtro) {
        if (filtro == null || filtro.isBlank()) {
            return estadoCambioRepository.findAllNombres();
        }
        return estadoCambioRepository.findNombreContaining(filtro.trim());
    }

    /**
     * Obtiene periodos. Si hay filtro, aplica búsqueda parcial con JPQL.
     */
    public List<String> getPeriodos(String filtro) {
        if (filtro == null || filtro.isBlank()) {
            return periodoRepository.findAllNombres();
        }
        return periodoRepository.findNombreContaining(filtro.trim());
    }
    // Por ahora devuelve todos los estados de cambio, luego se puede filtrar si hay un campo específico.
    public List<EstadoCambio> getEstadoCapitalContable() {
        return estadoCambioRepository.findAll(); 
    }
}
