-- USERS
INSERT INTO users
(
    first_name,
    last_name,
    email,
    password,
    active,
    role,
    created_at,
    updated_at
)
VALUES
    (
        'Admin',
        'User',
        'admin@test.com',
        '$2a$10$HASH_BCRYPT_REAL',
        true,
        'ADMIN',
        now(),
        now()
    );



INSERT INTO users
(
    first_name,
    last_name,
    email,
    password,
    created_at,
    updated_at
)

SELECT
    'Fabio',
    'Ortiz',
    'customer@test.com',
    '$2a$10$7EqJtq98hPqEX7fNZaFWoOQxYqj9K4s3f3k3Qh7QY4YV4s6X5mQmK',
    now(),
    now()


FROM roles r

WHERE r.name = 'CUSTOMER'

  AND NOT EXISTS
    (
        SELECT 1
        FROM users
        WHERE email='customer@test.com'
    );

-- ROLES

INSERT INTO roles (name)
SELECT 'ADMIN'
WHERE NOT EXISTS (
    SELECT 1 FROM roles WHERE name = 'ADMIN'
);

INSERT INTO roles (name)
SELECT 'CUSTOMER'
WHERE NOT EXISTS (
    SELECT 1 FROM roles WHERE name = 'CUSTOMER'
);


-- CATEGORIES

INSERT INTO categories (name, description, active, created_at, updated_at)
SELECT
    'Electronics',
    'Electronic products',
    true,
    now(),
    now()
WHERE NOT EXISTS (
    SELECT 1 FROM categories WHERE name = 'Electronics'
);


INSERT INTO categories (name, description, active, created_at, updated_at)
SELECT
    'Accessories',
    'Computer and phone accessories',
    true,
    now(),
    now()
WHERE NOT EXISTS (
    SELECT 1 FROM categories WHERE name = 'Accessories'
);


-- PRODUCTS

INSERT INTO products
(
    name,
    description,
    price,
    stock,
    active,
    category_id,
    created_at,
    updated_at
)

SELECT
    'Mechanical Keyboard',
    'RGB gaming keyboard',
    250000,
    10,
    true,
    c.id,
    now(),
    now()

FROM categories c

WHERE c.name='Electronics'

  AND NOT EXISTS
    (
        SELECT 1
        FROM products
        WHERE name='Mechanical Keyboard'
    );


INSERT INTO products
(
    name,
    description,
    price,
    stock,
    active,
    category_id,
    created_at,
    updated_at
)

SELECT
    'Wireless Mouse',
    'Bluetooth mouse',
    85000,
    20,
    true,
    c.id,
    now(),
    now()

FROM categories c

WHERE c.name='Accessories'

  AND NOT EXISTS
    (
        SELECT 1
        FROM products
        WHERE name='Wireless Mouse'
    );