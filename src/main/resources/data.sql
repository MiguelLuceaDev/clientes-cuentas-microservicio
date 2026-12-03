-- 1. Insertar CLIENTES
INSERT INTO clientes (dni, nombre, apellido1, apellido2, fecha_nacimiento) VALUES ('11111111A', 'Juan', 'Pérez', 'López', '1959-09-12');
INSERT INTO clientes (dni, nombre, apellido1, apellido2, fecha_nacimiento) VALUES ('22222222B', 'Raúl', 'Canales', 'Rodríguez', '1985-03-01');
INSERT INTO clientes (dni, nombre, apellido1, apellido2, fecha_nacimiento) VALUES ('33333333C', 'Elena', 'Ruiz', 'Herrera', '2010-05-10');
INSERT INTO clientes (dni, nombre, apellido1, apellido2, fecha_nacimiento) VALUES ('44444444D', 'Raquel', 'Ruiz', 'Herrera', '2002-06-21');
INSERT INTO clientes (dni, nombre, apellido1, apellido2, fecha_nacimiento) VALUES ('55555555E', 'María', 'Sánchez', 'Torres', '1999-08-08');

-- 2. Insertar CUENTAS_BANCARIAS
INSERT INTO cuentas_bancarias (dni_cliente, tipo_cuenta, total) VALUES ('11111111A', 'PREMIUM', 150000);
INSERT INTO cuentas_bancarias (dni_cliente, tipo_cuenta, total) VALUES ('11111111A', 'NORMAL', 20000);
INSERT INTO cuentas_bancarias (dni_cliente, tipo_cuenta, total) VALUES ('22222222B', 'NORMAL', 50000);
INSERT INTO cuentas_bancarias (dni_cliente, tipo_cuenta, total) VALUES ('22222222B', 'JUNIOR', 300);
INSERT INTO cuentas_bancarias (dni_cliente, tipo_cuenta, total) VALUES ('33333333C', 'JUNIOR', 300);
INSERT INTO cuentas_bancarias (dni_cliente, tipo_cuenta, total) VALUES ('44444444D', 'NORMAL', 75000);
INSERT INTO cuentas_bancarias (dni_cliente, tipo_cuenta, total) VALUES ('55555555E', 'PREMIUM', 120000);
