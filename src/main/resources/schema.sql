CREATE TABLE IF NOT EXISTS product (
    id BIGINT PRIMARY KEY,
    title VARCHAR(255) ,
    description VARCHAR(255) ,
    category VARCHAR(255) ,
    discount_percentage numeric(19,2) ,
    rating  numeric(19,2),
    brand VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS sports (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    CONSTRAINT uk_sports_name UNIQUE (name)
);
