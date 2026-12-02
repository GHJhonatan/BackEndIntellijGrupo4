package com.upc.backendintellijgrupo4.Controllers;

import com.upc.backendintellijgrupo4.DTOs.LoginDTO;
import com.upc.backendintellijgrupo4.DTOs.LoginResponseDTO;
import com.upc.backendintellijgrupo4.DTOs.RegistroDTO;
import com.upc.backendintellijgrupo4.Repositories.UsuarioRepository;
import com.upc.backendintellijgrupo4.Security.JwtService;
import com.upc.backendintellijgrupo4.Services.UsuarioService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UsuarioRepository usuarioRepository;
    private final UsuarioService usuarioService;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UsuarioRepository usuarioRepository,
            UsuarioService usuarioService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.usuarioRepository = usuarioRepository;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody LoginDTO loginDTO) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                loginDTO.getCorreo(),
                                loginDTO.getPassword()
                        )
                );

        UserDetails userDetails =
                (UserDetails) authentication.getPrincipal();

        String token =
                jwtService.generateToken(userDetails);

        String rol =
                userDetails.getAuthorities()
                        .iterator()
                        .next()
                        .getAuthority()
                        .replace("ROLE_", "");

        Long id = usuarioRepository
                .findByCorreo(userDetails.getUsername())
                .map(usuario -> usuario.getId())
                .orElse(null);

        LoginResponseDTO response =
                new LoginResponseDTO(
                        token,
                        userDetails.getUsername(),
                        rol,
                        id
                );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/registro")
    public ResponseEntity<Void> registro(@Valid @RequestBody RegistroDTO registroDTO) {

        usuarioService.registrar(registroDTO);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}