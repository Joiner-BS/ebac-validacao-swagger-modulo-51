package br.com.ebac.usuarios;

import java.util.List;

/**
 * Define o formato das respostas de erro da API.
 */
public record ErroResponse(
        String mensagem,
        List<String> erros
) {
}