package com.catalogos.api.repository;

import com.catalogos.api.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por login y password exactos.
     * Spring Data JPA genera la consulta automáticamente a partir del nombre del método.
     * Equivalente SQL: SELECT * FROM usuario WHERE login = ? AND password = ?
     */
    Optional<Usuario> findByLoginAndPassword(String login, String password);
  // se agrega para valida las credenciales,incidencia BUG001
    Optional<Usuario> findByLogin(String login);
}
