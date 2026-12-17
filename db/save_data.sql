INSERT INTO categorias (nombre, tarifa_diaria) VALUES
    ('Economico', 550.00),
    ('Sedan', 800.00),
    ('SUV', 1250.00);

INSERT INTO vehiculos (categoria_id, placa, marca, modelo, anio, pasajeros, estado_actual) VALUES
    -- Económicos
    ((SELECT id FROM categorias WHERE nombre = 'Economico'), 'ABC-101-A', 'Nissan', 'March', 2023, 5, 'DISPONIBLE'),
    ((SELECT id FROM categorias WHERE nombre = 'Economico'), 'ABC-102-A', 'Chevrolet', 'Aveo', 2024, 5, 'RENTADO'),
    ((SELECT id FROM categorias WHERE nombre = 'Economico'), 'ABC-103-A', 'Hyundai', 'Grand i10', 2022, 5, 'DISPONIBLE'),
    ((SELECT id FROM categorias WHERE nombre = 'Economico'), 'ABC-104-A', 'Kia', 'Picanto', 2023, 4, 'MANTENIMIENTO'),
    ((SELECT id FROM categorias WHERE nombre = 'Economico'), 'ABC-105-A', 'Suzuki', 'Swift', 2024, 5, 'DISPONIBLE'),
    ((SELECT id FROM categorias WHERE nombre = 'Economico'), 'ABC-106-A', 'Renault', 'Kwid', 2023, 4, 'DISPONIBLE'),
    ((SELECT id FROM categorias WHERE nombre = 'Economico'), 'ABC-107-A', 'Fiat', 'Mobi', 2022, 4, 'DISPONIBLE'),

    -- Sedanes
    ((SELECT id FROM categorias WHERE nombre = 'Sedan'), 'DEF-201-B', 'Nissan', 'Versa', 2024, 5, 'DISPONIBLE'),
    ((SELECT id FROM categorias WHERE nombre = 'Sedan'), 'DEF-202-B', 'Volkswagen', 'Jetta', 2023, 5, 'RENTADO'),
    ((SELECT id FROM categorias WHERE nombre = 'Sedan'), 'DEF-203-B', 'Toyota', 'Corolla', 2025, 5, 'RENTADO'),
    ((SELECT id FROM categorias WHERE nombre = 'Sedan'), 'DEF-204-B', 'Mazda', 'Mazda3', 2024, 5, 'DISPONIBLE'),
    ((SELECT id FROM categorias WHERE nombre = 'Sedan'), 'DEF-205-B', 'Honda', 'Civic', 2022, 5, 'MANTENIMIENTO'),
    ((SELECT id FROM categorias WHERE nombre = 'Sedan'), 'DEF-206-B', 'Kia', 'K3', 2025, 5, 'DISPONIBLE'),
    ((SELECT id FROM categorias WHERE nombre = 'Sedan'), 'DEF-207-B', 'Hyundai', 'Elantra', 2023, 5, 'DISPONIBLE'),

    -- SUVs 
    ((SELECT id FROM categorias WHERE nombre = 'SUV'), 'GHI-301-C', 'Toyota', 'RAV4', 2024, 5, 'DISPONIBLE'),
    ((SELECT id FROM categorias WHERE nombre = 'SUV'), 'GHI-302-C', 'Honda', 'CR-V', 2023, 5, 'RENTADO'),
    ((SELECT id FROM categorias WHERE nombre = 'SUV'), 'GHI-303-C', 'Mazda', 'CX-5', 2025, 5, 'RENTADO'),
    ((SELECT id FROM categorias WHERE nombre = 'SUV'), 'GHI-304-C', 'Volkswagen', 'Tiguan', 2022, 7, 'DISPONIBLE'),
    ((SELECT id FROM categorias WHERE nombre = 'SUV'), 'GHI-305-C', 'Nissan', 'X-Trail', 2024, 7, 'DISPONIBLE'),
    ((SELECT id FROM categorias WHERE nombre = 'SUV'), 'GHI-306-C', 'Hyundai', 'Tucson', 2023, 5, 'MANTENIMIENTO');

