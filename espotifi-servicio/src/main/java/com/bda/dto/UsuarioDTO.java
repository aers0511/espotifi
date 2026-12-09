package com.bda.dto;

import java.util.Date;

import com.bda.domain.Usuario;

public record UsuarioDTO(String id, String nombreUsuario, String correo,
        String imagenPerfil, Date fechaRegistro) {

    public static UsuarioDTO desde(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        return new UsuarioDTO(usuario.getId(), usuario.getNombreUsuario(), usuario.getCorreo(),
                usuario.getImagenPerfil(), usuario.getFechaRegistro());
    }
}
