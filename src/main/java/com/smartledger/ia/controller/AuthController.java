package com.smartledger.ia.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartledger.ia.dto.LoginRequestDTO;
import com.smartledger.ia.dto.LoginResponseDTO;
import com.smartledger.ia.model.Usuario;
import com.smartledger.ia.security.jwt.JwtUtil;
import com.smartledger.ia.service.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
@Tag(name = "Autenticacion", description = "Login y generacion de tokens JWT")
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private JwtUtil jwtUtil;

    @Operation(summary = "Iniciar sesion", description = "Valida credenciales y devuelve un token JWT")
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid LoginRequestDTO loginRequest) {
        Optional<Usuario> usuarioOpt = usuarioService.autenticar(loginRequest.getCorreo(), loginRequest.getPassword());

        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            String token = jwtUtil.generarToken(usuario.getCorreo(), usuario.getRol());
            LoginResponseDTO response = new LoginResponseDTO();
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(401).body("Correo o contraseña incorrectos");
    }
}