-- 3. Registro de 8 Clientes
INSERT INTO clientes (nombre_completo, direccion, fecha_nacimiento, telefono) VALUES
    ('Carlos Mendoza Ríos', 'Av. Insurgentes Sur 1420, CDMX', '1990-04-15', '5512345601'),
    ('Valeria Soto Ortega', 'Calle Morelos 45, Toluca, EdoMex', '1994-08-22', '7229876502'),
    ('Alejandro Ruiz Paredes', 'Av. Vallarta 2310, Guadalajara, Jal', '1985-11-03', '3314567803'),
    ('Fernanda Navarro Cruz', 'Calzada del Valle 302, Monterrey, NL', '1998-01-30', '8187654304'),
    ('Diego Herrera Gómez', 'Av. Juárez 1905, Puebla, Pue', '1992-06-18', '2223456705'),
    ('Sofía Ramírez Vázquez', 'Blvd. Bernardo Quintana 510, Querétaro', '1996-09-12', '4426543206'),
    ('Javier Morales Castillo', 'Paseo de la Reforma 400, CDMX', '1988-02-27', '5587651207'),
    ('Lucía Delgado Torres', 'Blvd. Adolfo López Mateos 812, León, Gto', '2000-12-05', '4772348908');

-- 4. Registro de 10 Rentas
INSERT INTO rentas (cliente_id, vehiculo_id, fecha_inicio, fecha_fin, tarifa_diaria, total, estado) VALUES
    -- Rentas FINALIZADAS
    (
        (SELECT id FROM clientes WHERE telefono = '5512345601'),
        (SELECT id FROM vehiculos WHERE placa = 'ABC-101-A'),
        '2026-11-05', '2026-11-08', 550.00, 1650.00, 'FINALIZADA'
    ),
    (
        (SELECT id FROM clientes WHERE telefono = '7229876502'),
        (SELECT id FROM vehiculos WHERE placa = 'DEF-201-B'),
        '2026-11-10', '2026-11-15', 800.00, 4000.00, 'FINALIZADA'
    ),
    (
        (SELECT id FROM clientes WHERE telefono = '3314567803'),
        (SELECT id FROM vehiculos WHERE placa = 'GHI-301-C'),
        '2026-11-20', '2026-11-24', 1250.00, 5000.00, 'FINALIZADA'
    ),

    -- Rentas ACTIVAS
    (
        (SELECT id FROM clientes WHERE telefono = '8187654304'),
        (SELECT id FROM vehiculos WHERE placa = 'ABC-102-A'),
        '2026-12-14', '2026-12-19', 550.00, 2750.00, 'ACTIVA'
    ),
    (
        (SELECT id FROM clientes WHERE telefono = '2223456705'),
        (SELECT id FROM vehiculos WHERE placa = 'DEF-202-B'),
        '2026-12-15', '2026-12-20', 800.00, 4000.00, 'ACTIVA'
    ),
    (
        (SELECT id FROM clientes WHERE telefono = '4426543206'),
        (SELECT id FROM vehiculos WHERE placa = 'GHI-302-C'),
        '2026-12-16', '2026-12-22', 1250.00, 7500.00, 'ACTIVA'
    ),
    (
        (SELECT id FROM clientes WHERE telefono = '5512345601'),
        (SELECT id FROM vehiculos WHERE placa = 'GHI-303-C'),
        '2026-12-24', '2026-12-30', 1250.00, 7500.00, 'ACTIVA'
    ),
    (
        (SELECT id FROM clientes WHERE telefono = '5587651207'),
        (SELECT id FROM vehiculos WHERE placa = 'DEF-203-B'),
        '2026-12-26', '2026-12-29', 800.00, 2400.00, 'ACTIVA'
    ),

    -- Rentas CANCELADAS
    (
        (SELECT id FROM clientes WHERE telefono = '4772348908'),
        (SELECT id FROM vehiculos WHERE placa = 'ABC-105-A'),
        '2026-12-16', '2026-12-20', 550.00, 2200.00, 'CANCELADA'
    ),
    (
        (SELECT id FROM clientes WHERE telefono = '7229876502'),
        (SELECT id FROM vehiculos WHERE placa = 'DEF-204-B'),
        '2026-12-18', '2026-12-21', 800.00, 2400.00, 'CANCELADA'
    );

INSERT INTO empleados (username, password, rol) VALUES
    ('paola', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'EMPLOYEE'),
    ('carlos.mendez', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'EMPLOYEE'),
    ('laura.gomez', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'EMPLOYEE'),
    ('roberto.sanchez', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'EMPLOYEE'),
    ('diana.torres', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'EMPLOYEE'),
    ('miguel.castro', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'EMPLOYEE');