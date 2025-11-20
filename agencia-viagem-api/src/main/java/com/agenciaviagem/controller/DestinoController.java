package com.agenciaviagem.controller;

import com.agenciaviagem.dto.AvaliacaoRequestDTO;
import com.agenciaviagem.dto.DestinoRequestDTO;
import com.agenciaviagem.dto.DestinoResponseDTO;
import com.agenciaviagem.service.DestinoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controller para gerenciamento de destinos
 * GET: Público (todos podem acessar)
 * POST/DELETE: Apenas ADMIN
 */
@RestController
@RequestMapping("/api/destinos")
@CrossOrigin(origins = "*")
public class DestinoController {

    @Autowired
    private DestinoService destinoService;

    /**
     * POST /api/destinos - Cadastrar novo destino
     * Apenas ADMIN pode cadastrar
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DestinoResponseDTO> cadastrarDestino(
            @Valid @RequestBody DestinoRequestDTO requestDTO) {
        
        DestinoResponseDTO response = destinoService.cadastrarDestino(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * GET /api/destinos - Listar todos os destinos
     */
    @GetMapping
    public ResponseEntity<List<DestinoResponseDTO>> listarDestinos() {
        List<DestinoResponseDTO> destinos = destinoService.listarTodos();
        return ResponseEntity.ok(destinos);
    }

    /**
     * GET /api/destinos/{id} - Visualizar detalhes de um destino
     */
    @GetMapping("/{id}")
    public ResponseEntity<DestinoResponseDTO> buscarDestinoPorId(@PathVariable Long id) {
        DestinoResponseDTO destino = destinoService.buscarPorId(id);
        return ResponseEntity.ok(destino);
    }

    /**
     * GET /api/destinos/pesquisa?termo=... - Pesquisar por nome ou localização
     */
    @GetMapping("/pesquisa")
    public ResponseEntity<List<DestinoResponseDTO>> pesquisarDestinos(
            @RequestParam(required = false) String termo) {
        
        List<DestinoResponseDTO> destinos = destinoService.pesquisarDestinos(termo);
        return ResponseEntity.ok(destinos);
    }

    /**
     * PATCH /api/destinos/{id}/avaliar - Avaliar destino
     */
    @PatchMapping("/{id}/avaliar")
    public ResponseEntity<DestinoResponseDTO> avaliarDestino(
            @PathVariable Long id,
            @Valid @RequestBody AvaliacaoRequestDTO avaliacaoDTO) {
        
        DestinoResponseDTO destino = destinoService.avaliarDestino(id, avaliacaoDTO);
        return ResponseEntity.ok(destino);
    }

    /**
     * DELETE /api/destinos/{id} - Excluir destino
     * Apenas ADMIN pode excluir
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, String>> excluirDestino(@PathVariable Long id) {
        destinoService.excluirDestino(id);
        return ResponseEntity.ok(Map.of("mensagem", "Destino excluído com sucesso"));
    }
}
