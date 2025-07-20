package dev.hnvas.user.manager.infrastructure.persistence;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.Address;
import dev.hnvas.user.manager.test.providers.AddressProvider;

class AddressRecordTest {

  @Test
  void fromModel_shouldConvertAddressToAddressRecord() {
    Identifier userId = Identifier.unique();
    Address address = AddressProvider.randomAddress();

    AddressRecord record = AddressRecord.fromModel(address, userId);

    assertNotNull(record.getId());
    assertEquals(address.id().value(), record.getId().toString());
    assertEquals(userId.value(), record.getUserId().toString());
    assertEquals(address.label(), record.getLabel());
    assertEquals(address.street(), record.getStreet());
    assertEquals(address.number(), record.getNumber());
    assertEquals(address.complement(), record.getComplement());
    assertEquals(address.neighborhood(), record.getNeighborhood());
    assertEquals(address.city(), record.getCity());
    assertEquals(address.state(), record.getState());
    assertEquals(address.country(), record.getCountry());
    assertEquals(address.postalCode(), record.getPostalCode());
    assertEquals(address.isDefault(), record.isDefault());
    assertEquals(address.createdAt(), record.getCreatedAt());
    assertEquals(address.updatedAt(), record.getUpdatedAt());
  }

  @Test
  void toModel_shouldConvertAddressRecordToAddress() {
    Identifier userId = Identifier.unique();
    Address address = AddressProvider.randomAddress();
    AddressRecord record = AddressRecord.fromModel(address, userId);

    Address result = record.toModel();

    assertNotNull(record.getId());
    assertEquals(record.getId().toString(), result.id().value());
    assertEquals(record.getLabel(), result.label());
    assertEquals(record.getStreet(), result.street());
    assertEquals(record.getNumber(), result.number());
    assertEquals(record.getComplement(), result.complement());
    assertEquals(record.getNeighborhood(), result.neighborhood());
    assertEquals(record.getCity(), result.city());
    assertEquals(record.getState(), result.state());
    assertEquals(record.getCountry(), result.country());
    assertEquals(record.getPostalCode(), result.postalCode());
    assertEquals(record.isDefault(), result.isDefault());
    assertEquals(record.getCreatedAt(), result.createdAt());
    assertEquals(record.getUpdatedAt(), result.updatedAt());
  }
}
