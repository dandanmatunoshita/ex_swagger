package application.livro;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import application.autor.Autor;
import application.autor.AutorRepository;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepo;

    @Autowired
    private AutorRepository autorRepo;

    public Iterable<LivroDTO> getAll() {
        return livroRepo.findAll().stream().map(LivroDTO::new).toList();
    }

    public LivroDTO insert(LivroInsertDTO dados) {
        Autor autor = autorRepo.findById(dados.autorId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor não encontrado"));

        Livro livro = new Livro(dados.titulo(), dados.anoPublicacao(), autor);
        return new LivroDTO(livroRepo.save(livro));
    }

    public LivroDTO getOne(Long id) {
        Optional<Livro> resultado = livroRepo.findById(id);

        if (resultado.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado");
        }

        return new LivroDTO(resultado.get());
    }

    public LivroDTO update(Long id, LivroInsertDTO dados) {
        Livro livro = livroRepo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado"));

        Autor autor = autorRepo.findById(dados.autorId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor não encontrado"));

        livro.setTitulo(dados.titulo());
        livro.setAnoPublicacao(dados.anoPublicacao());
        livro.setAutor(autor);

        return new LivroDTO(livroRepo.save(livro));
    }

    public void delete(Long id) {
        if (!livroRepo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado");
        }

        livroRepo.deleteById(id);
    }
}