package dev.hnvas.user.manager.domain.model.user;

import java.time.Instant;

import dev.hnvas.user.manager.domain.concerns.Entity;
import dev.hnvas.user.manager.domain.concerns.Identifier;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
public class Address extends Entity {

  private String label;
  private String street;
  private String number;
  private String complement;
  private String neighborhood;
  private String city;
  private String state;
  private String country;
  private String postalCode;
  private boolean isDefault;
  private final Instant createdAt;
  private Instant updatedAt;

  private Address(
      Identifier id,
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
    super(id);
    this.label = label;
    this.street = street;
    this.number = number;
    this.complement = complement;
    this.neighborhood = neighborhood;
    this.city = city;
    this.state = state;
    this.country = country;
    this.postalCode = postalCode;
    this.isDefault = isDefault;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public static Address create(
      String label,
      String street,
      String number,
      String complement,
      String neighborhood,
      String city,
      String state,
      String country,
      String postalCode,
      boolean isDefault) {
    Instant now = Instant.now();
    return new Address(
        Identifier.unique(),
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
        now,
        now);
  }

  public static Address of(
      Identifier id,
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
    return new Address(
        id,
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

  public Address update(
      String label,
      String street,
      String number,
      String complement,
      String neighborhood,
      String city,
      String state,
      String country,
      String postalCode,
      boolean isDefault) {
    this.label = label;
    this.street = street;
    this.number = number;
    this.complement = complement;
    this.neighborhood = neighborhood;
    this.city = city;
    this.state = state;
    this.country = country;
    this.postalCode = postalCode;
    this.isDefault = isDefault;
    this.updatedAt = Instant.now();
    return this;
  }

  public String label() {
    return label;
  }

  public String street() {
    return street;
  }

  public String number() {
    return number;
  }

  public String complement() {
    return complement;
  }

  public String neighborhood() {
    return neighborhood;
  }

  public String city() {
    return city;
  }

  public String state() {
    return state;
  }

  public String country() {
    return country;
  }

  public String postalCode() {
    return postalCode;
  }

  public boolean isDefault() {
    return isDefault;
  }

  public Instant createdAt() {
    return createdAt;
  }

  public Instant updatedAt() {
    return updatedAt;
  }
}
