package com.agenciaviagem.model;

/**
 * Enum para definir os perfis de acesso dos usuários
 */
public enum PerfilUsuario {
    ROLE_ADMIN("Administrador - Acesso total ao sistema"),
    ROLE_USER("Usuário comum - Acesso apenas leitura");

    private final String descricao;

    PerfilUsuario(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
