CREATE TABLE product (
    id         bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    sku        text           NOT NULL UNIQUE,
    name       text           NOT NULL,
    unit_price numeric(12, 2) NOT NULL,
    active     boolean        NOT NULL DEFAULT true
);
