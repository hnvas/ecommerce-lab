# 📚 Supporting Document – Use Cases by User Role

This document complements the **Project Scope for `ecommerce-platform`**, presenting the platform’s main **use cases**, organized by defined **user roles**.

---

## 👤 ROLE: CUSTOMER

End-users of the platform, responsible for browsing, shopping, and managing their own orders.

### Use Cases:
- Register and update profile
- Add and edit shipping addresses
- Set default shipping address
- View profile and order data
- Browse product catalog
- Place orders (checkout)
- Cancel orders (if allowed)
- Track order delivery status
- Manage notification preferences
- Opt-in/out of marketing

---

## 👩‍💼 ROLE: ADMIN

Responsible for maintaining and supervising core services in the platform.

### Use Cases:
- Create, update, or delete products
- Manually manage inventory
- View and filter all users
- Assign or revoke user roles
- Activate/deactivate user accounts
- Access observability dashboards
- Monitor logs and metrics
- Manage notification templates and rules
- Simulate and audit business flows

---

## 👨‍🔧 ROLE: STAFF

Internal users with limited permissions to handle orders, support, and logistics.

### Use Cases:
- View customer orders
- Update order status (e.g., “packing”, “shipped”)
- Trigger manual notifications (e.g., delivery delays)
- Update payment status (e.g., payment received)
- Search for users and view profiles

---

## 🔐 ROLE: AUTH SERVER (external)

Responsible for user authentication via OAuth2.

### Use Cases:
- Register login sessions
- Issue JWT tokens with scopes/roles
- Validate credentials and refresh tokens
- Securely delegate identity to services

---

## 🎯 Final Notes

- Roles such as `SELLER` and `PARTNER` are **not part of the current model**, as this platform is **not a marketplace**.
- Permissions are based on **roles embedded in JWT tokens**, validated per service.
- Each service may emit Kafka events related to business actions such as `OrderCreated`, `UserProfileUpdated`, `ProductAddedToCatalog`, etc.