package com.solocar.api.controller;

import com.solocar.api.model.Usuario;
import com.solocar.api.service.AuthService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST que expone los endpoints
 * de registro e inicio de sesion
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    // Constructor con inyeccion de dependencias
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Endpoint de registro de usuario
     * POST /api/auth/registro
     * Body: { "nombre", "email", "contrasena" }
     */
    @PostMapping("/registro")
    public ResponseEntity<String> registro(@RequestBody Usuario usuario) {
        String resultado = authService.registrar(usuario);

        if (resultado.startsWith("ERROR")) {
            return ResponseEntity.badRequest().body(resultado);
        }
        return ResponseEntity.ok(resultado);
    }

    /**
     * Endpoint de inicio de sesion
     * POST /api/auth/login
     * Body: { "email", "contrasena" }
     */
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> 
            credenciales) {
        String email = credenciales.get("email");
        String contrasena = credenciales.get("contrasena");

        String resultado = authService.login(email, contrasena);

        if (resultado.startsWith("ERROR")) {
            return ResponseEntity.badRequest().body(resultado);
        }
        return ResponseEntity.ok(resultado);
    }
}