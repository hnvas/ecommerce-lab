package dev.hnvas.user.manager.infrastructure.persistence;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.*;
import dev.hnvas.user.manager.util.providers.UserProvider;
import org.junit.jupiter.api.Test;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserRecordTest {

    @Test
    void fromModel_shouldConvertUserToUserRecord() {
        UUID id = UUID.randomUUID();
        User user = UserProvider.randomUser(Identifier.of(id));

        UserRecord record = UserRecord.fromModel(user);

        assertEquals(user.id().value(), record.id().toString());
        assertEquals(user.authId(), record.authId());
        assertEquals(user.fullName(), record.fullName());
        assertEquals(user.email(), record.email());
        assertEquals(user.phone(), record.phone());
        assertEquals(user.roles(), record.roles());
        assertEquals(user.status(), record.status());
        assertEquals(user.addresses().size(), record.addresses().size());
        assertEquals(user.preferences().marketingOptIn(), record.marketingOptIn());
        assertEquals(user.preferences().notificationPreferences().email(), record.sendEmail());
        assertEquals(user.preferences().notificationPreferences().sms(), record.sendSms());
        assertEquals(user.preferences().notificationPreferences().push(), record.sendPush());
        assertEquals(user.createdAt(), record.createdAt());
        assertEquals(user.updatedAt(), record.updatedAt());
    }

    @Test
    void toModel_shouldConvertUserRecordToUser() {
        Identifier id = Identifier.unique();
        UserRecord record = UserRecord.fromModel(UserProvider.randomUser(id));

        User user = UserRecord.toModel(record, record.addresses());

        assertEquals(record.id().toString(), user.id().value());
        assertEquals(record.authId(), user.authId());
        assertEquals(record.fullName(), user.fullName());
        assertEquals(record.email(), user.email());
        assertEquals(record.phone(), user.phone());
        assertEquals(record.roles(), user.roles());
        assertEquals(record.status(), user.status());
        assertEquals(record.addresses().size(), user.addresses().size());
        assertEquals(record.marketingOptIn(), user.preferences().marketingOptIn());
        assertEquals(record.sendEmail(), user.preferences().notificationPreferences().email());
        assertEquals(record.sendSms(), user.preferences().notificationPreferences().sms());
        assertEquals(record.sendPush(), user.preferences().notificationPreferences().push());
        assertEquals(record.createdAt(), user.createdAt());
        assertEquals(record.updatedAt(), user.updatedAt());
    }
}