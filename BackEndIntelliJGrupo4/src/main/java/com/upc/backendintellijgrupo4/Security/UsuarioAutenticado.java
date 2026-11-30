package com.upc.backendintellijgrupo4.Security;

import com.upc.backendintellijgrupo4.Exceptions.RecursoNoEncontradoException;
import com.upc.backendintellijgrupo4.Repositories.UsuarioRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

// Obtiene al usuario que hizo la petición (a partir del JWT) y valida que sea el dueño del recurso
@Component
public class UsuarioAutenticado {

    private final UsuarioRepository usuarioRepository;

    public UsuarioAutenticado(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public boolean esAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    // El filtro JWT guarda el correo como principal
    public Long idDe(Authentication authentication) {
        String correo = authentication.getName();

        return usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"))
                .getId();
    }

    // El administrador puede ver todo; un usuario solo lo suyo (403 si es de otro)
    public void validarPropietario(Authentication authentication, Long usuarioId) {

        if (esAdmin(authentication)) {
            return;
        }

        if (usuarioId == null || !usuarioId.equals(idDe(authentication))) {
            throw new AccessDeniedException("El recurso pertenece a otro usuario");
        }
    }
}
