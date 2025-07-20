package dev.hnvas.user.manager.infrastructure.persistence;

import java.time.Instant;
import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Table;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.Address;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Table(name = "addresses")
@AllArgsConstructor
@Getter
public final class AddressRecord implements Persistable<UUID> {
  @Id private UUID id;
  private UUID userId;
  private String label;
  private String number;
  private String complement;
  private String neighborhood;
  private String street;
  private String city;
  private String state;
  private String country;
  private String postalCode;
  private boolean isDefault;
  private Instant createdAt;
  private Instant updatedAt;

  public static AddressRecord fromModel(Address address, Identifier userId) {
    return new AddressRecord(
        UUID.fromString(address.id().value()),
        UUID.fromString(userId.value()),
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

  public Address toModel() {
    return Address.of(
        Identifier.of(id),
        label,
        street,
        number,
        complement,
        neighborhood,
        city,
        state,
        country,
        postalCode,
        isDefault,
        createdAt,
        updatedAt);
  }

  @Override
  public boolean isNew() {
    return createdAt.compareTo(updatedAt) == 0;
  }
}
