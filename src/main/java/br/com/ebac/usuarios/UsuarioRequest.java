package br.com.ebac.usuarios;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Define os dados recebidos e sua documentação no Swagger.
 */
@Schema(description = "Dados necessários para cadastrar um usuário.")
public record UsuarioRequest(

        @Schema(
                description = "Nome do usuário, com no mínimo 3 caracteres.",
                example = "Ana",
                minLength = 3,
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull(message = "O nome é obrigatório.")
        @NotBlank(message = "O nome não pode estar vazio.")
        @Size(min = 3, message = "O nome deve ter no mínimo 3 caracteres.")
        String nome,

        @Schema(
                description = "Idade do usuário, obrigatoriamente maior que zero.",
                example = "30",
                minimum = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull(message = "A idade é obrigatória.")
        @Positive(message = "A idade deve ser maior que zero.")
        Integer idade
) {
}