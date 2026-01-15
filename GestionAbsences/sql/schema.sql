-- Base de donnees pour le suivi des absences
CREATE DATABASE IF NOT EXISTS suivi_absences_db;
USE suivi_absences_db;

-- Suppression des anciennes tables
DROP TABLE IF EXISTS absences;
DROP TABLE IF EXISTS cours;
DROP TABLE IF EXISTS eleves;
DROP TABLE IF EXISTS professeurs;
DROP TABLE IF EXISTS administrateurs;
DROP TABLE IF EXISTS groupes;
DROP TABLE IF EXISTS modules;

-- Table des groupes (classes)
CREATE TABLE groupes (
    groupe_id INT AUTO_INCREMENT PRIMARY KEY,
    nom_groupe VARCHAR(50) NOT NULL,
    annee_scolaire VARCHAR(20) NOT NULL,
    specialite VARCHAR(80)
);

-- Table des modules (matieres)
CREATE TABLE modules (
    module_id INT AUTO_INCREMENT PRIMARY KEY,
    intitule VARCHAR(100) NOT NULL,
    coefficient INT DEFAULT 1
);

-- Table des eleves
CREATE TABLE eleves (
    eleve_id INT AUTO_INCREMENT PRIMARY KEY,
    cne VARCHAR(20) UNIQUE NOT NULL,
    nom_eleve VARCHAR(60) NOT NULL,
    prenom_eleve VARCHAR(60) NOT NULL,
    date_naissance DATE,
    groupe_id INT,
    username VARCHAR(40) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    FOREIGN KEY (groupe_id) REFERENCES groupes(groupe_id)
);

-- Table des professeurs
CREATE TABLE professeurs (
    prof_id INT AUTO_INCREMENT PRIMARY KEY,
    cin VARCHAR(15) UNIQUE,
    nom_prof VARCHAR(60) NOT NULL,
    prenom_prof VARCHAR(60) NOT NULL,
    telephone VARCHAR(20),
    username VARCHAR(40) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);

-- Table des administrateurs (responsables)
CREATE TABLE administrateurs (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    nom_admin VARCHAR(60) NOT NULL,
    prenom_admin VARCHAR(60) NOT NULL,
    username VARCHAR(40) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);

-- Table de liaison professeur-module-groupe
CREATE TABLE cours (
    cours_id INT AUTO_INCREMENT PRIMARY KEY,
    prof_id INT NOT NULL,
    module_id INT NOT NULL,
    groupe_id INT NOT NULL,
    FOREIGN KEY (prof_id) REFERENCES professeurs(prof_id),
    FOREIGN KEY (module_id) REFERENCES modules(module_id),
    FOREIGN KEY (groupe_id) REFERENCES groupes(groupe_id),
    UNIQUE(prof_id, module_id, groupe_id)
);

-- Table des absences
CREATE TABLE absences (
    absence_id INT AUTO_INCREMENT PRIMARY KEY,
    eleve_id INT NOT NULL,
    cours_id INT NOT NULL,
    date_absence DATE NOT NULL,
    creneau VARCHAR(30),
    justifiee BOOLEAN DEFAULT FALSE,
    remarque TEXT,
    FOREIGN KEY (eleve_id) REFERENCES eleves(eleve_id),
    FOREIGN KEY (cours_id) REFERENCES cours(cours_id)
);
