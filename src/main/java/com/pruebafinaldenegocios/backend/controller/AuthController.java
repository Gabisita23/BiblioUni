package com.pruebafinaldenegocios.backend.controller;

import com.pruebafinaldenegocios.backend.segurity.JwtService;
import com.pruebafinaldenegocios.backend.dto.LoginRequest;
import com.pruebafinaldenegocios.backend.entity.Usuario;
import com.pruebafinaldenegocios.backend.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/auth")
@Tag(name = "Autenticación", description = "Inicio de sesión y generación de tokens JWT")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;

    public AuthController(
            UsuarioRepository usuarioRepository,
            JwtService jwtService) {

        this.usuarioRepository = usuarioRepository;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        Usuario usuario = usuarioRepository
                .findByUsername(request.getUsername())
                .orElse(null);

        if (usuario == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("mensaje", "Usuario o contraseña incorrectos"));
        }

        if (!usuario.getActivo()) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("mensaje", "El usuario está inactivo"));
        }

        if (!usuario.getPassword().equals(request.getPassword())) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("mensaje", "Usuario o contraseña incorrectos"));
        }

        String token = jwtService.generarToken(
                usuario.getUsername(),
                usuario.getRol().getNombre()
        );

        return ResponseEntity.ok(
                Map.of(
                        "mensaje", "Login exitoso",
                        "username", usuario.getUsername(),
                        "rol", usuario.getRol().getNombre(),
                        "token", token
                )
        );
    }
}