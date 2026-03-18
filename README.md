# 🖨️ Gestion Distribuée des Centres de Photocopie

## 📌 Description

Ce projet consiste à concevoir et développer un système distribué permettant la gestion de centres de photocopie répartis dans plusieurs villes.

L’objectif principal est de centraliser et optimiser la gestion des travaux, des paiements et des performances financières, tout en offrant une interface web pour les différents acteurs du système.

L’application repose sur une architecture distribuée utilisant **Java RMI** pour la logique métier et **JSP/Servlets** pour l’interface utilisateur.

---

## 🎯 Objectifs

* Centraliser la gestion de plusieurs centres de photocopie
* Assurer un suivi précis des travaux et des paiements
* Offrir une interface multi-utilisateurs (admin, responsable, employé, client)
* Mettre en place une architecture distribuée robuste

---

## 👥 Acteurs du Système

### 🧑‍💼 Super Administrateur

* Gestion globale des centres
* Création, modification, suppression des centres
* Gestion des responsables
* Consultation des rapports globaux

### 🏢 Responsable de Centre

* Supervision des employés
* Validation des travaux
* Suivi des paiements
* Consultation de la caisse journalière

### 👨‍🔧 Employé

* Enregistrement des travaux
* Suivi de l’exécution
* Gestion des paiements (partiels ou complets)

### 👤 Client

* Consultation des travaux
* Suivi des paiements
* Vérification du solde restant
* Accès au score de fidélité

---

## 🧾 Gestion des Travaux

### 🔹 Travail Simple

* Description globale
* Tarif unique

### 🔹 Travail Composite

* Composé de plusieurs lignes
* Chaque ligne contient :

  * Description
  * Tarif unitaire
  * Montant total
  * Priorité (normale / urgente)

⚡ Les lignes urgentes sont traitées en priorité avec ajustement automatique du tarif.

---

## 🔄 États des Travaux

* ⏳ En attente
* 🔄 En cours
* 💰 Partiellement payé
* ✅ Entièrement payé
* 🏁 Terminé

✔️ Un travail est marqué comme terminé uniquement après paiement complet.

---

## 💰 Gestion Financière

* Enregistrement des paiements (date + montant)
* Calcul automatique du solde restant
* Mise à jour du score de fidélité client
* Calcul de la caisse journalière

---

## 🏗️ Architecture Technique

### 🔹 Serveur RMI

* Centralise la logique métier
* Gère les données en mémoire (structures dynamiques)

### 🔹 Servlets

* Traitement des requêtes HTTP
* Communication avec le serveur RMI

### 🔹 JSP

* Interface utilisateur dynamique
* Affichage des données (travaux, paiements, statistiques)

📌 Architecture en 3 couches :

* Présentation (JSP)
* Contrôle (Servlets)
* Métier (RMI)

---

## 🛠️ Technologies Utilisées

* Java ☕
* Java RMI
* JSP / Servlets
* HTML / CSS
* Structures de données en mémoire (simulation DB)

---

## ⚙️ Installation & Exécution

### 1. Cloner le projet

```bash
git clone https://github.com/your-username/photocopy-management.git
cd photocopy-management
```

### 2. Compiler le serveur RMI

```bash id="rmi1"
javac *.java
```

### 3. Lancer le registre RMI

```bash id="rmi2"
rmiregistry
```

### 4. Démarrer le serveur

```bash id="rmi3"
java Server
```

### 5. Déployer l’application web

* Importer le projet dans un serveur (Tomcat)
* Lancer le serveur
* Accéder via : `http://localhost:8080`

---

## 📂 Structure du Projet

```bash id="struct1"
project/
│── rmi-server/
│── web-app/
│   ├── servlets/
│   ├── jsp/
│── models/
│── README.md
```

---

## 🚀 Fonctionnalité Clé

Le module principal est la gestion des travaux et des paiements :

* Création de travaux simples et composites
* Gestion des priorités
* Suivi des états
* Mise à jour automatique des paiements et de la caisse

---

## 📈 Perspectives d’Amélioration

* Intégration d’une base de données réelle (MySQL)
* Ajout d’une API REST
* Interface utilisateur moderne (React / Angular)
* Déploiement cloud

---

## 🎓 Contexte Académique

Projet réalisé dans le cadre d’un module de systèmes distribués et développement web Java.

---

## 👨‍💻 Auteur

* Nom : Ayoub Ghoula
* GitHub : https://github.com/AyoubGhoula
