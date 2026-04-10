package com.victor.estoque.mapper;

import com.victor.estoque.dto.ProdutoRequestDTO;
import com.victor.estoque.dto.ProdutoResponseDTO;
import com.victor.estoque.model.Produto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProdutoMapper {

    Produto toEntity(ProdutoRequestDTO dto);

    ProdutoResponseDTO toResponseDTO(Produto produto);

}
