package com.victor.estoque.repository.specification;

import com.victor.estoque.model.Produto;
import org.springframework.data.jpa.domain.Specification;

public class ProdutoSpecification {

    public static Specification<Produto> nomeContem(String nome) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("nome")),
                        "%" + nome.toLowerCase() + "%"
                );
    }

    public static Specification<Produto> quantidadeMaiorOuIgual(Integer quantidadeMin) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.greaterThanOrEqualTo(
                        root.get("quantidade"),
                        quantidadeMin
                );
    }

    public static Specification<Produto> quantidadeMenorOuIgual(Integer quantidadeMax) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.lessThanOrEqualTo(
                        root.get("quantidade"),
                        quantidadeMax
                );
    }



}
