package application.autor;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO para criação/alteração de Autor")
public record AutorInsertDTO(
    @Schema(description = "Nome do autor", example = "Machado de Assis", requiredMode = Schema.RequiredMode.REQUIRED)
    String nome,

    @Schema(description = "Email do autor", example = "machado@email.com", requiredMode = Schema.RequiredMode.REQUIRED)
    String email
) {}