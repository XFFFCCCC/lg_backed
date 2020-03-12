CREATE DATABASE IF NOT EXISTS `lg_hospital`;

CREATE USER IF NOT EXISTS 'lg_hospital'@'%' identified BY 'asd.asd';

GRANT ALL ON lg_hospital.* TO 'lg_hospital'@'%';