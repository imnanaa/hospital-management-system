CREATE DATABASE hospital_db;
GO

USE hospital_db;
GO

CREATE TABLE doctor (
                        id INT PRIMARY KEY IDENTITY(1,1),
                        name NVARCHAR(100) NOT NULL,
                        specialization NVARCHAR(100) NOT NULL
);

CREATE TABLE appointment (
                             id INT PRIMARY KEY IDENTITY(1,1),
                             patient_name NVARCHAR(100) NOT NULL,
                             appointment_time NVARCHAR(100) NOT NULL,
                             doctor_id INT NOT NULL,

                             CONSTRAINT FK_Appointment_Doctor
                                 FOREIGN KEY (doctor_id)
                                     REFERENCES doctor(id)
);
GO

INSERT INTO doctor(name, specialization)
VALUES
('Іван Петренко', 'Кардіолог'),
('Марія Коваль', 'Терапевт'),
('Олег Бондар', 'Хірург');
GO