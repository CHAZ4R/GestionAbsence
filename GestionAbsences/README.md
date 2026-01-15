# Suivi des Absences - Faculte

Systeme de gestion des absences pour etablissement universitaire.

## Fonctionnalites

- **Eleves**: Consulter leurs absences
- **Professeurs**: Enregistrer les absences de leurs cours
- **Administrateurs**: Gerer et justifier toutes les absences

## Installation

### 1. Base de donnees

Executer dans MySQL:
```sql
source sql/schema.sql
source sql/data.sql
```

Ou utiliser le fichier `installer_bd.bat`

### 2. Configuration

Modifier `src/main/resources/database.properties` si necessaire:
```
db.host=localhost
db.port=3306
db.name=suivi_absences_db
db.user=root
db.pass=
```

### 3. Compilation et execution

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="tn.edu.faculte.Application"
```

## Comptes de test

| Type | Login | Mot de passe |
|------|-------|--------------|
| Admin | admin | admin123 |
| Professeur | mtrabelsi | prof123 |
| Etudiant | ygharbi | etudiant123 |

## Structure

```
tn.edu.faculte
├── Application.java        (Point d'entree)
├── entites/               (Classes metier)
├── dao/                   (Acces donnees)
├── service/               (Logique metier)
├── util/                  (Utilitaires)
└── vue/                   (Interfaces graphiques)
```
