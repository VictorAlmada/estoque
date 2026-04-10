package com.victor.estoque.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "DTO para criação/atualização de produto")
public class ProdutoRequestDTO {

    @NotBlank(message = "O nome é obrigatório")
    @Schema(description = "Nome do produto", example = "Arroz")
    private String nome;

    @NotNull(message = "A quantidade é obrigatória")
    @Min(value = 0, message = "A quantidade não pode ser negativa")
    @Schema(description = "Quantidade do produto", example = "100")
    private Integer quantidade;

}
