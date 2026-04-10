package com.victor.estoque.config;

import com.victor.estoque.model.Produto;
import com.victor.estoque.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataLoaderConfig {

    private final ProdutoRepository produtoRepository;

    // ESSE CÓDIGO EXECUTA AUTOMATICAMENTE QUANDO A APLICAÇÃO INICIA
    @Bean
    CommandLineRunner carregarDados() {
        return args -> {
            if (produtoRepository.count() == 0) {
                produtoRepository.saveAll(List.of(
                        new Produto(null, "Farinha", 50),
                        new Produto(null, "Arroz", 100),
                        new Produto(null, "Feijão", 80),
                        new Produto(null, "Macarrão", 40),
                        new Produto(null, "Açucar", 60)
                ));
            }
        };
    }

}
