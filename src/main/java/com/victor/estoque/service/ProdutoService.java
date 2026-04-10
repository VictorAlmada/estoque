package com.victor.estoque.service;

import com.victor.estoque.dto.PageResponseDTO;
import com.victor.estoque.dto.ProdutoRequestDTO;
import com.victor.estoque.dto.ProdutoResponseDTO;
import org.springframework.data.domain.Pageable;

public interface ProdutoService {

    ProdutoResponseDTO salvar(ProdutoRequestDTO dto);

    PageResponseDTO<ProdutoResponseDTO> listar(String nome, Integer quantidadeMin, Integer quantidadeMax, Pageable pageable);

    ProdutoResponseDTO buscarPorId(Long id);

    ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto);

    void deletar(Long id);

}
