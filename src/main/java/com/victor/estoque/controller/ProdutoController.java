package com.victor.estoque.controller;

import com.victor.estoque.dto.PageResponseDTO;
import com.victor.estoque.dto.ProdutoRequestDTO;
import com.victor.estoque.dto.ProdutoResponseDTO;
import com.victor.estoque.service.ProdutoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
@Tag(name = "Produtos", description = "API para gerenciamento de produtos do estoque")
public class ProdutoController {

    private final ProdutoService service;

    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> salvar(@RequestBody @Valid ProdutoRequestDTO dto) {
        ProdutoResponseDTO response = service.salvar(dto);
        return ResponseEntity.ok(response);
    }
    @GetMapping
    @Operation(summary = "Listar Produtos",
    description = "Retorna uma lista paginada de produtos com filtros opcionais")
    public ResponseEntity<PageResponseDTO<ProdutoResponseDTO>> listar(@Parameter(description = "Filtro por nome do produto") @RequestParam(required = false) String nome,
                                                                      @Parameter(description = "Quantidade mínima em estoque")@RequestParam(required = false) Integer quantidadeMin,
                                                                      @Parameter(description = "Quantidade máxima em estoque")@RequestParam(required = false) Integer quantidadeMax,
                                                                      @PageableDefault(size = 10, sort = "nome") @ParameterObject Pageable pageable) {
        PageResponseDTO<ProdutoResponseDTO> pagina = service.listar(nome, quantidadeMin, quantidadeMax, pageable);
        return ResponseEntity.ok(pagina);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> buscarPorId(@PathVariable Long id) {
        ProdutoResponseDTO produto = service.buscarPorId(id);
        return ResponseEntity.ok(produto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid ProdutoRequestDTO dto) {
        ProdutoResponseDTO produto = service.atualizar(id, dto);
        return ResponseEntity.ok(produto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }


}
