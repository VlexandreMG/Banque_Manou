INSERT INTO client (nom_client) VALUES
('Alice Dupont'),
('Mohamed Karim'),
('Sarah Ben Ali'),
('Jean Martin'),
('Laura Rossi');

INSERT INTO compte (nom_compte, solde, id_proprio) VALUES
('Compte Courant Alice', 4500.75, 1),
('Compte Epargne Alice', 12000.00, 1),
('Compte Courant Mohamed', 870.20, 2),
('Compte Courant Sarah', 3250.00, 3),
('Compte Courant Jean', 1590.50, 4),
('Compte Courant Laura', 980.00, 5);

INSERT INTO cheque (id_compte, dateValide) VALUES
(1, '2025-12-31'),
(1, '2026-03-15'),
(3, '2025-11-20'),
(4, '2025-10-10'),
(6, '2026-01-05');

INSERT INTO mvtCompte (date_mvt, id_compte, type, montant, moyen) VALUES
('2025-01-12', 1, 'D', 150.00, 'tpe'),
('2025-01-15', 1, 'C', 2000.00, 'virement'),
('2025-02-01', 3, 'D', 50.00, 'tpe'),
('2025-02-05', 4, 'C', 500.00, 'virement'),
('2025-02-10', 6, 'D', 120.00, 'tpe'),
('2025-02-12', 2, 'C', 300.00, 'cheque'),
('2025-03-01', 5, 'D', 200.00, 'espece'),
('2025-03-04', 1, 'D', 80.00, 'cheque'),
('2025-03-10', 3, 'C', 150.00, 'espece');

INSERT INTO status (id, libelle) VALUES
(1, 'encaisse'),
(2, 'vole'),
(3, 'valable');

INSERT INTO chequeStatus (id_cheque, id_status, date_change, porteur) VALUES
(1, 3, '2025-01-01', null), 
(1, 1, '2025-01-05', "Rakoto"), 

(2, 1, '2025-02-10', "Rasoa"), 
(3, 2, '2025-02-15', null), 
(3, 2, '2025-02-20', null), 

(4, 3, '2025-03-01', null), 

(5, 3, '2025-03-05', null), 
(5, 1, '2025-03-10', "Bob");

SELECT * FROM chequeStatus

SELECT MAX(ID) as maxId FROM chequeStatus;

SELECT * FROM chequeStatus WHERE id = 1

SELECT * FROM chequeStatus WHERE id_cheque = 1