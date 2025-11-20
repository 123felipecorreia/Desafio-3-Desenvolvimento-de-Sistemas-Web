package com.agenciaviagem.controller;

import com.agenciaviagem.dto.LoginRequestDTO;
import com.agenciaviagem.dto.LoginResponseDTO;
import com.agenciaviagem.model.Usuario;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * Controller para autenticação de usuários
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    /**
     * Endpoint para login
     * POST /api/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequest) {
        // Tentar autenticar
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        // Se chegou aqui, autenticação foi bem-sucedida
        Usuario usuario = (Usuario) authentication.getPrincipal();

        LoginResponseDTO response = new LoginResponseDTO(
                "Login realizado com sucesso!",
                usuario.getUsername(),
                usuario.getPerfil(),
                true
        );

        return ResponseEntity.ok(response);
    }
}
