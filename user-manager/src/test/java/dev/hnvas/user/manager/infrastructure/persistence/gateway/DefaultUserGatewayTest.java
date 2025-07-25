package dev.hnvas.user.manager.infrastructure.persistence.gateway;

import static dev.hnvas.user.manager.domain.model.user.UserStatus.INACTIVE;

import dev.hnvas.user.manager.domain.model.user.UserStatus;
import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.Address;
import dev.hnvas.user.manager.domain.model.user.User;
import dev.hnvas.user.manager.domain.model.user.UserNotFoundException;
import dev.hnvas.user.manager.infrastructure.persistence.AddressRecord;
import dev.hnvas.user.manager.infrastructure.persistence.UserRecord;
import dev.hnvas.user.manager.infrastructure.persistence.repository.AddressRepository;
import dev.hnvas.user.manager.infrastructure.persistence.repository.UserRepository;
import dev.hnvas.user.manager.test.IntegrationTest;
import dev.hnvas.user.manager.test.providers.AddressProvider;
import dev.hnvas.user.manager.test.providers.UserProvider;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

class DefaultUserGatewayTest extends IntegrationTest {

  @Autowired private AddressRepository addressRepository;

  @Autowired private UserRepository userRepository;

  @Autowired private DefaultUserGateway defaultUserGateway;

  @Test
  void create_shouldPersistAndReturnUser() {
    Identifier id = Identifier.unique();
    User user = UserProvider.randomUser(id);

    StepVerifier.create(defaultUserGateway.save(user))
        .expectNextMatches(
            u ->
                u.id().value().equals(user.id().value())
                    && CollectionUtils.isEqualCollection(u.addresses(), user.addresses()))
        .verifyComplete();
  }

  @Test
  void findById_shouldReturnUserWhenExists() {
    Identifier id = Identifier.unique();
    User user = UserProvider.randomUser(id);
    UserRecord record = UserRecord.fromModel(user);
    List<Address> addressList = AddressProvider.bulkAddresses(2);
    Flux<AddressRecord> addresses =
        Flux.fromIterable(addressList).map(a -> AddressRecord.fromModel(a, id));
    Mono<Void> setup =
        Mono.when(userRepository.save(record).then(addressRepository.saveAll(addresses).then()));

    StepVerifier.create(setup.then(defaultUserGateway.findById(id)))
        .expectNextMatches(
            opt ->
                opt.isPresent()
                    && opt.get().id().value().equals(id.value())
                    && opt.get().addresses().size() == addressList.size())
        .verifyComplete();
  }

  @Test
  void findById_shouldErrorWhenUserNotFound() {
    Identifier id = Identifier.unique();

    StepVerifier.create(defaultUserGateway.findById(id))
        .expectErrorMatches(
            e -> e instanceof UserNotFoundException && e.getMessage().contains(id.value()))
        .verify();
  }

  @Test
  void update_shouldPersistAndReturnUpdatedUser() {
    Identifier id = Identifier.unique();
    User user = UserProvider.randomUser(id);
    UserRecord record = UserRecord.fromModel(user);
    Mono<UserRecord> setupUser = userRepository.save(record);

    user.withStatus(UserStatus.INACTIVE);

    StepVerifier.create(setupUser.then(defaultUserGateway.save(user)))
        .expectNextMatches(u -> u.id().value().equals(user.id().value()) && u.status().is(INACTIVE))
        .verifyComplete();
  }

  @Test
  void update_shouldErrorWhenRepositoryFails() {
    Identifier id = Identifier.unique();
    User user = UserProvider.randomUser(id);

    user.withStatus(UserStatus.INACTIVE);

    StepVerifier.create(defaultUserGateway.save(user))
        .expectErrorMatches(e -> e instanceof DataAccessException)
        .verify();
  }

  @Test
  void fetchAll_shouldReturnAllUsers() {
    List<Address> addressList1 = AddressProvider.bulkAddresses(2);
    User user1 = UserProvider.randomUser(Identifier.unique());
    User user2 = UserProvider.randomUser(Identifier.unique());

    Flux<AddressRecord> addresses1 =
        Flux.fromIterable(addressList1)
            .map(a -> AddressRecord.fromModel(a, user1.id()))
            .flatMap(addressRepository::save);

    Flux<UserRecord> userSetup =
        Flux.just(user1, user2).map(UserRecord::fromModel).flatMap(userRepository::save);

    Mono<Void> setup = Mono.when(userSetup.then(), addresses1.then());

    StepVerifier.create(setup.thenMany(defaultUserGateway.fetchAll()).collectList())
        .assertNext(
            fetchedUsers -> {
              List<Identifier> expectedIds = List.of(user1.id(), user2.id());
              List<Identifier> actualIds = fetchedUsers.stream().map(User::id).toList();
              List<Address> actualAddresses =
                  fetchedUsers.stream().flatMap(u -> u.addresses().stream()).toList();
              assert actualIds.containsAll(expectedIds) && expectedIds.containsAll(actualIds);
              assert actualAddresses.size() == addressList1.size();
            })
        .verifyComplete();
  }

  @Test
  void fetchAll_shouldReturnEmptyWhenNoUsers() {
    StepVerifier.create(defaultUserGateway.fetchAll()).verifyComplete();
  }
}
