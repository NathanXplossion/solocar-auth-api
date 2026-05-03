package com.solocar.api.service;

import com.solocar.api.model.Usuario;
import com.solocar.api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

/**
 * Servicio que contiene la logica de negocio
 * para el registro e inicio de sesion de usuarios
 */
@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;

    // Constructor con inyeccion de dependencias
    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Registra un nuevo usuario verificando que el email
     * no este previamente registrado
     */
    public String registrar(Usuario usuario) {
        // Verificar si el email ya existe
        if (usuarioRepository.existeEmail(usuario.getEmail())) {
            return "ERROR: El email ya se encuentra registrado en el sistema";
        }

        // Guardar el usuario en la base de datos
        int resultado = usuarioRepository.registrar(usuario);

        if (resultado > 0) {
            return "Registro exitoso. Bienvenido " + usuario.getNombre();
        } else {
            return "ERROR: No se pudo completar el registro";
        }
    }

    /**
     * Valida las credenciales del usuario para el inicio de sesion
     */
    public String login(String email, String contrasena) {
        // Verificar que el email existe
        if (!usuarioRepository.existeEmail(email)) {
            return "ERROR: El email no se encuentra registrado en el sistema";
        }

        // Buscar usuario con email y contrasena
        Usuario usuario = usuarioRepository
                .buscarPorEmailYContrasena(email, contrasena);

        if (usuario != null) {
            return "Autenticacion satisfactoria. Bienvenido " 
                    + usuario.getNombre();
        } else {
            return "ERROR: Contrasena incorrecta";
        }
    }
}