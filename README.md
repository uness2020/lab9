# Lab 9 - Application Android + Web Service PHP + MySQL

**Programmation Mobile - Android avec Java**

## Objectifs

- Créer une base de données MySQL pour gérer les étudiants
- Développer un Web Service PHP capable d'ajouter, modifier, supprimer et renvoyer des données en JSON
- Construire une application Android qui consomme ce service via Volley
- Utiliser Gson pour parser la réponse JSON et afficher les résultats

## Structure du projet

```
lab9/
├── projetws/                          # Application Android
│   ├── app/src/main/java/com/example/projetws/
│   │   ├── beans/Etudiant.java       # Modèle de données
│   │   ├── MainActivity.java         # Liste des étudiants (RecyclerView)
│   │   ├── AddEtudiant.java          # Formulaire d'ajout
│   │   ├── EditEtudiant.java         # Formulaire de modification
│   │   └── EtudiantAdapter.java      # Adapter RecyclerView
│   └── app/src/main/res/
│       ├── layout/                   # Layouts XML
│       ├── values/                   # Styles, chaînes
│       └── xml/                      # Network security config
│
└── php/                              # Web Service PHP (dans htdocs)
    ├── connexion/Connexion.php       # Connexion PDO
    ├── classes/Etudiant.php          # Classe Etudiant
    ├── dao/IDao.php                  # Interface CRUD
    ├── service/EtudiantService.php   # Implémentation CRUD
    └── ws/
        ├── createEtudiant.php        # POST - Ajouter
        ├── loadEtudiant.php          # GET - Lister
        ├── updateEtudiant.php        # POST - Modifier
        └── deleteEtudiant.php        # POST - Supprimer
```

## Stack technique

| Couche | Technologie |
|--------|-------------|
| Base de données | MySQL (via XAMPP phpMyAdmin) |
| Backend | PHP 8 + PDO |
| Client Android | Java + Volley + Gson |
| Affichage | RecyclerView + CardView |

## Installation

### 1. Base de données

```sql
CREATE DATABASE school1;

USE school1;

CREATE TABLE Etudiant (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nom VARCHAR(50),
  prenom VARCHAR(50),
  ville VARCHAR(50),
  sexe VARCHAR(10)
);

INSERT INTO Etudiant (nom, prenom, ville, sexe)
VALUES ('Lachgar', 'Mohamed', 'Rabat', 'homme'),
       ('Safi', 'Amine', 'Marrakech', 'homme');
```

### 2. Web Service PHP

Copier le dossier `php/` vers `C:\xampp\htdocs\projet\` puis tester :

```
http://localhost/projet/ws/loadEtudiant.php
```

### 3. Application Android

Ouvrir le dossier `projetws/` dans Android Studio, synchroniser Gradle, puis exécuter sur un émulateur.

> **Note :** L'émulateur Android accède à `localhost` du PC hôte via l'IP `10.0.2.2`.

## Fonctionnalités

- ✅ Ajouter un étudiant (POST)
- ✅ Lister tous les étudiants (GET)
- ✅ Modifier un étudiant (POST)
- ✅ Supprimer un étudiant avec confirmation (POST + AlertDialog)
- ✅ Rafraîchissement dynamique de la liste
- ✅ Parsing JSON avec Gson
- ✅ Requêtes réseau avec Volley
