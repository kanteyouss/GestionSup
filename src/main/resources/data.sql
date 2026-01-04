
-- Suppression des anciennes données pour éviter les doublons (dans le bon ordre)
DELETE FROM notifications WHERE id_user IS NOT NULL;
DELETE FROM fournisseurs WHERE id_user IS NOT NULL;
DELETE FROM responsable_stocks WHERE id_user IS NOT NULL;
DELETE FROM users WHERE username IN ('admin', 'user', 'fournisseur1', 'responsable1');

-- Insertion des utilisateurs avec nom, prénom et email
-- Mot de passe pour tous : admin123
INSERT INTO users(username, password, role, nom, prenom, email) VALUES
('admin', '$2a$10$LbS7m22XtkhXwyJhvZZs9ulvwPPKWQzuuzT.FLNldDuW6CTDrI7vi', 'ADMIN', 'Administrateur', 'Système', 'admin@monprojetsup.com'),
('user', '$2a$10$fT8t4cCzjf9xwNXlQ8/I0.QvuReRoSPsXAkUyEx8uMAxZZXSiQTAa', 'USER', 'Utilisateur', 'Standard', 'user@monprojetsup.com'),
('fournisseur1', '$2a$10$LbS7m22XtkhXwyJhvZZs9ulvwPPKWQzuuzT.FLNldDuW6CTDrI7vi', 'FOURNISSEUR', 'Dupont', 'Jean', 'jean.dupont@fournisseur.com'),
('responsable1', '$2a$10$LbS7m22XtkhXwyJhvZZs9ulvwPPKWQzuuzT.FLNldDuW6CTDrI7vi', 'RESPONSABLE_STOCK', 'Martin', 'Marie', 'marie.martin@stock.com');


