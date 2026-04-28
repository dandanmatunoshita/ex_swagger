package application.autor;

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
    name = "Autores",
    description = "Operações relacionadas ao gerenciamento de autores",
    externalDocs = @ExternalDocumentation(
        description = "Documentação OpenAPI",
        url = "https://swagger.io/docs/"
    )
)
@RestController
@RequestMapping("/autores")
public class AutorController {

    @Autowired
    private AutorService autorService;

    @PostMapping
    @Operation(summary = "Cadastra um novo autor")
    @ApiResponse(
        responseCode = "200",
        description = "Autor cadastrado com sucesso",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = AutorDTO.class)
        )
    )
    public AutorDTO insert(
        @RequestBody AutorInsertDTO novoAutor
    ) {
        return autorService.insert(novoAutor);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um autor específico pelo ID")
    @ApiResponse(
        responseCode = "200",
        description = "Autor retornado com sucesso",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = AutorDTO.class)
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
    public AutorDTO getOne(
        @Parameter(description = "ID do autor a ser consultado", example = "1", required = true)
        @PathVariable Long id
    ) {
        return autorService.getOne(id);
    }

    @GetMapping
    @Operation(summary = "Lista todos os autores cadastrados")
    @ApiResponse(
        responseCode = "200",
        description = "Lista de autores retornada com sucesso"
    )
    public Iterable<AutorDTO> getAll() {
        return autorService.getAll();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados de um autor")
    @ApiResponse(
        responseCode = "200",
        description = "Autor atualizado com sucesso",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = AutorDTO.class)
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
    public AutorDTO update(
        @Parameter(description = "ID do autor a ser atualizado", example = "1", required = true)
        @PathVariable Long id,
        @RequestBody AutorInsertDTO novosDados
    ) {
        return autorService.update(id, novosDados);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove um autor pelo ID")
    @ApiResponse(
        responseCode = "200",
        description = "Autor removido com sucesso"
    )
    @ApiResponse(
        responseCode = "404",
        description = "Autor não encontrado",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = ProblemDetail.class)
        )
    )
    public void remove(
        @Parameter(description = "ID do autor a ser removido", example = "1", required = true)
        @PathVariable Long id
    ) {
        autorService.delete(id);
    }
}