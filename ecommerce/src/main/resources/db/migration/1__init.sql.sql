-- =====================================================
-- USERS
-- =====================================================

CREATE TABLE users
(
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP
);

CREATE UNIQUE INDEX idx_users_email_unique
    ON users(email);

-- =====================================================
-- ROLES
-- =====================================================

CREATE TABLE roles
(
    id BIGSERIAL PRIMARY KEY,

    name VARCHAR(50) NOT NULL UNIQUE,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);



CREATE INDEX idx_roles_name
    ON roles(name);



-- =====================================================
-- USER ROLES
-- Relación muchos a muchos
-- =====================================================

CREATE TABLE user_roles
(
    user_id BIGINT NOT NULL,

    role_id BIGINT NOT NULL,


    PRIMARY KEY(user_id, role_id),


    CONSTRAINT fk_user_roles_user
        FOREIGN KEY(user_id)
            REFERENCES users(id)
            ON DELETE CASCADE,


    CONSTRAINT fk_user_roles_role
        FOREIGN KEY(role_id)
            REFERENCES roles(id)
            ON DELETE CASCADE
);



CREATE INDEX idx_user_roles_role
    ON user_roles(role_id);



-- =====================================================
-- CATEGORIES
-- =====================================================

CREATE TABLE categories
(
    id BIGSERIAL PRIMARY KEY,


    name VARCHAR(100) NOT NULL UNIQUE,


    description VARCHAR(500),


    active BOOLEAN NOT NULL DEFAULT TRUE,


    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,


    updated_at TIMESTAMP
);



CREATE INDEX idx_categories_name
    ON categories(name);



-- =====================================================
-- PRODUCTS
-- =====================================================

CREATE TABLE products
(
    id BIGSERIAL PRIMARY KEY,


    name VARCHAR(100) NOT NULL,


    description VARCHAR(500),


    category_id BIGINT NOT NULL,


    price NUMERIC(12,2) NOT NULL,


    stock INTEGER NOT NULL,


    active BOOLEAN NOT NULL DEFAULT TRUE,


    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,


    updated_at TIMESTAMP,



    CONSTRAINT fk_products_category
        FOREIGN KEY(category_id)
            REFERENCES categories(id)
);



CREATE INDEX idx_products_name
    ON products(name);



CREATE INDEX idx_products_category
    ON products(category_id);



CREATE INDEX idx_products_price
    ON products(price);



-- =====================================================
-- ADDRESSES
-- =====================================================

CREATE TABLE addresses
(
    id BIGSERIAL PRIMARY KEY,


    user_id BIGINT NOT NULL,


    street VARCHAR(200) NOT NULL,


    city VARCHAR(100) NOT NULL,


    state VARCHAR(100),


    country VARCHAR(100) NOT NULL,


    zip_code VARCHAR(20),


    main_address BOOLEAN NOT NULL DEFAULT FALSE,


    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,



    CONSTRAINT fk_addresses_user
        FOREIGN KEY(user_id)
            REFERENCES users(id)
            ON DELETE CASCADE
);



CREATE INDEX idx_addresses_user
    ON addresses(user_id);



-- =====================================================
-- ORDERS
-- =====================================================

CREATE TABLE orders
(
    id BIGSERIAL PRIMARY KEY,


    user_id BIGINT NOT NULL,


    status VARCHAR(30) NOT NULL,


    total_amount NUMERIC(12,2) NOT NULL,


    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,


    updated_at TIMESTAMP,



    CONSTRAINT fk_orders_user
        FOREIGN KEY(user_id)
            REFERENCES users(id)
);



CREATE INDEX idx_orders_user
    ON orders(user_id);



CREATE INDEX idx_orders_status
    ON orders(status);



-- =====================================================
-- ORDER ITEMS
-- =====================================================

CREATE TABLE order_items
(
    id BIGSERIAL PRIMARY KEY,


    order_id BIGINT NOT NULL,


    product_id BIGINT NOT NULL,


    quantity INTEGER NOT NULL,


    unit_price NUMERIC(12,2) NOT NULL,


    subtotal NUMERIC(12,2) NOT NULL,



    CONSTRAINT fk_order_items_order
        FOREIGN KEY(order_id)
            REFERENCES orders(id)
            ON DELETE CASCADE,


    CONSTRAINT fk_order_items_product
        FOREIGN KEY(product_id)
            REFERENCES products(id)
);



CREATE INDEX idx_order_items_order
    ON order_items(order_id);



CREATE INDEX idx_order_items_product
    ON order_items(product_id);



-- =====================================================
-- PAYMENTS
-- =====================================================

CREATE TABLE payments
(
    id BIGSERIAL PRIMARY KEY,


    order_id BIGINT NOT NULL,


    payment_method VARCHAR(50) NOT NULL,


    payment_status VARCHAR(50) NOT NULL,


    amount NUMERIC(12,2) NOT NULL,


    transaction_reference VARCHAR(150),


    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,



    CONSTRAINT fk_payments_order
        FOREIGN KEY(order_id)
            REFERENCES orders(id)
);



CREATE INDEX idx_payments_order
    ON payments(order_id);



CREATE INDEX idx_payments_status
    ON payments(payment_status);



-- =====================================================
-- PRODUCT INVENTORY HISTORY
-- =====================================================

CREATE TABLE inventory_movements
(
    id BIGSERIAL PRIMARY KEY,


    product_id BIGINT NOT NULL,


    movement_type VARCHAR(30) NOT NULL,


    quantity INTEGER NOT NULL,


    previous_stock INTEGER NOT NULL,


    new_stock INTEGER NOT NULL,


    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,



    CONSTRAINT fk_inventory_product
        FOREIGN KEY(product_id)
            REFERENCES products(id)
);



CREATE INDEX idx_inventory_product
    ON inventory_movements(product_id);
