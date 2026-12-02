package com.upc.backendintellijgrupo4.Services;

import com.upc.backendintellijgrupo4.DTOs.RegistroDTO;
import com.upc.backendintellijgrupo4.DTOs.UsuarioDTO;
import com.upc.backendintellijgrupo4.Entities.Rol;
import com.upc.backendintellijgrupo4.Entities.Usuario;
import com.upc.backendintellijgrupo4.Exceptions.CorreoDuplicadoException;
import com.upc.backendintellijgrupo4.Exceptions.RecursoNoEncontradoException;
import com.upc.backendintellijgrupo4.Repositories.ProgresoLeccionRepository;
import com.upc.backendintellijgrupo4.Repositories.ResultadoEvaluacionRepository;
import com.upc.backendintellijgrupo4.Repositories.RolRepository;
import com.upc.backendintellijgrupo4.Repositories.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;
    private final ProgresoLeccionRepository progresoLeccionRepository;
    private final ResultadoEvaluacionRepository resultadoEvaluacionRepository;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          RolRepository rolRepository,
                          PasswordEncoder passwordEncoder,
                          ProgresoLeccionRepository progresoLeccionRepository,
                          ResultadoEvaluacionRepository resultadoEvaluacionRepository) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
        this.progresoLeccionRepository = progresoLeccionRepository;
        this.resultadoEvaluacionRepository = resultadoEvaluacionRepository;
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con id " + id));
    }

    public Usuario guardar(UsuarioDTO usuarioDTO) {

        // El correo no se puede repetir
        if (usuarioRepository.existsByCorreo(usuarioDTO.getCorreo())) {
            throw new CorreoDuplicadoException(usuarioDTO.getCorreo());
        }

        Usuario usuario = new Usuario();

        usuario.setNombres(usuarioDTO.getNombres());
        usuario.setApellidos(usuarioDTO.getApellidos());
        usuario.setCorreo(usuarioDTO.getCorreo());

        // Encriptar la contraseña antes de guardarla
        usuario.setPasswordHash(
                passwordEncoder.encode(usuarioDTO.getPasswordHash())
        );

        usuario.setEstado(usuarioDTO.getEstado());
        usuario.setFechaRegistro(LocalDateTime.now());
        usuario.setRol(buscarRol(usuarioDTO.getRolId()));

        return usuarioRepository.save(usuario);
    }

    public Usuario registrar(RegistroDTO registroDTO) {

        if (usuarioRepository.existsByCorreo(registroDTO.getCorreo())) {
            throw new CorreoDuplicadoException(registroDTO.getCorreo());
        }

        Rol rolEstudiante = rolRepository.findByNombre("USER")
                .orElseThrow(() -> new RecursoNoEncontradoException("Rol USER no encontrado"));

        Usuario usuario = new Usuario();

        usuario.setNombres(registroDTO.getNombres());
        usuario.setApellidos(registroDTO.getApellidos());
        usuario.setCorreo(registroDTO.getCorreo());
        usuario.setPasswordHash(passwordEncoder.encode(registroDTO.getPassword()));
        usuario.setEstado("activo");
        usuario.setFechaRegistro(LocalDateTime.now());
        usuario.setRol(rolEstudiante);

        return usuarioRepository.save(usuario);
    }

    public Usuario modificar(Long id, UsuarioDTO usuarioDTO) {

        Usuario usuario = buscarPorId(id);

        // Si cambia el correo, no puede pertenecer a otro usuario
        if (usuarioDTO.getCorreo() != null
                && !usuarioDTO.getCorreo().equalsIgnoreCase(usuario.getCorreo())
                && usuarioRepository.existsByCorreo(usuarioDTO.getCorreo())) {
            throw new CorreoDuplicadoException(usuarioDTO.getCorreo());
        }

        if (usuarioDTO.getNombres() != null) {
            usuario.setNombres(usuarioDTO.getNombres());
        }

        if (usuarioDTO.getApellidos() != null) {
            usuario.setApellidos(usuarioDTO.getApellidos());
        }

        if (usuarioDTO.getCorreo() != null) {
            usuario.setCorreo(usuarioDTO.getCorreo());
        }

        // La contraseña solo cambia si se envía una nueva (se conserva la encriptada)
        if (usuarioDTO.getPasswordHash() != null && !usuarioDTO.getPasswordHash().isBlank()) {
            usuario.setPasswordHash(
                    passwordEncoder.encode(usuarioDTO.getPasswordHash())
            );
        }

        if (usuarioDTO.getEstado() != null) {
            usuario.setEstado(usuarioDTO.getEstado());
        }

        if (usuarioDTO.getRolId() != null) {
            usuario.setRol(buscarRol(usuarioDTO.getRolId()));
        }

        return usuarioRepository.save(usuario);
    }

    // Elimina primero el progreso y los resultados del usuario para respetar las llaves foráneas
    @Transactional
    public void eliminar(Long id) {

        Usuario usuario = buscarPorId(id);

        progresoLeccionRepository.deleteAll(progresoLeccionRepository.findByUsuarioId(id));
        resultadoEvaluacionRepository.deleteAll(resultadoEvaluacionRepository.findByUsuarioId(id));

        usuarioRepository.delete(usuario);
    }

    private Rol buscarRol(Long rolId) {
        return rolRepository.findById(rolId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Rol no encontrado"));
    }
}
