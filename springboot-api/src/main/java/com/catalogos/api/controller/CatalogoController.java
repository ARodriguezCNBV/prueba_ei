package com.catalogos.api.controller;

import com.catalogos.api.model.LoginRequest;
import com.catalogos.api.model.LoginResponse;
import com.catalogos.api.model.Usuario;
import com.catalogos.api.service.CatalogoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class CatalogoController {

    private final CatalogoService catalogoService;

    public CatalogoController(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    // ─── GET /estadoCambios ───────────────────────────────────────────────────
    /**
     * Devuelve todos los estados de cambio.
     * Parámetro opcional ?q= para filtrar por texto parcial.
     *
     * Ejemplo:
     *   GET /estadoCambios          → todos los estados
     *   GET /estadoCambios?q=apro   → ["Aprobado"]
     */
    @GetMapping("/estadoCambios")
    public ResponseEntity<List<String>> getEstadosCambio(
            @RequestParam(required = false) String q) {

        List<String> resultados = catalogoService.getEstadosCambio(q);
        return ResponseEntity.ok(resultados);
    }

    // ─── GET /periodos ────────────────────────────────────────────────────────
    /**
     * Devuelve todos los periodos.
     * Parámetro opcional ?q= para filtrar por texto parcial.
     *
     * Ejemplo:
     *   GET /periodos               → todos los periodos
     *   GET /periodos?q=enero       → ["Enero 2024"]
     */
    @GetMapping("/periodos")
    public ResponseEntity<List<String>> getPeriodos(
            @RequestParam(required = false) String q) {

        List<String> resultados = catalogoService.getPeriodos(q);
        return ResponseEntity.ok(resultados);
    }

    // ─── POST /login ──────────────────────────────────────────────────────────
    /**
     * Valida credenciales contra la base de datos SQLite.
     *
     * Body (JSON):
     * {
     *   "login": "user",
     *   "password": "password"
     * }
     *
     * Respuestas:
     *   200 OK           → credenciales correctas
     *   400 Bad Request  → campos vacíos (validado con @NotBlank)
     *   401 Unauthorized → credenciales incorrectas
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {

        Optional<Usuario> usuario = catalogoService.validarCredenciales(
                request.getLogin(), request.getPassword());

        if (usuario.isEmpty()) {
            return ResponseEntity
                    .status(401)
                    .body(new LoginResponse(false, "Credenciales incorrectas."));
        }

        return ResponseEntity.ok(
                new LoginResponse(true, "Bienvenido, " + usuario.get().getLogin() + "."));
    }
    
     //Agregacion de el metodo  para la incidencia BUG001
 // ─── GET /password ─────────────────────────────────────────────
    @GetMapping("/password")
    public ResponseEntity<String> obtenerPassword(
            @RequestParam String login) {

        Optional<String> password = catalogoService.obtenerPasswordPorLogin(login);

        if (password.isEmpty()) {
            return ResponseEntity.status(404)
                    .body("Usuario no encontrado.");
        }

        return ResponseEntity.ok("Contraseña: " + password.get());
    }
    
}
