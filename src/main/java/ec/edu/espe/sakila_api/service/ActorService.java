package ec.edu.espe.sakila_api.service;

import ec.edu.espe.sakila_api.entity.Actor;
import ec.edu.espe.sakila_api.repository.ActorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActorService {

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    public List<Actor> listarTodos() {
        return actorRepository.findAll();
    }

    public Actor buscarPorId(Short id) {
        return actorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("El actor no existe"));
    }

    public Actor guardar(Actor actor) {

        validar(actor);

        return actorRepository.save(actor);
    }

    public Actor actualizar(Short id, Actor actorActualizado) {

        Actor actorExistente = buscarPorId(id);

        actorExistente.setFirstName(actorActualizado.getFirstName());
        actorExistente.setLastName(actorActualizado.getLastName());

        return actorRepository.save(actorExistente);
    }

    public void eliminar(Short id) {

        Actor actor = buscarPorId(id);

        actorRepository.delete(actor);
    }

    public List<Actor> buscarPorApellido(String apellido) {
        return actorRepository
                .findByLastNameContainingIgnoreCase(apellido);
    }

    private void validar(Actor actor) {

        if (actor.getFirstName() == null ||
                actor.getFirstName().trim().isEmpty()) {

            throw new RuntimeException(
                    "El nombre no puede estar vacío");
        }

        if (actor.getLastName() == null ||
                actor.getLastName().trim().isEmpty()) {

            throw new RuntimeException(
                    "El apellido no puede estar vacío");
        }
    }
}