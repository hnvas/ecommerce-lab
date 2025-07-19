package dev.hnvas.user.manager.domain.concerns;

public abstract class AggregateRoot extends Entity {

  protected AggregateRoot(Identifier id) {
    super(id);
  }
}
