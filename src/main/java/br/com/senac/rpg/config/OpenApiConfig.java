package br.com.senac.rpg.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Projeto RPG")
                        .description("CRUD com exclusão lógica por status: -1 apagado, 0 inativo e 1 ativo.")
                        .version("1.0.0"));
    }
}
