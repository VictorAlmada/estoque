package com.victor.estoque.service;

import com.victor.estoque.dto.PageResponseDTO;
import com.victor.estoque.dto.ProdutoRequestDTO;
import com.victor.estoque.dto.ProdutoResponseDTO;
import com.victor.estoque.exception.ProdutoNaoEncontradoException;
import com.victor.estoque.mapper.ProdutoMapper;
import com.victor.estoque.model.Produto;
import com.victor.estoque.repository.ProdutoRepository;
import com.victor.estoque.repository.specification.ProdutoSpecification.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.victor.estoque.repository.specification.ProdutoSpecification.*;

@RequiredArgsConstructor
@Service
public class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final ProdutoMapper produtoMapper;


    @Override
    public ProdutoResponseDTO salvar(ProdutoRequestDTO dto) {
        Produto produto = produtoMapper.toEntity(dto);
        Produto salvo = produtoRepository.save(produto);
        return produtoMapper.toResponseDTO(salvo);
    }

    @Override
    public PageResponseDTO<ProdutoResponseDTO> listar(String nome, Integer quantidadeMin, Integer quantidadeMax, Pageable pageable) {

        Specification<Produto> spec = Specification.allOf();

        if (nome != null && !nome.isBlank()) {
            spec = spec.and(nomeContem(nome));
        }

        if (quantidadeMin != null) {
            spec = spec.and(quantidadeMaiorOuIgual(quantidadeMin));
        }

        if (quantidadeMax != null) {
            spec = spec.and(quantidadeMenorOuIgual(quantidadeMax));
        }

        Page<Produto> pagina = produtoRepository.findAll(spec, pageable);

        List<ProdutoResponseDTO> produtos = pagina
                .getContent()
                .stream()
                .map(produtoMapper::toResponseDTO)
                .toList();

        return PageResponseDTO.<ProdutoResponseDTO>builder()
                .dados(produtos)
                .pagina(pagina.getNumber())
                .totalPaginas(pagina.getTotalPages())
                .totalElementos(pagina.getTotalElements())
                .tamanhoPagina(pagina.getSize())
                .build();
    }

    @Override
    public ProdutoResponseDTO buscarPorId(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
        return produtoMapper.toResponseDTO(produto);
    }

    @Override
    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto) {

        //  A LÓGICA DE ATUALIZAR FUNCIONA ASSIM...

        // PROCURO NO BANCO UM PRODUTO COM O ID PASSADO POR ARGUMENTO
        // OBS: SE NÃO ACHAR, LANÇA EXCEÇÃO
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));

        // ATUALIZA O PRODUTO ACHADO NO BANCO COM OS NOVOS DADOS PASSADOS POR ARGUMENTO
        produto.setNome(dto.getNome());
        produto.setQuantidade(dto.getQuantidade());

        // DÁ UM 'SAVE' NO PRODUTO PARA ATUALIZÁ-LO COM OS NOVOS DADOS
        Produto atualizado = produtoRepository.save(produto);

        // RETORNA UM DTO DE RESPOSTA COM O PRODUTO ATUALIZADO
        return produtoMapper.toResponseDTO(atualizado);
    }

    @Override
    public void deletar(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
        produtoRepository.delete(produto);
    }
}
