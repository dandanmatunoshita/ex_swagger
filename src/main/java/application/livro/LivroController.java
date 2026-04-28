package application.livro;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
    name = "Livros",
    description = "Operações relacionadas ao gerenciamento de livros",
    externalDocs = @ExternalDocumentation(
        description = "Documentação OpenAPI",
        url = "https://swagger.io/docs/"
    )
)
@RestController
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @PostMapping
    @Operation(summary = "Cadastra um novo livro")
    @ApiResponse(
        responseCode = "200",
        description = "Livro cadastrado com sucesso",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = LivroDTO.class)
        )
    )
    @ApiResponse(
        responseCode = "404",
        description = "Autor não encontrado",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = ProblemDetail.class)
        )
    )
    public LivroDTO insert(
        @RequestBody LivroInsertDTO novoLivro
    ) {
        return livroService.insert(novoLivro);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um livro específico pelo ID")
    @ApiResponse(
        responseCode = "200",
        description = "Livro retornado com sucesso",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = LivroDTO.class)
        )
    )
    @ApiResponse(
        responseCode = "404",
        description = "Livro não encontrado",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = ProblemDetail.class)
        )
    )
    public LivroDTO getOne(
        @Parameter(description = "ID do livro a ser consultado", example = "1", required = true)
        @PathVariable Long id
    ) {
        return livroService.getOne(id);
    }

    @GetMapping
    @Operation(summary = "Lista todos os livros cadastrados")
    @ApiResponse(
        responseCode = "200",
        description = "Lista de livros retornada com sucesso"
    )
    public Iterable<LivroDTO> getAll() {
        return livroService.getAll();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados de um livro")
    @ApiResponse(
        responseCode = "200",
        description = "Livro atualizado com sucesso",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = LivroDTO.class)
        )
    )
    @ApiResponse(
        responseCode = "404",
        description = "Livro ou autor não encontrado",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = ProblemDetail.class)
        )
    )
    public LivroDTO update(
        @Parameter(description = "ID do livro a ser atualizado", example = "1", required = true)
        @PathVariable Long id,
        @RequestBody LivroInsertDTO novosDados
    ) {
        return livroService.update(id, novosDados);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove um livro pelo ID")
    @ApiResponse(
        responseCode = "200",
        description = "Livro removido com sucesso"
    )
    @ApiResponse(
        responseCode = "404",
        description = "Livro não encontrado",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = ProblemDetail.class)
        )
    )
    public void remove(
        @Parameter(description = "ID do livro a ser removido", example = "1", required = true)
        @PathVariable Long id
    ) {
        livroService.delete(id);
    }
}