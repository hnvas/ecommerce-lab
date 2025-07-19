package dev.hnvas.user.manager.domain.model.user;

import lombok.EqualsAndHashCode;

@EqualsAndHashCode
public class NotificationPreferences {

  private boolean email;
  private boolean sms;
  private boolean push;

  private NotificationPreferences(boolean email, boolean sms, boolean push) {
    this.email = email;
    this.sms = sms;
    this.push = push;
  }

  public static NotificationPreferences of(boolean email, boolean sms, boolean push) {
    return new NotificationPreferences(email, sms, push);
  }

  public NotificationPreferences update(boolean email, boolean sms, boolean push) {
    this.email = email;
    this.sms = sms;
    this.push = push;
    return this;
  }

  public boolean email() {
    return email;
  }

  public boolean sms() {
    return sms;
  }

  public boolean push() {
    return push;
  }
}
