package dev.hnvas.user.manager.infrastructure.persistence.repository;

import java.util.UUID;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import dev.hnvas.user.manager.infrastructure.persistence.UserRecord;

public interface UserRepository extends ReactiveCrudRepository<UserRecord, UUID> {}
