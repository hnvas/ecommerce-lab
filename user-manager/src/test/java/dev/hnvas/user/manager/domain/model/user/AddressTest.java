package dev.hnvas.user.manager.domain.model.user;

import static org.junit.jupiter.api.Assertions.*;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.test.providers.AddressProvider;
import org.junit.jupiter.api.Test;

import java.time.Instant;

class AddressTest {

    @Test
    void of_shouldCreateAddressWithAllAttributes() {
        // Arrange
        Identifier id = Identifier.unique();
        String label = "Casa";
        String street = "Rua das Flores";
        String number = "123";
        String complement = "Apto 45";
        String neighborhood = "Centro";
        String city = "São Paulo";
        String state = "SP";
        String country = "Brasil";
        String postalCode = "01234-567";
        boolean isDefault = true;
        Instant timeStamp = Instant.now();

      // Act
        Address address = Address.of(id, label, street, number, complement, neighborhood,
                city, state, country, postalCode, isDefault, timeStamp, timeStamp);

        // Assert
        assertEquals(id, address.id());
        assertEquals(label, address.label());
        assertEquals(street, address.street());
        assertEquals(number, address.number());
        assertEquals(complement, address.complement());
        assertEquals(neighborhood, address.neighborhood());
        assertEquals(city, address.city());
        assertEquals(state, address.state());
        assertEquals(country, address.country());
        assertEquals(postalCode, address.postalCode());
        assertEquals(isDefault, address.isDefault());
        assertEquals(timeStamp, address.createdAt());
        assertEquals(timeStamp, address.updatedAt());
    }

    @Test
    void create_shouldCreateNewAddressWithDefaultValues() {
        // Arrange
        String label = "Trabalho";
        String street = "Av. Paulista";
        String number = "1000";
        String complement = "Sala 123";
        String neighborhood = "Bela Vista";
        String city = "São Paulo";
        String state = "SP";
        String country = "Brasil";
        String postalCode = "01310-100";
        boolean isDefault = false;

        // Act
        Address address = Address.create(label, street, number, complement, neighborhood,
                city, state, country, postalCode, isDefault);

        // Assert
        assertNotNull(address.id());
        assertEquals(label, address.label());
        assertEquals(street, address.street());
        assertEquals(number, address.number());
        assertEquals(complement, address.complement());
        assertEquals(neighborhood, address.neighborhood());
        assertEquals(city, address.city());
        assertEquals(state, address.state());
        assertEquals(country, address.country());
        assertEquals(postalCode, address.postalCode());
        assertEquals(isDefault, address.isDefault());
        assertNotNull(address.createdAt());
        assertNotNull(address.updatedAt());
        assertEquals(address.createdAt(), address.updatedAt());
    }

    @Test
    void update_shouldUpdateAddressFields() {
        // Arrange
        Address originalAddress = AddressProvider.randomAddress();
        String newLabel = "Novo Label";
        String newStreet = "Nova Rua";
        String newNumber = "999";
        String newComplement = "Novo Complemento";
        String newNeighborhood = "Novo Bairro";
        String newCity = "Nova Cidade";
        String newState = "NC";
        String newCountry = "Novo País";
        String newPostalCode = "99999-999";
        boolean newIsDefault = !originalAddress.isDefault();
        Instant beforeUpdate = Instant.now();

        // Act
        Address updatedAddress = originalAddress.update(newLabel, newStreet, newNumber,
                newComplement, newNeighborhood, newCity, newState, newCountry,
                newPostalCode, newIsDefault);

        // Assert
        assertEquals(originalAddress.id(), updatedAddress.id());
        assertEquals(newLabel, updatedAddress.label());
        assertEquals(newStreet, updatedAddress.street());
        assertEquals(newNumber, updatedAddress.number());
        assertEquals(newComplement, updatedAddress.complement());
        assertEquals(newNeighborhood, updatedAddress.neighborhood());
        assertEquals(newCity, updatedAddress.city());
        assertEquals(newState, updatedAddress.state());
        assertEquals(newCountry, updatedAddress.country());
        assertEquals(newPostalCode, updatedAddress.postalCode());
        assertEquals(newIsDefault, updatedAddress.isDefault());
        assertEquals(originalAddress.createdAt(), updatedAddress.createdAt());
        assertTrue(updatedAddress.updatedAt().isAfter(beforeUpdate) ||
                updatedAddress.updatedAt().equals(beforeUpdate));
    }

    @Test
    void equals_shouldReturnTrueForSameAddress() {
        // Arrange
        Address address1 = AddressProvider.randomAddress();
        Address address2 = Address.of(
            address1.id(), address1.label(), address1.street(), address1.number(),
            address1.complement(), address1.neighborhood(), address1.city(),
            address1.state(), address1.country(), address1.postalCode(),
            address1.isDefault(), address1.createdAt(), address1.updatedAt()
        );

        // Act & Assert
        assertEquals(address1, address2);
        assertEquals(address1.hashCode(), address2.hashCode());
    }

    @Test
    void equals_shouldReturnFalseForDifferentAddress() {
        // Arrange
        Address address1 = AddressProvider.randomAddress();
        Address address2 = AddressProvider.randomAddress();

        // Act & Assert
        assertNotEquals(address1, address2);
        assertNotEquals(address1.hashCode(), address2.hashCode());
    }
}