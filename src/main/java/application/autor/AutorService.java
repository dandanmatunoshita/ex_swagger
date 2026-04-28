package application.autor;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepo;

    public Iterable<AutorDTO> getAll() {
        return autorRepo.findAll().stream().map(AutorDTO::new).toList();
    }

    public AutorDTO insert(AutorInsertDTO dados) {
        return new AutorDTO(autorRepo.save(new Autor(dados)));
    }

    public AutorDTO getOne(Long id) {
        Optional<Autor> resultado = autorRepo.findById(id);

        if (resultado.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor não encontrado");
        }

        return new AutorDTO(resultado.get());
    }

    public AutorDTO update(Long id, AutorInsertDTO dados) {
        Optional<Autor> resultado = autorRepo.findById(id);

        if (resultado.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor não encontrado");
        }

        Autor autor = resultado.get();
        autor.setNome(dados.nome());
        autor.setEmail(dados.email());

        return new AutorDTO(autorRepo.save(autor));
    }

    public void delete(Long id) {
        if (!autorRepo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor não encontrado");
        }

        autorRepo.deleteById(id);
    }
}