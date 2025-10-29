CREATE TABLE cliente (
    id BIGINT PRIMARY KEY,
    razon_social VARCHAR(200) NOT NULL,
    rfc VARCHAR(20),
    email VARCHAR(120) NOT NULL,
    telefono VARCHAR(40)
);

CREATE TABLE producto (
    id BIGINT PRIMARY KEY,
    codigo VARCHAR(40) NOT NULL UNIQUE,
    descripcion VARCHAR(300) NOT NULL,
    precio_hora DECIMAL(12,2) NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE reserva (
    id BIGINT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    producto_id BIGINT NOT NULL,
    horas NUMERIC(6,2) NOT NULL,
    fecha_reserva TIMESTAMP NOT NULL,
    CONSTRAINT fk_reserva_cliente FOREIGN KEY (cliente_id) REFERENCES cliente(id),
    CONSTRAINT fk_reserva_producto FOREIGN KEY (producto_id) REFERENCES producto(id)
);

CREATE TABLE factura (
    id BIGINT PRIMARY KEY,
    reserva_id BIGINT NOT NULL UNIQUE,
    subtotal DECIMAL(12,2) NOT NULL,
    iva DECIMAL(12,2) NOT NULL,
    total DECIMAL(12,2) NOT NULL,
    fecha_emision TIMESTAMP NOT NULL,
    CONSTRAINT fk_factura_reserva FOREIGN KEY (reserva_id) REFERENCES reserva(id)
);