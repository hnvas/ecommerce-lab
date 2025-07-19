package dev.hnvas.user.manager.infrastructure.persistence;

import java.time.Instant;
import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.Address;

@Table(name = "addresses")
public record AddressRecord(
    @Id UUID id,
    String label,
    String street,
    String number,
    String complement,
    String neighborhood,
    String city,
    String state,
    String country,
    String postalCode,
    boolean isDefault,
    Instant createdAt,
    Instant updatedAt) {

  public static AddressRecord fromModel(Address address) {
    return new AddressRecord(
        UUID.fromString(address.id().value()),
        address.label(),
        address.street(),
        address.number(),
        address.complement(),
        address.neighborhood(),
        address.city(),
        address.state(),
        address.country(),
        address.postalCode(),
        address.isDefault(),
        address.createdAt(),
        address.updatedAt());
  }

  public static Address toModel(AddressRecord record) {
    return Address.of(
        Identifier.of(record.id),
        record.label(),
        record.street(),
        record.number(),
        record.complement(),
        record.neighborhood(),
        record.city(),
        record.state(),
        record.country(),
        record.postalCode(),
        record.isDefault(),
        record.createdAt(),
        record.updatedAt());
  }
}
