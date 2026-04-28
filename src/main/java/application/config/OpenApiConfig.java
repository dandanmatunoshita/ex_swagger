package application.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "API de Livros e Autores",
        version = "v1",
        description = "API para gerenciamento de livros e autores, com autenticação JWT e documentação Swagger/OpenAPI",
        contact = @Contact(
            name = "Daniel",
            email = "dandanmatunoshita@email.com"
        ),
        license = @License(
            name = "MIT",
            url = "https://opensource.org/license/mit"
        )
    ),
    servers = {
        @Server(url = "/", description = "Servidor local"),
        @Server(url = "https://api-de-teste.sistema.com", description = "Servidor de testes")
    },
    security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
    name = "bearerAuth",
    type = SecuritySchemeType.HTTP,
    scheme = "bearer",
    bearerFormat = "JWT"
)
public class OpenApiConfig {
}