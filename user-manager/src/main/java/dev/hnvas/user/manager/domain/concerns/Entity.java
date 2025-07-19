package dev.hnvas.user.manager.domain.concerns;

import java.util.Objects;

public abstract class Entity {

  protected final Identifier id;

  protected Entity(final Identifier id) {
    Objects.requireNonNull(id, "'id' should not be null");
    this.id = id;
  }

  public Identifier id() {
    return id;
  }

  @Override
  public boolean equals(final Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    final Entity entity = (Entity) o;
    return id().equals(entity.id());
  }

  @Override
  public int hashCode() {
    return Objects.hash(id());
  }
}
