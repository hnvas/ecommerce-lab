package dev.hnvas.user.manager.util.providers;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.Address;
import java.time.Instant;
import java.util.List;
import java.util.Random;
import org.testcontainers.shaded.org.apache.commons.lang3.RandomStringUtils;

public class AddressProvider {

  private final static Random random = new Random();

  public static List<Address> bulkAddresses(int size) {
    return random.ints(size, 1, Integer.MAX_VALUE)
        .mapToObj(i -> randomAddress())
        .toList();
  }

  public static Address randomAddress() {
    return Address.of(
        Identifier.unique(),
        RandomStringUtils.randomAlphabetic(5, 10),
        RandomStringUtils.randomAlphabetic(20, 50),
        String.valueOf((int) (random.nextInt() * 9999) + 1),
        RandomStringUtils.randomAlphanumeric(20),
        RandomStringUtils.randomAlphabetic(10, 30),
        RandomStringUtils.randomAlphabetic(10, 30),
        RandomStringUtils.randomAlphabetic(10, 30),
        RandomStringUtils.randomAlphabetic(10, 30),
        RandomStringUtils.randomAlphanumeric(10, 15),
        random.nextBoolean(),
        Instant.ofEpochMilli(random.nextLong()),
        Instant.ofEpochMilli(random.nextLong())
    );
  }

}
