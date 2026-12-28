-- ===========================
-- USERS
-- ===========================

INSERT INTO users
(
    first_name,
    last_name,
    email,
    password,
    active,
    created_at,
    updated_at,
    role
)
VALUES
    (
        'Fabio',
        'Ortiz',
        'fabio@test.com',
        '$2a$10$4cOvF/arSzzxbfXW8IY/jOE4Iwysdv1qEXlf5MkCBSFltjs4N7HyO',
        true,
        now(),
        now(),
        'ADMIN'
    )
ON CONFLICT (email) DO NOTHING;


INSERT INTO users
(
    first_name,
    last_name,
    email,
    password,
    active,
    created_at,
    updated_at,
    role
)
VALUES
    (
        'Nicolle',
        'Ortiz',
        'nicolle@test.com',
        '$2a$10$6Ew/VuUBSUGXOBrwg8R7GeryvcN5Bqqs6ZKLjaGoyXOLv37C7yIrK',
        true,
        now(),
        now(),
        'CUSTOMER'
    )
ON CONFLICT (email) DO NOTHING;

