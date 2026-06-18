package ec.edu.espe.sakila_api.controller;

import ec.edu.espe.sakila_api.entity.Actor;
import ec.edu.espe.sakila_api.service.ActorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/actores")
public class ActorController {

    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    @GetMapping
    public List<Actor> listarTodos() {
        return actorService.listarTodos();
    }

    @GetMapping("/{id}")
    public Actor buscarPorId(@PathVariable Short id) {
        return actorService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Actor> guardar(
            @RequestBody Actor actor) {

        Actor nuevoActor = actorService.guardar(actor);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nuevoActor);
    }

    @PutMapping("/{id}")
    public Actor actualizar(
            @PathVariable Short id,
            @RequestBody Actor actor) {

        return actorService.actualizar(id, actor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Short id) {

        actorService.eliminar(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public List<Actor> buscarPorApellido(
            @RequestParam String apellido) {

        return actorService.buscarPorApellido(apellido);
    }
}