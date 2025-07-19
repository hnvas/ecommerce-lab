package dev.hnvas.user.manager.util.providers;

import static java.util.stream.Collectors.toSet;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.NotificationPreferences;
import dev.hnvas.user.manager.domain.model.user.Preferences;
import dev.hnvas.user.manager.domain.model.user.Role;
import dev.hnvas.user.manager.domain.model.user.User;
import dev.hnvas.user.manager.domain.model.user.UserStatus;
import java.time.Instant;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.stream.IntStream;
import org.testcontainers.shaded.org.apache.commons.lang3.RandomStringUtils;

public final class UserProvider {

  private final static Random random = new Random();

  public static User randomUser(Identifier id) {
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
        Instant.ofEpochMilli(random.nextLong()),
        Instant.ofEpochMilli(random.nextLong())
    );
  }

  public static Preferences randomPreferences() {
    return Preferences.of(
        random.nextBoolean(),
        NotificationPreferences.of(
            random.nextBoolean(),
            random.nextBoolean(),
            random.nextBoolean()
        )
    );
  }

  public static UserStatus randomUserStatus() {
    return UserStatus.values()[random.nextInt(UserStatus.values().length)];
  }

  public static Set<Role> randomRoles(Integer size) {
    return IntStream.of(size).mapToObj(i -> Role.values()[random.nextInt(Role.values().length)])
        .collect(toSet());
  }
}
