package ec.edu.espe.sakila_api.service;

import ec.edu.espe.sakila_api.entity.Film;
import ec.edu.espe.sakila_api.repository.FilmRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmService {

    private final FilmRepository filmRepository;

    public FilmService(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    public List<Film> listarTodas() {
        return filmRepository.findAll();
    }

    public Film buscarPorId(Short id) {

        return filmRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("La película no existe"));
    }

    public List<Film> buscarPorTitulo(String titulo) {
        return filmRepository
                .findByTitleContainingIgnoreCase(titulo);
    }
}