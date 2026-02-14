DROP DATABASE IF EXISTS BD_ClinicaVida;
CREATE DATABASE BD_ClinicaVida;
USE BD_ClinicaVida;

CREATE TABLE paciente (
    id_paciente INT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    dni CHAR(8) NOT NULL,
    telefono VARCHAR(15)
);

CREATE TABLE medico (
    id_medico INT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    especialidad VARCHAR(50) NOT NULL
);

CREATE TABLE cita (
    id_cita INT AUTO_INCREMENT PRIMARY KEY,
    id_paciente INT,
    id_medico INT,
    fecha DATE NOT NULL,
    costo DECIMAL(10,2),
    FOREIGN KEY (id_paciente) REFERENCES paciente(id_paciente),
    FOREIGN KEY (id_medico) REFERENCES medico(id_medico)
);

-- Registros de prueba
INSERT INTO paciente VALUES (1, 'Victor Perez', '77778888', '999888777');
INSERT INTO medico VALUES (1, 'Dr. House', 'Diagnostico');
INSERT INTO cita VALUES (1, 1, 1, '2026-02-15', 150.00);