package com.agenciaviagem.service;

import com.agenciaviagem.dto.UsuarioRequestDTO;
import com.agenciaviagem.exception.ConflictException;
import com.agenciaviagem.exception.ResourceNotFoundException;
import com.agenciaviagem.model.Usuario;
import com.agenciaviagem.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Serviço para gerenciar operações de usuários
 */
@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Lista todos os usuários
     */
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    /**
     * Busca usuário por ID
     */
    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário", "ID", id));
    }

    /**
     * Cria novo usuário
     */
    @Transactional
    public Usuario criar(UsuarioRequestDTO dto) {
        // Validações
        if (usuarioRepository.existsByUsername(dto.getUsername())) {
            throw new ConflictException("Username já existe: " + dto.getUsername());
        }
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new ConflictException("Email já existe: " + dto.getEmail());
        }

        // Criar usuário
        Usuario usuario = new Usuario();
        usuario.setUsername(dto.getUsername());
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        usuario.setEmail(dto.getEmail());
        usuario.setPerfil(dto.getPerfil());
        usuario.setAtivo(true);

        return usuarioRepository.save(usuario);
    }

    /**
     * Atualiza usuário existente
     */
    @Transactional
    public Usuario atualizar(Long id, UsuarioRequestDTO dto) {
        Usuario usuario = buscarPorId(id);

        // Atualizar campos
        if (dto.getEmail() != null && !dto.getEmail().equals(usuario.getEmail())) {
            if (usuarioRepository.existsByEmail(dto.getEmail())) {
                throw new ConflictException("Email já existe: " + dto.getEmail());
            }
            usuario.setEmail(dto.getEmail());
        }

        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        if (dto.getPerfil() != null) {
            usuario.setPerfil(dto.getPerfil());
        }

        return usuarioRepository.save(usuario);
    }

    /**
     * Desativa usuário (soft delete)
     */
    @Transactional
    public void desativar(Long id) {
        Usuario usuario = buscarPorId(id);
        usuario.setAtivo(false);
        usuarioRepository.save(usuario);
    }

    /**
     * Remove usuário permanentemente
     */
    @Transactional
    public void deletar(Long id) {
        Usuario usuario = buscarPorId(id);
        usuarioRepository.delete(usuario);
    }
}
