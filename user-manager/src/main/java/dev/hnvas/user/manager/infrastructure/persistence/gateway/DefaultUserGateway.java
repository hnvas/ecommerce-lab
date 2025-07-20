package dev.hnvas.user.manager.infrastructure.persistence.gateway;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.User;
import dev.hnvas.user.manager.domain.model.user.UserGateway;
import dev.hnvas.user.manager.domain.model.user.UserNotFoundException;
import dev.hnvas.user.manager.infrastructure.persistence.AddressRecord;
import dev.hnvas.user.manager.infrastructure.persistence.UserRecord;
import dev.hnvas.user.manager.infrastructure.persistence.repository.AddressRepository;
import dev.hnvas.user.manager.infrastructure.persistence.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class DefaultUserGateway implements UserGateway {

  private final UserRepository userRepository;
  private final AddressRepository addressRepository;

  public DefaultUserGateway(UserRepository userRepository, AddressRepository addressRepository) {
    this.userRepository = userRepository;
    this.addressRepository = addressRepository;
  }

  @Override
  public Mono<User> save(User entity) {
    return userRepository
        .save(UserRecord.fromModel(entity))
        .flatMap(
            userRecord ->
                Flux.fromIterable(entity.addresses())
                    .map(a -> AddressRecord.fromModel(a, entity.id()))
                    .flatMap(addressRepository::save)
                    .map(AddressRecord::toModel)
                    .collectList()
                    .map(userRecord::toModel));
  }

  @Override
  public Mono<Optional<User>> findById(Identifier id) {
    return userRepository
        .findById(UUID.fromString(id.value()))
        .flatMap(
            userRecord ->
                addressRepository
                    .findAllByUserId(UUID.fromString(id.value()))
                    .map(AddressRecord::toModel)
                    .collectList()
                    .map(userRecord::toModel))
        .map(Optional::of)
        .switchIfEmpty(Mono.error(new UserNotFoundException(id.value())));
  }

  @Override
  public Flux<User> fetchAll() {
    return userRepository
        .findAll()
        .flatMap(
            userRecord ->
                addressRepository
                    .findAllByUserId(userRecord.getId())
                    .map(AddressRecord::toModel)
                    .collectList()
                    .map(userRecord::toModel));
  }
}
