package application.autor;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO para retorno de Autor")
public record AutorDTO(
    @Schema(description = "ID do autor", example = "1")
    Long id,

    @Schema(description = "Nome do autor", example = "Machado de Assis")
    String nome,

    @Schema(description = "Email do autor", example = "machado@email.com")
    String email
) {
    public AutorDTO(Autor autor) {
        this(autor.getId(), autor.getNome(), autor.getEmail());
    }
}