package com.victor.estoque.controller;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Key;
import java.util.Date;

@RestController
public class TesteJwtController {

    private final Key SECRET_KEY = Keys.hmacShaKeyFor("minha-chave-secreta-minha-chave-secreta".getBytes());

    @GetMapping("/gerar-token")
    public String gerarToken() {
        return Jwts.builder()
                .setSubject("admin") // quem é o usuário
                .claim("roles", "ROLE_ADMIN")
                .setIssuedAt(new Date()) // quando foi criado
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 10)) // 10 min
                .signWith(SECRET_KEY)
                .compact();
    }

    @GetMapping("/validar-token")
    public String validarToken(String token) {

        try {
            Jwts.parserBuilder()
                    .setSigningKey(SECRET_KEY)
                    .build()
                    .parseClaimsJws(token);
            return "Token válido!";
        } catch (Exception e) {
            return "Token inválido!";
        }

    }

}
