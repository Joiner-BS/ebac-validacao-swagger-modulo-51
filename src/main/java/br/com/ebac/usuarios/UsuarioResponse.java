package br.com.ebac.usuarios;

/**
 * Representa os dados retornados após o cadastro.
 *
 * O identificador permitirá verificar se repetir
 * a requisição retorna o mesmo usuário.
 */
public record UsuarioResponse(
        Long id,
        String nome,
        Integer idade
) {
}