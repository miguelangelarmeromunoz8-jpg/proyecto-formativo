package com.smartledger.ia.config;

import com.smartledger.ia.model.Usuario;
import com.smartledger.ia.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        List<Usuario> usuarios = usuarioRepository.findAll();

        for (Usuario usuario : usuarios) {

            if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
                System.out.println("El usuario " + usuario.getCorreo() + " no tiene contraseña. Se omite.");
                continue;
            }

            if (!usuario.getPassword().startsWith("$2a$")) {
                usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
                usuarioRepository.save(usuario);
                System.out.println("Contraseña encriptada para: " + usuario.getCorreo());
            }
        }
    }
}