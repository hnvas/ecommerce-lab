package dev.hnvas.user.manager.infrastructure.persistence.repository;

import java.util.UUID;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import dev.hnvas.user.manager.infrastructure.persistence.AddressRecord;
import reactor.core.publisher.Flux;

public interface AddressRepository extends ReactiveCrudRepository<AddressRecord, UUID> {

  Flux<AddressRecord> findAllByUserId(UUID uuid);
}
