package br.com.ebac.usuarios;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Define as informações gerais apresentadas no Swagger.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI documentacaoApi() {

        return new OpenAPI()
                .info(new Info()
                        .title("Cadastro de usuários — Módulo 51")
                        .version("1.0.0")
                        .description(
                                "API didática com validação, tratamento de erros "
                                        + "e reutilização de cadastros repetidos em memória."
                        ));
    }
}