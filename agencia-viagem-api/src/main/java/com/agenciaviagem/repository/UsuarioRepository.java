package com.agenciaviagem.repository;

import com.agenciaviagem.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository para gerenciar operações de banco de dados da entidade Usuario
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca usuário por username (usado na autenticação)
     */
    Optional<Usuario> findByUsername(String username);

    /**
     * Verifica se existe usuário com o username
     */
    Boolean existsByUsername(String username);

    /**
     * Verifica se existe usuário com o email
     */
    Boolean existsByEmail(String email);
}
