package com.controlpulseras;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Profile("local")
public class UsuarioInicializador implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.user}")
    private String adminUsername;

    @Value("${app.admin.password}")
    private String adminPassword;

    public UsuarioInicializador(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        if (usuarioRepository.existsByUsername(adminUsername)) {
            System.out.println("La cuenta administradora ya existe.");
            return;
        }

        Usuario admin = new Usuario();
        admin.setNombre("InkaTeam");
        admin.setUsername(adminUsername);
        admin.setPassword(passwordEncoder.encode(adminPassword));
        admin.setRol("ADMIN");
        admin.setActivo(true);

        usuarioRepository.save(admin);

        System.out.println("Cuenta administradora creada correctamente.");
    }
}
