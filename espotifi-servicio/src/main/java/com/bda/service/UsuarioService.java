package com.bda.service;

import com.bda.domain.Usuario;
import com.bda.dto.UsuarioDTO;
import com.bda.repository.UsuarioRepository;
import com.bda.util.PasswordUtil;
import com.bda.validation.Validaciones;

public class UsuarioService {

    private final UsuarioRepository usuarios;

    public UsuarioService() {
        this(new UsuarioRepository());
    }

    public UsuarioService(UsuarioRepository usuarios) {
        this.usuarios = java.util.Objects.requireNonNull(usuarios);
    }

    public Usuario registrar(String nombreUsuario, String correo, String password, String imagenPerfil) {
        Validaciones.longitud(nombreUsuario, "nombre de usuario", 3, 40);
        String nombre = nombreUsuario.trim();
        String email = Validaciones.correo(correo);
        if (usuarios.existeNombreUsuario(nombre)) {
            throw new IllegalArgumentException("Ese nombre de usuario ya está registrado.");
        }
        if (usuarios.existeCorreo(email)) {
            throw new IllegalArgumentException("Ese correo ya está registrado.");
        }
        Usuario usuario = new Usuario(nombre, email, PasswordUtil.hash(password), limpiarOpcional(imagenPerfil));
        usuarios.guardar(usuario);
        usuario.setPasswordHash(null);
        return usuario;
    }

    public UsuarioDTO registrarDTO(String nombreUsuario, String correo, String password, String imagenPerfil) {
        return UsuarioDTO.desde(registrar(nombreUsuario, correo, password, imagenPerfil));
    }

    public Usuario iniciarSesion(String correo, String password) {
        String email = Validaciones.correo(correo);
        Usuario usuario = usuarios.buscarPorCorreo(email);
        if (usuario == null || !PasswordUtil.verificar(password, usuario.getPasswordHash())) {
            throw new IllegalArgumentException("Correo o contraseña incorrectos.");
        }
        usuario.setPasswordHash(null);
        return usuario;
    }

    public UsuarioDTO iniciarSesionDTO(String correo, String password) {
        return UsuarioDTO.desde(iniciarSesion(correo, password));
    }

    public Usuario buscarPorId(String usuarioId) {
        Validaciones.idMongo(usuarioId);
        Usuario usuario = usuarios.buscarPorId(usuarioId);
        if (usuario != null) {
            usuario.setPasswordHash(null);
        }
        return usuario;
    }

    public UsuarioDTO buscarPorIdDTO(String usuarioId) {
        return UsuarioDTO.desde(buscarPorId(usuarioId));
    }

    public Usuario actualizarPerfil(String usuarioId, String nombreUsuario, String correo, String nuevaPassword, String imagenPerfil) {
        Validaciones.idMongo(usuarioId);
        Validaciones.longitud(nombreUsuario, "nombre de usuario", 3, 40);
        String email = Validaciones.correo(correo);
        Usuario actual = usuarios.buscarPorId(usuarioId);
        if (actual == null) {
            throw new IllegalArgumentException("No existe el usuario.");
        }
        Usuario porNombre = usuarios.buscarPorNombreUsuario(nombreUsuario.trim());
        if (porNombre != null && !usuarioId.equals(porNombre.getId())) {
            throw new IllegalArgumentException("Ese nombre de usuario ya está ocupado.");
        }
        Usuario porCorreo = usuarios.buscarPorCorreo(email);
        if (porCorreo != null && !usuarioId.equals(porCorreo.getId())) {
            throw new IllegalArgumentException("Ese correo ya está registrado.");
        }
        actual.setNombreUsuario(nombreUsuario.trim());
        actual.setCorreo(email);
        actual.setImagenPerfil(limpiarOpcional(imagenPerfil));
        actual.setPasswordHash(nuevaPassword == null || nuevaPassword.isBlank() ? null : PasswordUtil.hash(nuevaPassword));
        if (!usuarios.actualizarPerfil(actual)) {
            throw new IllegalStateException("No se pudo actualizar el perfil.");
        }
        actual.setPasswordHash(null);
        return actual;
    }

    public UsuarioDTO actualizarPerfilDTO(String usuarioId, String nombreUsuario, String correo, String nuevaPassword, String imagenPerfil) {
        return UsuarioDTO.desde(actualizarPerfil(usuarioId, nombreUsuario, correo, nuevaPassword, imagenPerfil));
    }

    private String limpiarOpcional(String valor) {
        return valor == null || valor.isBlank() ? null : valor.trim();
    }
}
