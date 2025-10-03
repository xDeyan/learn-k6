CREATE TABLE customer (
    id         BIGINT PRIMARY KEY NOT NULL,
    first_name TEXT               NOT NULL,
    last_name  TEXT               NOT NULL
);

CREATE SEQUENCE IF NOT EXISTS customer_seq START WITH 1 INCREMENT BY 50;
