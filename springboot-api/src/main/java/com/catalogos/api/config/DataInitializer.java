package com.catalogos.api.config;

import com.catalogos.api.model.EstadoCambio;
import com.catalogos.api.model.Periodo;
import com.catalogos.api.model.Usuario;
import com.catalogos.api.repository.EstadoCambioRepository;
import com.catalogos.api.repository.PeriodoRepository;
import com.catalogos.api.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Puebla la base de datos con datos de prueba al iniciar la aplicación,
 * solo si las tablas están vacías.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final EstadoCambioRepository estadoCambioRepository;
    private final PeriodoRepository periodoRepository;

    public DataInitializer(UsuarioRepository usuarioRepository,
                           EstadoCambioRepository estadoCambioRepository,
                           PeriodoRepository periodoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.estadoCambioRepository = estadoCambioRepository;
        this.periodoRepository = periodoRepository;
    }

    @Override
    public void run(String... args) {
        seedUsuarios();
        seedEstadosCambio();
        seedPeriodos();
    }

    private void seedUsuarios() {
        if (usuarioRepository.count() == 0) {
            usuarioRepository.saveAll(List.of(
                crearUsuario("user",  "password"),
                crearUsuario("admin", "admin123")
            ));
            System.out.println("✅ Usuarios de prueba creados.");
        }
    }

    private void seedEstadosCambio() {
        if (estadoCambioRepository.count() == 0) {
            List<String> nombres = List.of(
                "Abierto", "En Progreso", "En Revisión", "Aprobado",
                "Rechazado", "Cerrado", "Cancelado", "Pendiente de Aprobación"
            );
            List<EstadoCambio> estados = nombres.stream().map(n -> {
                EstadoCambio e = new EstadoCambio();
                e.setNombre(n);
                return e;
            }).toList();
            estadoCambioRepository.saveAll(estados);
            System.out.println("✅ Estados de cambio creados.");
        }
    }

    private void seedPeriodos() {
        if (periodoRepository.count() == 0) {
            List<String> nombres = List.of(
                "Enero 2024", "Febrero 2024", "Marzo 2024", "Abril 2024",
                "Mayo 2024", "Junio 2024", "Julio 2024", "Agosto 2024",
                "Septiembre 2024", "Octubre 2024", "Noviembre 2024", "Diciembre 2024"
            );
            List<Periodo> periodos = nombres.stream().map(n -> {
                Periodo p = new Periodo();
                p.setNombre(n);
                return p;
            }).toList();
            periodoRepository.saveAll(periodos);
            System.out.println("✅ Periodos creados.");
        }
    }

    private Usuario crearUsuario(String login, String password) {
        Usuario u = new Usuario();
        u.setLogin(login);
        u.setPassword(password);
        return u;
    }
}
