package com.upc.backendintellijgrupo4.Security;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(
            CustomUserDetailsService userDetailsService,
            JwtAuthenticationFilter jwtAuthenticationFilter) {

        this.userDetailsService = userDetailsService;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration)
            throws Exception {

        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider();

        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());

        return provider;
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(List.of(
                "http://localhost:4200",
                "https://main.d3gjku4wt6ia99.amplifyapp.com"
        ));
        config.setAllowedMethods(List.of(
                "GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"
        ));
        config.setAllowedHeaders(List.of(
                "Authorization", "Content-Type"
        ));

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return source;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                // API REST
                .csrf(csrf -> csrf.disable())

                .cors(cors -> cors.configurationSource(corsConfigurationSource()))

                .authorizeHttpRequests(auth -> auth

                        // =========================================
                        // SWAGGER
                        // =========================================
                        // Swagger puede abrirse sin JWT.
                        .requestMatchers(
                                "/swagger-ui.html",
                                "/swagger-ui/**",
                                "/v3/api-docs/**"
                        ).permitAll()


                        // =========================================
                        // LOGIN
                        // =========================================
                        // El login es libre porque necesitamos
                        // enviar las credenciales para obtener
                        // el JWT.
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/auth/login",
                                "/api/auth/registro"
                        ).permitAll()


                        // =========================================
                        // ADMIN - ROLES
                        // =========================================
                        .requestMatchers(
                                "/api/roles/**"
                        ).hasRole("ADMIN")


                        // =========================================
                        // ADMIN - USUARIOS
                        // =========================================
                        .requestMatchers(
                                "/api/usuarios/**"
                        ).hasRole("ADMIN")


                        // =========================================
                        // CONSULTAR CONTENIDO
                        // ADMIN + USER
                        // =========================================
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/idiomas/**",
                                "/api/niveles/**",
                                "/api/lecciones/**",
                                "/api/evaluaciones/**",
                                "/api/preguntas-evaluacion/**",
                                "/api/opciones-pregunta/**"
                        ).hasAnyRole("ADMIN", "USER")


                        // =========================================
                        // CREAR CONTENIDO
                        // SOLO ADMIN
                        // =========================================
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/idiomas/**",
                                "/api/niveles/**",
                                "/api/lecciones/**",
                                "/api/evaluaciones/**",
                                "/api/preguntas-evaluacion/**",
                                "/api/opciones-pregunta/**"
                        ).hasRole("ADMIN")


                        // =========================================
                        // MODIFICAR CONTENIDO
                        // SOLO ADMIN
                        // =========================================
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/idiomas/**",
                                "/api/niveles/**",
                                "/api/lecciones/**",
                                "/api/evaluaciones/**",
                                "/api/preguntas-evaluacion/**",
                                "/api/opciones-pregunta/**"
                        ).hasRole("ADMIN")


                        // =========================================
                        // ELIMINAR CONTENIDO
                        // SOLO ADMIN
                        // =========================================
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/idiomas/**",
                                "/api/niveles/**",
                                "/api/lecciones/**",
                                "/api/evaluaciones/**",
                                "/api/preguntas-evaluacion/**",
                                "/api/opciones-pregunta/**"
                        ).hasRole("ADMIN")


                        // =========================================
                        // PROGRESO DE LECCIONES
                        // ADMIN + USER
                        // =========================================
                        .requestMatchers(
                                "/api/progreso-lecciones/**"
                        ).hasAnyRole("ADMIN", "USER")


                        // =========================================
                        // RESULTADOS DE EVALUACIÓN
                        // ADMIN + USER
                        // =========================================
                        .requestMatchers(
                                "/api/resultados-evaluacion/**"
                        ).hasAnyRole("ADMIN", "USER")


                        // =========================================
                        // TODO LO DEMÁS
                        // =========================================
                        // Cualquier endpoint que no esté
                        // expresamente permitido necesita JWT.
                        .anyRequest().authenticated()
                )

                // Respuestas de error en JSON:
                // sin token -> 401, con token pero sin permiso -> 403
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                            response.setContentType("application/json;charset=UTF-8");
                            response.getWriter().write(
                                    "{\"codigo\":401,\"mensaje\":\"Se requiere autenticación con un token JWT\",\"fecha\":\""
                                            + LocalDateTime.now() + "\"}"
                            );
                        })
                        .accessDeniedHandler((request, response, accessDeniedException) -> {
                            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                            response.setContentType("application/json;charset=UTF-8");
                            response.getWriter().write(
                                    "{\"codigo\":403,\"mensaje\":\"No tiene permisos para realizar esta operación\",\"fecha\":\""
                                            + LocalDateTime.now() + "\"}"
                            );
                        })
                )

                // No se utilizan sesiones HTTP.
                // Cada petición protegida debe enviar su JWT.
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                // Proveedor de autenticación
                .authenticationProvider(authenticationProvider())

                // El filtro JWT revisa el token antes
                // del filtro estándar de autenticación.
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}