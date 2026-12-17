CREATE TABLE empleados (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(20) NOT NULL DEFAULT 'EMPLOYEE',
    CONSTRAINT chk_rol_empleado CHECK (rol = 'EMPLOYEE')
);

CREATE TABLE categorias (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE,
    tarifa_diaria DECIMAL(10, 2) NOT NULL
);

CREATE TABLE vehiculos (
    id BIGSERIAL PRIMARY KEY,
    categoria_id BIGINT NOT NULL,
    placa VARCHAR(10) NOT NULL UNIQUE,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    anio SMALLINT NOT NULL,
    pasajeros SMALLINT NOT NULL DEFAULT 4,
    estado_actual VARCHAR(20) NOT NULL DEFAULT 'DISPONIBLE',
    CONSTRAINT chk_estado CHECK (estado_actual IN ('DISPONIBLE', 'RENTADO', 'MANTENIMIENTO')),
    CONSTRAINT fk_categoria_vehiculo FOREIGN KEY (categoria_id) REFERENCES categorias(id)
    
);

CREATE TABLE clientes (
    id BIGSERIAL PRIMARY KEY,
    nombre_completo VARCHAR(100) NOT NULL,
    direccion VARCHAR(100) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    telefono VARCHAR(15) NOT NULL
);

CREATE TABLE rentas (
    id BIGSERIAL PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    vehiculo_id BIGINT NOT NULL,
    fecha_creacion TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE NOT NULL,
    tarifa_diaria DECIMAL(10, 2) NOT NULL,
    total DECIMAL(10, 2) NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'ACTIVA',
    CONSTRAINT chk_fecha CHECK (fecha_fin >= fecha_inicio),
    CONSTRAINT fk_cliente FOREIGN KEY (cliente_id) REFERENCES clientes(id),
    CONSTRAINT fk_vehiculo FOREIGN KEY (vehiculo_id) REFERENCES vehiculos(id),
    CONSTRAINT chk_total CHECK (total >= 0),
    CONSTRAINT chk_tarifa CHECK (tarifa_diaria >= 0),
    CONSTRAINT chk_estado_renta CHECK (estado IN ('ACTIVA', 'FINALIZADA', 'CANCELADA'))
);

--Hago una creacion de indices para mejorar el rendimiento de las consultas en las tablas vehiculos y rentas
CREATE INDEX idx_vehiculos_categoria_id ON vehiculos(categoria_id);
CREATE INDEX idx_rentas_cliente_id ON rentas(cliente_id);
CREATE INDEX idx_rentas_vehiculo_fechas ON rentas(vehiculo_id, fecha_inicio, fecha_fin);