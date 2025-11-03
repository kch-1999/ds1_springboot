INSERT INTO bank_user (id, nom, prenom, email, password) VALUES
(1, 'Louati', 'Ala', 'ala.louati@example.com', 'pass123'),
(2, 'Chaabani', 'Khalil', 'khalil.chaabani@example.com', 'pass123'),
(3, 'Kalla', 'Sarra', 'sarra.kalla@example.com', 'pass123'),
(4, 'Limem', 'Jamel', 'jamel.limem@example.com', 'pass123');

INSERT INTO bank_compte (id, numero, type_compte, solde, date_creation, user_id) VALUES
(1, 'C001', 'EPARGNE', 1000.0, '2025-11-02', 1),
(2, 'C002', 'EPARGNE', 1500.0, '2025-11-02', 2),
(3, 'C003', 'COURANT', 2000.0, '2025-11-02', 3),
(4, 'C004', 'COURANT', 2500.0, '2025-11-02', 4);

INSERT INTO bank_transaction (id, date_transaction, montant, type_transaction, compte_id) VALUES
(1, '2025-11-02', 500.0, 'VERSEMENT', 1),
(2, '2025-11-02', 700.0, 'VERSEMENT', 2),
(3, '2025-11-02', 300.0, 'RETRAIT', 3),
(4, '2025-11-02', 400.0, 'RETRAIT', 4);
