-- Active: 1763380620621@@127.0.0.1@3306@Banque
CREATE DATABASE Banque;

USE Banque;

CREATE TABLE client(
    id_client INT AUTO_INCREMENT PRIMARY KEY,
    nom_client VARCHAR(50)
);

CREATE TABLE compte (
    id_compte INT AUTO_INCREMENT PRIMARY KEY,
    nom_compte VARCHAR(50),
    solde DOUBLE(20,2),
    id_proprio INT,
    CONSTRAINT fk_proprio FOREIGN KEY (id_proprio) REFERENCES client(id_client)
);

CREATE TABLE cheque (
    id_cheque INT AUTO_INCREMENT PRIMARY KEY,
    id_compte INT,
    dateValide DATE,
    CONSTRAINT fk_compte FOREIGN KEY (id_compte) REFERENCES compte(id_compte) 
);

CREATE TABLE mvtCompte(
    id_mvt INT AUTO_INCREMENT PRIMARY KEY,
    date_mvt DATE,
    id_compte INT,
    type ENUM('D','C') NOT NULL,
    montant DOUBLE(20,2),
    moyen VARCHAR(50),
    CONSTRAINT fk_ref_compte FOREIGN KEY (id_compte) REFERENCES compte(id_compte)
);

CREATE TABLE status(
    id INT,
    libelle VARCHAR(50)
);

CREATE TABLE chequeStatus (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_cheque INT,
    id_status INT,
    date_change DATE,
    porteur VARCHAR(50),
    CONSTRAINT fk_ref_cheque FOREIGN KEY (id_cheque) REFERENCES cheque(id_cheque)
);