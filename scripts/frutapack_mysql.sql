-- =====================================================================
-- Frutapack - Base de datos relacional normalizada 3FN (MySQL 8)
-- =====================================================================

DROP DATABASE IF EXISTS frutapack;
CREATE DATABASE frutapack CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE frutapack;

CREATE TABLE tipo_fruta (
                            id_tipo      INT          NOT NULL,
                            nombre_tipo  VARCHAR(30)  NOT NULL,
                            CONSTRAINT pk_tipo_fruta PRIMARY KEY (id_tipo),
                            CONSTRAINT uq_tipo_fruta_nombre UNIQUE (nombre_tipo)
);

CREATE TABLE agricultor (
                            id_agricultor INT          NOT NULL AUTO_INCREMENT,
                            rut           VARCHAR(12)  NOT NULL,
                            nombre        VARCHAR(100) NOT NULL,
                            comuna        VARCHAR(60)  NOT NULL,
                            telefono      VARCHAR(9)   NOT NULL,
                            CONSTRAINT pk_agricultor PRIMARY KEY (id_agricultor),
                            CONSTRAINT uq_agricultor_rut UNIQUE (rut)
);

CREATE TABLE lote_fruta (
                            codigo_lote       VARCHAR(10)   NOT NULL,
                            fecha_ingreso     DATE          NOT NULL,
                            id_tipo           INT           NOT NULL,
                            id_agricultor     INT           NOT NULL,
                            peso_kg           DECIMAL(10,2) NOT NULL,
                            calibre           VARCHAR(5)    NOT NULL,
                            estado            VARCHAR(20)   NOT NULL,
                            certificado_sag   BOOLEAN       NOT NULL,
                            variedad_manzana  VARCHAR(40)   NULL,
                            encerado_manzana  BOOLEAN       NULL,
                            firmeza_pera      DECIMAL(5,2)  NULL,
                            atmosfera_pera    BOOLEAN       NULL,
                            brix_cereza       DECIMAL(5,2)  NULL,
                            embalaje_cereza   VARCHAR(20)   NULL,
                            CONSTRAINT pk_lote_fruta PRIMARY KEY (codigo_lote),
                            CONSTRAINT fk_lote_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_fruta (id_tipo),
                            CONSTRAINT fk_lote_agricultor FOREIGN KEY (id_agricultor) REFERENCES agricultor (id_agricultor),
                            CONSTRAINT ck_lote_peso CHECK (peso_kg BETWEEN 50 AND 25000),
                            CONSTRAINT ck_lote_calibre CHECK (calibre IN ('XL', 'L', 'M'))
);

CREATE TABLE empleado (
                          id_empleado INT          NOT NULL AUTO_INCREMENT,
                          rut         VARCHAR(12)  NOT NULL,
                          nombre      VARCHAR(100) NOT NULL,
                          cargo       VARCHAR(30)  NOT NULL,
                          CONSTRAINT pk_empleado PRIMARY KEY (id_empleado),
                          CONSTRAINT uq_empleado_rut UNIQUE (rut),
                          CONSTRAINT ck_empleado_cargo CHECK (cargo IN ('Jefe de Packing', 'Operario'))
);

-- =====================================================================
-- Datos iniciales
-- =====================================================================

INSERT INTO tipo_fruta (id_tipo, nombre_tipo) VALUES
                                                  (1, 'Manzana'),
                                                  (2, 'Pera'),
                                                  (3, 'Cereza');

INSERT INTO agricultor (rut, nombre, comuna, telefono) VALUES
                                                           ('76123456-7', 'Agrícola Valle del Maipo Ltda.', 'Buin', '987654321'),
                                                           ('15432987-K', 'Huerto Santa Rosa', 'Curicó', '976543210'),
                                                           ('77889900-2', 'Exportadora Los Andes SpA', 'Rancagua', '965432198');

INSERT INTO lote_fruta (codigo_lote, fecha_ingreso, id_tipo, id_agricultor, peso_kg, calibre, estado, certificado_sag, variedad_manzana, encerado_manzana)
VALUES ('FP-001', '2026-12-10', 1, 1, 4500.00, 'XL', 'RECEPCIONADO', TRUE, 'Pink Lady', TRUE);

INSERT INTO lote_fruta (codigo_lote, fecha_ingreso, id_tipo, id_agricultor, peso_kg, calibre, estado, certificado_sag, firmeza_pera, atmosfera_pera)
VALUES ('FP-002', '2026-12-12', 2, 2, 3200.00, 'L', 'EN_PACKING', TRUE, 14.50, TRUE);

INSERT INTO lote_fruta (codigo_lote, fecha_ingreso, id_tipo, id_agricultor, peso_kg, calibre, estado, certificado_sag, brix_cereza, embalaje_cereza)
VALUES ('FP-003', '2026-12-14', 3, 3, 1850.00, 'XL', 'FRIGORIFICO', TRUE, 19.20, 'Aéreo');

INSERT INTO empleado (rut, nombre, cargo) VALUES
                                              ('18456789-2', 'Raúl Soto', 'Jefe de Packing'),
                                              ('19876543-1', 'Camila Rojas', 'Operario'),
                                              ('20111222-3', 'Matías Silva', 'Operario');