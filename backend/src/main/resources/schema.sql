CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) UNIQUE,
    hash_password VARCHAR(100) NOT NULL,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    role VARCHAR(100) NOT NULL DEFAULT 'USER' CHECK(role IN ('ADMIN', 'USER', 'SELLER'))
);

CREATE TABLE IF NOT EXISTS categories (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE IF NOT EXISTS products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    artist VARCHAR(255),
    price DECIMAL(20, 2) NOT NULL CHECK (price >= 0),
    description TEXT,
    stock INTEGER NOT NULL CHECK (stock >= 0),
    category_id BIGINT NOT NULL,
    image_url VARCHAR(500),
    active BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (category_id) references categories(id)
);

CREATE TABLE IF NOT EXISTS carts (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT UNIQUE,

    FOREIGN KEY (user_id) references users(id)
);

CREATE TABLE IF NOT EXISTS cartitems (
    cart_id BIGINT,
    product_id BIGINT,
    pieces INTEGER CHECK (pieces > 0),

    PRIMARY KEY (cart_id, product_id),
    FOREIGN KEY (cart_id) references carts(id),
    FOREIGN KEY (product_id) references products(id)
);

CREATE TABLE IF NOT EXISTS orders (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT UNIQUE,
    total_price DECIMAL(20, 2) CHECK (total_price > 0),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    note TEXT,

    FOREIGN KEY (user_id) references users(id)
);

CREATE TABLE IF NOT EXISTS orderitems (
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    pieces INTEGER CHECK (pieces > 0),
    price DECIMAL(20, 2) NOT NULL CHECK (price >= 0),

    PRIMARY KEY (order_id, product_id)
)



