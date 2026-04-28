package application.livro;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO para retorno de Livro")
public record LivroDTO(
    @Schema(description = "ID do livro", example = "1")
    Long id,

    @Schema(description = "Título do livro", example = "Dom Casmurro")
    String titulo,

    @Schema(description = "Ano de publicação", example = "1899")
    Integer anoPublicacao,

    @Schema(description = "ID do autor", example = "1")
    Long autorId,

    @Schema(description = "Nome do autor", example = "Machado de Assis")
    String autorNome
) {
    public LivroDTO(Livro livro) {
        this(
            livro.getId(),
            livro.getTitulo(),
            livro.getAnoPublicacao(),
            livro.getAutor().getId(),
            livro.getAutor().getNome()
        );
    }
}