package com.agenciaviagem.dto;

import com.agenciaviagem.model.PerfilUsuario;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para resposta de login bem-sucedido
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDTO {

    private String message;
    private String username;
    private PerfilUsuario perfil;
    private Boolean authenticated;
}
