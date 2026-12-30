# Gestion de Scolarité — Java Swing + MySQL

Application desktop de gestion d'une scolarité développée en **Java Swing** avec une base de données **MySQL** via JDBC.

---

## 🎯 Fonctionnalités

- **Gestion des étudiants** : ajout, modification, suppression, recherche, filtrage par filière, calcul automatique de la moyenne pondérée.
- **Gestion des enseignants** : CRUD complet + recherche par nom/prénom/spécialité.
- **Gestion des matières** : CRUD complet + affectation d'un enseignant + filtre par coefficient.
- **Gestion des notes** : ajout, modification, suppression des notes par étudiant et par matière.
- **Persistance** : toutes les données sont enregistrées dans une base MySQL (`gestion_scolarite`).
- **Recherche & filtrage** sur chaque onglet.
- **Gestion des erreurs** via exceptions personnalisées (`DonneeInvalideException`, `DoublonException`, `PersistanceException`, `ScolariteException`).
- **Interface graphique** avec thème Vert/Blanc.

---

## 🏗️ Architecture du projet

Le projet suit une architecture en couches (MVC + DAO) :

```text
src
├── dao            → Interfaces DAO (EtudiantDao, EnseignantDao, MatiereDao, NoteDao)
├── daoimpl        → Implémentations JDBC des DAO
├── exception      → Exceptions personnalisées
├── main           → Point d'entrée (Main.java)
├── modele         → Classes métier (Personne, Etudiant, Enseignant, Matiere, Note)
├── service        → Logique métier (EcoleService) + connexion MySQL (DatabaseConnection)
└── vue            → Interfaces Swing (MainFrame, CrudPanel, panneaux, Theme)
```

### Concepts POO utilisés
- **Classe abstraite** : `Personne`, `CrudPanel<T>`
- **Interfaces** : `EtudiantDao`, `EnseignantDao`, `MatiereDao`, `NoteDao`, `Rafraichissable`
- **Héritage** : `Etudiant`/`Enseignant` → `Personne`
- **Polymorphisme** : `getRole()`, `CrudPanel<T>`
- **Généricité** : `CrudPanel<T>`
- **Exceptions personnalisées** : `ScolariteException` et ses sous-classes

---

## 🛠️ Technologies utilisées

- **Java 17+**
- **Swing** (interface graphique)
- **MySQL** (base de données)
- **JDBC** (`mysql-connector-j`)
- **Eclipse IDE** / **VS Code**

---

## 🗄️ Base de données

Nom de la base : **`gestion_scolarite`**

### Script SQL de création

```sql
CREATE DATABASE IF NOT EXISTS gestion_scolarite CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE gestion_scolarite;

CREATE TABLE IF NOT EXISTS enseignant (
    id VARCHAR(50) PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    email VARCHAR(150),
    specialite VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS etudiant (
    id VARCHAR(50) PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    email VARCHAR(150),
    filiere VARCHAR(100),
    niveau VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS matiere (
    code VARCHAR(50) PRIMARY KEY,
    intitule VARCHAR(150) NOT NULL,
    coefficient DOUBLE NOT NULL,
    id_enseignant VARCHAR(50),
    CONSTRAINT fk_matiere_enseignant FOREIGN KEY (id_enseignant)
        REFERENCES enseignant(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS note (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_etudiant VARCHAR(50) NOT NULL,
    id_matiere VARCHAR(50) NOT NULL,
    valeur DOUBLE NOT NULL,
    CONSTRAINT fk_note_etudiant FOREIGN KEY (id_etudiant)
        REFERENCES etudiant(id) ON DELETE CASCADE,
    CONSTRAINT fk_note_matiere FOREIGN KEY (id_matiere)
        REFERENCES matiere(code) ON DELETE CASCADE
);
```

---

## 🚀 Installation et exécution

### 1. Cloner le projet
```bash
git clone https://github.com/AI-alAI/GestionScolarite.git
cd GestionScolarite
```

### 2. Configurer la base de données
- Ouvre **MySQL Workbench**
- Exécute le script SQL ci-dessus
- Vérifie que la base `gestion_scolarite` est créée avec ses 4 tables

### 3. Configurer la connexion MySQL
Dans `src/service/DatabaseConnection.java`, adapte :
```java
private static final String URL = "jdbc:mysql://127.0.0.1:3306/gestion_scolarite?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
private static final String USER = "root";
private static final String PASSWORD = "VOTRE_MOT_DE_PASSE";
```

### 4. Ajouter le driver JDBC
- Télécharge **MySQL Connector/J** : https://dev.mysql.com/downloads/connector/j/
- Ajoute le `.jar` au Build Path du projet.

### 5. Lancer l'application
- Ouvre `src/main/Main.java` → **Run As → Java Application**

---

## 📸 Aperçu de l'application

### Étudiants
![Étudiants](screenshots/etudiants.png)

### Enseignants
![Enseignants](screenshots/enseignants.png)

### Matières
![Matières](screenshots/matieres.png)

### Notes
![Notes](screenshots/notes.png)

---

## 👥 Auteurs

- **AI-alAI** — Mahdi (projet réalisé en binôme)

---

## 📄 Licence

Projet académique — Programmation Java (2026/2027).