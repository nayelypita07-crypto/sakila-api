package ec.edu.espe.sakila_api.controller;

import ec.edu.espe.sakila_api.entity.Film;
import ec.edu.espe.sakila_api.service.FilmService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
public class FilmController {

    private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping
    public List<Film> listarTodas() {
        return filmService.listarTodas();
    }

    @GetMapping("/{id}")
    public Film buscarPorId(@PathVariable Short id) {
        return filmService.buscarPorId(id);
    }

    @GetMapping("/buscar")
    public List<Film> buscarPorTitulo(
            @RequestParam String titulo) {

        return filmService.buscarPorTitulo(titulo);
    }
}