package com.solocar.api.repository;

import com.solocar.api.model.Usuario;
import java.time.LocalDate;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Repositorio que maneja las operaciones de base de datos
 * para la tabla usuarios
 */
@Repository
public class UsuarioRepository {

    private final JdbcTemplate jdbcTemplate;

    // Constructor con inyeccion de dependencias
    public UsuarioRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Mapeo de filas de la BD al objeto Usuario
    private final RowMapper<Usuario> usuarioMapper = (rs, rowNum) -> {
        Usuario u = new Usuario();
        u.setId(rs.getInt("id"));
        u.setNombre(rs.getString("nombre"));
        u.setEmail(rs.getString("email"));
        u.setContrasena(rs.getString("contrasena"));
        u.setFechaRegistro(rs.getObject("fecha_registro", LocalDate.class));
        return u;
    };

    /**
     * Verifica si un email ya existe en la base de datos
     */
    public boolean existeEmail(String email) {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE email = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, email);
        return count != null && count > 0;
    }

    /**
     * Registra un nuevo usuario en la base de datos
     */
    public int registrar(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nombre, email, contrasena, " +
                     "fecha_registro) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getContrasena(),
                LocalDate.now());
    }

    /**
     * Busca un usuario por email y contrasena para el login
     */
    public Usuario buscarPorEmailYContrasena(String email, String contrasena) {
        String sql = "SELECT * FROM usuarios WHERE email = ? " +
                     "AND contrasena = ?";
        try {
            return jdbcTemplate.queryForObject(sql, usuarioMapper, 
                                               email, contrasena);
        } catch (Exception e) {
            return null;
        }
    }
}