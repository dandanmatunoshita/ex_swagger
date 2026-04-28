package application.livro;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO para criação/alteração de Livro")
public record LivroInsertDTO(
    @Schema(description = "Título do livro", example = "Dom Casmurro", requiredMode = Schema.RequiredMode.REQUIRED)
    String titulo,

    @Schema(description = "Ano de publicação", example = "1899", requiredMode = Schema.RequiredMode.REQUIRED)
    Integer anoPublicacao,

    @Schema(description = "ID do autor do livro", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    Long autorId
) {}