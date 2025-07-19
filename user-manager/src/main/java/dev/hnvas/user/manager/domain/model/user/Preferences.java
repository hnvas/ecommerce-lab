package dev.hnvas.user.manager.domain.model.user;

import lombok.EqualsAndHashCode;

@EqualsAndHashCode
public class Preferences {

  private boolean marketingOptIn;
  private NotificationPreferences notificationPreferences;

  private Preferences(boolean marketingOptIn, NotificationPreferences notificationPreferences) {
    this.marketingOptIn = marketingOptIn;
    this.notificationPreferences = notificationPreferences;
  }

  public static Preferences of(
      boolean marketingOptIn, NotificationPreferences notificationPreferences) {
    return new Preferences(marketingOptIn, notificationPreferences);
  }

  public Preferences update(
      boolean marketingOptIn, NotificationPreferences notificationPreferences) {
    this.marketingOptIn = marketingOptIn;
    this.notificationPreferences = notificationPreferences;
    return this;
  }

  public boolean marketingOptIn() {
    return marketingOptIn;
  }

  public NotificationPreferences notificationPreferences() {
    return notificationPreferences;
  }
}
