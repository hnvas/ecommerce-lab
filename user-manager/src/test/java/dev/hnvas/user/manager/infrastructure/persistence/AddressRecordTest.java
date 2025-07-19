package dev.hnvas.user.manager.infrastructure.persistence;

import dev.hnvas.user.manager.domain.model.user.Address;
import dev.hnvas.user.manager.util.providers.AddressProvider;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressRecordTest {

    @Test
    void fromModel_shouldConvertAddressToAddressRecord() {
        Address address = AddressProvider.randomAddress();

        AddressRecord record = AddressRecord.fromModel(address);

        assertEquals(address.id().value(), record.id().toString());
        assertEquals(address.label(), record.label());
        assertEquals(address.street(), record.street());
        assertEquals(address.number(), record.number());
        assertEquals(address.complement(), record.complement());
        assertEquals(address.neighborhood(), record.neighborhood());
        assertEquals(address.city(), record.city());
        assertEquals(address.state(), record.state());
        assertEquals(address.country(), record.country());
        assertEquals(address.postalCode(), record.postalCode());
        assertEquals(address.isDefault(), record.isDefault());
        assertEquals(address.createdAt(), record.createdAt());
        assertEquals(address.updatedAt(), record.updatedAt());
    }

    @Test
    void toModel_shouldConvertAddressRecordToAddress() {
        AddressRecord record = AddressRecord.fromModel(AddressProvider.randomAddress());

        Address result = AddressRecord.toModel(record);

        assertEquals(record.id().toString(), result.id().value());
        assertEquals(record.label(), result.label());
        assertEquals(record.street(), result.street());
        assertEquals(record.number(), result.number());
        assertEquals(record.complement(), result.complement());
        assertEquals(record.neighborhood(), result.neighborhood());
        assertEquals(record.city(), result.city());
        assertEquals(record.state(), result.state());
        assertEquals(record.country(), result.country());
        assertEquals(record.postalCode(), result.postalCode());
        assertEquals(record.isDefault(), result.isDefault());
        assertEquals(record.createdAt(), result.createdAt());
        assertEquals(record.updatedAt(), result.updatedAt());
    }
}