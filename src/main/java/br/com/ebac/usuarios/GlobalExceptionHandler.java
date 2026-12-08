package br.com.ebac.usuarios;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

/**
 * Centraliza o tratamento dos erros previstos nas requisições.
 *
 * @RestControllerAdvice combina @ControllerAdvice e @ResponseBody,
 * permitindo devolver os objetos de erro como JSON.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Captura as falhas das regras acionadas por @Valid.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> tratarValidacao(
            MethodArgumentNotValidException excecao) {

        // Identifica cada campo e sua mensagem personalizada.
        // A ordenação mantém a apresentação dos erros previsível.
        List<String> erros = excecao.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(erro -> erro.getField()
                        + ": "
                        + erro.getDefaultMessage())
                .distinct()
                .sorted()
                .toList();

        ErroResponse resposta = new ErroResponse(
                "Dados inválidos.",
                erros
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(resposta);
    }

    /**
     * Trata corpo ausente, JSON malformado ou dados que não podem
     * ser convertidos para os tipos esperados.
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResponse> tratarCorpoInvalido(
            HttpMessageNotReadableException excecao) {

        ErroResponse resposta = new ErroResponse(
                "Corpo da requisição inválido.",
                List.of(
                        "Envie um objeto JSON com nome textual e idade inteira."
                )
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(resposta);
    }
}
