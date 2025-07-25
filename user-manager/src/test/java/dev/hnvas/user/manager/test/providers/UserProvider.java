package dev.hnvas.user.manager.test.providers;

import static dev.hnvas.user.manager.domain.model.user.UserStatus.ACTIVE;
import static dev.hnvas.user.manager.domain.model.user.UserStatus.INACTIVE;
import static java.util.stream.Collectors.toSet;

import java.time.Instant;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.stream.IntStream;

import org.testcontainers.shaded.org.apache.commons.lang3.RandomStringUtils;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.NotificationPreferences;
import dev.hnvas.user.manager.domain.model.user.Preferences;
import dev.hnvas.user.manager.domain.model.user.Role;
import dev.hnvas.user.manager.domain.model.user.User;
import dev.hnvas.user.manager.domain.model.user.UserStatus;

public final class UserProvider {

  private static final Random random = new Random();

  public static User randomUser(Identifier id) {
    Instant now = Instant.now();
    return User.of(
        id,
        UUID.randomUUID().toString(),
        RandomStringUtils.randomAlphabetic(50),
        RandomStringUtils.randomAlphabetic(100),
        RandomStringUtils.randomAlphabetic(20),
        randomRoles(random.nextInt(1, Role.values().length)),
        randomUserStatus(),
        AddressProvider.bulkAddresses(random.nextInt(5)),
        randomPreferences(),
        now,
        now);
  }

  public static Preferences randomPreferences() {
    return Preferences.of(
        random.nextBoolean(),
        NotificationPreferences.of(
            random.nextBoolean(), random.nextBoolean(), random.nextBoolean()));
  }

  public static UserStatus randomUserStatus() {
    return List.of(ACTIVE, INACTIVE).get(random.nextInt(0, 2));
  }

  public static Set<Role> randomRoles(Integer size) {
    return IntStream.of(size)
        .mapToObj(i -> Role.values()[random.nextInt(Role.values().length)])
        .collect(toSet());
  }
}
