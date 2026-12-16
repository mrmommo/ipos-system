-- =========================
-- ROLES
-- =========================

INSERT INTO roles(code, name)
SELECT 'ADMIN', 'Administrator'
WHERE NOT EXISTS (
    SELECT 1 FROM roles WHERE code = 'ADMIN'
);

INSERT INTO roles(code, name)
SELECT 'MANAGER', 'Manager'
WHERE NOT EXISTS (
    SELECT 1 FROM roles WHERE code = 'MANAGER'
);

INSERT INTO roles(code, name)
SELECT 'INVENTORY', 'Inventory Staff'
WHERE NOT EXISTS (
    SELECT 1 FROM roles WHERE code = 'INVENTORY'
);

INSERT INTO roles(code, name)
SELECT 'CASHIER', 'Cashier'
WHERE NOT EXISTS (
    SELECT 1 FROM roles WHERE code = 'CASHIER'
);


-- =========================
-- ADMIN USER
-- =========================

INSERT INTO users(
    username,
    password_hash,
    status
)
SELECT
    'admin',
    '$2a$10$ddimY9ONEd.MPIOZtj6tXezW00FpZD0jwPxijkiYWGjvMXK3H6YlG',
    1
WHERE NOT EXISTS (
    SELECT 1
    FROM users
    WHERE username = 'admin'
);


-- =========================
-- ADMIN ROLE MAPPING
-- =========================

INSERT INTO user_roles(user_id, role_id)
SELECT
    u.id,
    r.id
FROM users u
         JOIN roles r
              ON r.code = 'ADMIN'
WHERE u.username = 'admin'
  AND NOT EXISTS (
    SELECT 1
    FROM user_roles ur
    WHERE ur.user_id = u.id
      AND ur.role_id = r.id
);
