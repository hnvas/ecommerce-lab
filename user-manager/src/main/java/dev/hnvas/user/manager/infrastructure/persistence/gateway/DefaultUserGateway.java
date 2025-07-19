package dev.hnvas.user.manager.infrastructure.persistence.gateway;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.User;
import dev.hnvas.user.manager.domain.model.user.UserGateway;
import dev.hnvas.user.manager.domain.model.user.UserNotFoundException;
import dev.hnvas.user.manager.infrastructure.persistence.UserRecord;
import dev.hnvas.user.manager.infrastructure.persistence.repository.UserRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class DefaultUserGateway implements UserGateway {

  private final UserRepository userRepository;

  public DefaultUserGateway(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public Mono<User> create(User entity) {
    return userRepository
        .save(UserRecord.fromModel(entity))
        .map(u -> UserRecord.toModel(u, u.addresses()));
  }

  @Override
  public Mono<Optional<User>> findById(Identifier id) {
    return userRepository
        .findById(UUID.fromString(id.value()))
        .map(u -> Optional.of(UserRecord.toModel(u, u.addresses())))
        .switchIfEmpty(Mono.error(new UserNotFoundException(id.value())));
  }

  @Override
  public Mono<User> update(User entity) {
    return userRepository
        .save(UserRecord.fromModel(entity))
        .map(u -> UserRecord.toModel(u, u.addresses()));
  }

  @Override
  public Flux<User> fetchAll() {
    return userRepository.findAll().map(u -> UserRecord.toModel(u, u.addresses()));
  }
}
