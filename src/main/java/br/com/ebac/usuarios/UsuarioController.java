package br.com.ebac.usuarios;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * Disponibiliza e documenta o endpoint de cadastro.
 */
@RestController
@Tag(
        name = "Usuários",
        description = "Cadastro de usuários com validação dos dados."
)
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Operation(
            summary = "Cadastrar usuário",
            description = """
                    Recebe nome e idade e valida os campos antes do cadastro.
                    Repetir nome e idade exatamente iguais retorna o mesmo ID
                    enquanto a aplicação estiver em execução.
                    Conforme o requisito didático, ambas as situações retornam 201.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Usuário criado ou cadastro existente reutilizado.",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = UsuarioResponse.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Dados inválidos ou corpo da requisição ilegível.",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = ErroResponse.class
                            )
                    )
            )
    })
    @PostMapping("/usuarios")
    public ResponseEntity<UsuarioResponse> cadastrar(
            @RequestBody @Valid UsuarioRequest dados) {

        UsuarioResponse usuario = usuarioService.cadastrar(dados);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(usuario);
    }
}