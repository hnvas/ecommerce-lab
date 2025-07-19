package dev.hnvas.user.manager.infrastructure.persistence.gateway;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.User;
import dev.hnvas.user.manager.domain.model.user.UserNotFoundException;
import dev.hnvas.user.manager.infrastructure.persistence.UserRecord;
import dev.hnvas.user.manager.infrastructure.persistence.repository.UserRepository;
import dev.hnvas.user.manager.util.providers.UserProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class DefaultUserGatewayTest {

  @Mock
  private UserRepository userRepository;

  @InjectMocks
  private DefaultUserGateway defaultUserGateway;

  @Test
  void create_shouldPersistAndReturnUser() {
    Identifier id = Identifier.unique();
    User user = UserProvider.randomUser(id);

    Mockito.when(userRepository.save(any()))
        .thenReturn(Mono.just(UserRecord.fromModel(user)));

    StepVerifier.create(defaultUserGateway.create(user))
        .expectNextMatches(u -> u.id().value().equals(user.id().value()))
        .verifyComplete();
  }

  @Test
  void findById_shouldReturnUserWhenExists() {
    Identifier id = Identifier.unique();
    User user = UserProvider.randomUser(id);
    UserRecord record = UserRecord.fromModel(user);

    Mockito.when(userRepository.findById(UUID.fromString(id.value())))
        .thenReturn(Mono.just(record));

    StepVerifier.create(defaultUserGateway.findById(id))
        .expectNextMatches(opt -> opt.isPresent() && opt.get().id().value().equals(id.value()))
        .verifyComplete();
  }

  @Test
  void findById_shouldErrorWhenUserNotFound() {
    Identifier id = Identifier.unique();

    Mockito.when(userRepository.findById(UUID.fromString(id.value())))
        .thenReturn(Mono.empty());

    StepVerifier.create(defaultUserGateway.findById(id))
        .expectErrorMatches(
            e -> e instanceof UserNotFoundException && e.getMessage().contains(id.value()))
        .verify();
  }

  @Test
  void update_shouldPersistAndReturnUpdatedUser() {
    Identifier id = Identifier.unique();
    User user = UserProvider.randomUser(id);

    Mockito.when(userRepository.save(any()))
        .thenReturn(Mono.just(UserRecord.fromModel(user)));

    StepVerifier.create(defaultUserGateway.update(user))
        .expectNextMatches(u -> u.id().value().equals(user.id().value()))
        .verifyComplete();
  }

  @Test
  void update_shouldErrorWhenRepositoryFails() {
    Identifier id = Identifier.unique();
    User user = UserProvider.randomUser(id);

    Mockito.when(userRepository.save(any()))
        .thenReturn(Mono.error(new RuntimeException("DB error")));

    StepVerifier.create(defaultUserGateway.update(user))
        .expectErrorMatches(e -> e instanceof RuntimeException && e.getMessage().equals("DB error"))
        .verify();
  }

  @Test
  void fetchAll_shouldReturnAllUsers() {
    User user1 = UserProvider.randomUser(Identifier.unique());
    User user2 = UserProvider.randomUser(Identifier.unique());

    Mockito.when(userRepository.findAll())
        .thenReturn(Flux.just(UserRecord.fromModel(user1), UserRecord.fromModel(user2)));

    StepVerifier.create(defaultUserGateway.fetchAll())
        .expectNextMatches(u -> u.id().value().equals(user1.id().value()))
        .expectNextMatches(u -> u.id().value().equals(user2.id().value()))
        .verifyComplete();
  }

  @Test
  void fetchAll_shouldReturnEmptyWhenNoUsers() {
    Mockito.when(userRepository.findAll())
        .thenReturn(Flux.empty());

    StepVerifier.create(defaultUserGateway.fetchAll())
        .verifyComplete();
  }
}