package com.victor.estoque.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PageResponseDTO<T> {

    private List<T> dados;

    private int pagina;

    private int totalPaginas;

    private long totalElementos;

    private int tamanhoPagina;

}
