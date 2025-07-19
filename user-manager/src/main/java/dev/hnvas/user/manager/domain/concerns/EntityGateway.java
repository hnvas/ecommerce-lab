package dev.hnvas.user.manager.domain.concerns;

import java.util.Optional;

import dev.hnvas.user.manager.domain.model.user.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface EntityGateway<E extends Entity> {

  Mono<E> create(E entity);

  Mono<Optional<User>> findById(Identifier id);

  Mono<E> update(E entity);

  Flux<E> fetchAll();
}
