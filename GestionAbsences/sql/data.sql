-- Insertion des donnees de test
USE suivi_absences_db;

-- Groupes
INSERT INTO groupes (nom_groupe, annee_scolaire, specialite) VALUES
('1ere Annee A', '2025-2026', 'Informatique'),
('1ere Annee B', '2025-2026', 'Informatique'),
('2eme Annee A', '2025-2026', 'Genie Logiciel'),
('2eme Annee B', '2025-2026', 'Reseaux');

-- Modules
INSERT INTO modules (intitule, coefficient) VALUES
('Programmation Java', 3),
('Base de Donnees', 3),
('Reseaux Informatiques', 2),
('Algorithmes', 3),
('Systemes Exploitation', 2);

-- Administrateurs avec noms tunisiens
INSERT INTO administrateurs (nom_admin, prenom_admin, username, password) VALUES
('Ben Amor', 'Sami', 'admin', 'admin123'),
('Hammami', 'Fatma', 'fhammami', 'fatma2025');

-- Professeurs avec noms tunisiens
INSERT INTO professeurs (cin, nom_prof, prenom_prof, telephone, username, password) VALUES
('07845612', 'Trabelsi', 'Mohamed', '98765432', 'mtrabelsi', 'prof123'),
('08956234', 'Chaabane', 'Amel', '55123456', 'achaabane', 'prof123'),
('05674123', 'Bouazizi', 'Khaled', '92345678', 'kbouazizi', 'prof123'),
('09123456', 'Mejri', 'Salma', '58741236', 'smejri', 'prof123');

-- Eleves avec noms tunisiens
INSERT INTO eleves (cne, nom_eleve, prenom_eleve, date_naissance, groupe_id, username, password) VALUES
('E2025001', 'Gharbi', 'Yassine', '2003-05-15', 1, 'ygharbi', 'etudiant123'),
('E2025002', 'Mansouri', 'Ines', '2003-08-22', 1, 'imansouri', 'etudiant123'),
('E2025003', 'Sfaxi', 'Ahmed', '2002-12-10', 1, 'asfaxi', 'etudiant123'),
('E2025004', 'Belhadj', 'Rim', '2003-03-08', 2, 'rbelhadj', 'etudiant123'),
('E2025005', 'Karray', 'Nizar', '2002-07-19', 2, 'nkarray', 'etudiant123'),
('E2025006', 'Jebali', 'Mariem', '2003-11-25', 3, 'mjebali', 'etudiant123'),
('E2025007', 'Saidi', 'Omar', '2002-04-14', 3, 'osaidi', 'etudiant123'),
('E2025008', 'Dridi', 'Sarra', '2003-09-30', 4, 'sdridi', 'etudiant123');

-- Attribution des cours
INSERT INTO cours (prof_id, module_id, groupe_id) VALUES
(1, 1, 1), -- Trabelsi enseigne Java au groupe 1A
(1, 1, 2), -- Trabelsi enseigne Java au groupe 1B
(2, 2, 1), -- Chaabane enseigne BD au groupe 1A
(2, 2, 3), -- Chaabane enseigne BD au groupe 2A
(3, 3, 2), -- Bouazizi enseigne Reseaux au groupe 1B
(3, 3, 4), -- Bouazizi enseigne Reseaux au groupe 2B
(4, 4, 1), -- Mejri enseigne Algo au groupe 1A
(4, 5, 3); -- Mejri enseigne Systemes au groupe 2A

-- Quelques absences
INSERT INTO absences (eleve_id, cours_id, date_absence, creneau, justifiee, remarque) VALUES
(1, 1, '2025-01-10', '08h00-10h00', FALSE, NULL),
(2, 1, '2025-01-10', '08h00-10h00', TRUE, 'Certificat medical'),
(3, 3, '2025-01-12', '10h00-12h00', FALSE, NULL),
(4, 5, '2025-01-13', '14h00-16h00', FALSE, NULL);
