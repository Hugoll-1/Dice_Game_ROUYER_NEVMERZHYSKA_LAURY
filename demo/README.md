# Dice Game

Une application desktop Java (JavaFX) simple pour jouer à un jeu de dés et sauvegarder les scores dans plusieurs types de bases de données (Postgres, MySQL, SQLite, MongoDB).

## Auteur
- Laury Lucie
- Nevmerzhytska Yelyzaveta
- Rouyer Hugolin

### Description

"Dice Game" est une application Java (Java 21) développée avec JavaFX qui permet de lancer une partie de 10 lancers de dés, afficher le détail des lancers en temps réel et sauvegarder le score final d'un joueur dans une base de données. Pour chaque lancer, si le score est égale à 7 on ajoute 10 points. Le projet fournit des implémentations de repository pour plusieurs SGBD

Main class: `org.example.demo.View`

---

## Technologies utilisées

- Java 21
- JavaFX
- Maven
- JDBC drivers: PostgreSQL, MySQL, SQLite
- MongoDB Java Driver
- Docker & Docker Compose
- JUnit Jupiter

---

## Prérequis système

- Java 21 installé (JDK 21)
- Maven (optionnel si vous utilisez le JAR fourni)
- Docker et Docker Compose (pour lancer les bases de données via conteneurs)
- Ports libres sur la machine: 5432 (Postgres), 3306 (MySQL), 27017 (MongoDB)

---

## Installation et exécution

1) Récupérer le projet

- Ouvrir un terminal (PowerShell sur Windows) et se placer dans le dossier du projet où se trouvent `pom.xml` et `docker-compose.yml`.

2) Lancer les services de bases

```powershell
# Depuis la racine du projet
docker compose up -d
```

Les conteneurs Postgres, MySQL et MongoDB seront démarrés (voir la section Docker ci-dessous pour les détails).

3) Compiler le projet avec Maven

```powershell
mvn -DskipTests package
```

4) Lancer l'application

- Avec le JAR généré :

```powershell
java -jar target/demo-1.0-SNAPSHOT.jar
```

- Ou via le plugin JavaFX :

```powershell
mvn clean javafx:run
```

---

## Configuration

L'application supporte plusieurs types de bases via un système de repositories (`POSTGRES`, `MYSQL`, `SQLITE`, `MONGO`). Le choix du backend peut être modifié depuis l'interface graphique grâce au `ComboBox` présent dans la fenêtre principale.

Les variables d'environnement utilisées par le service `app` dans `docker-compose.yml` (si vous buildiez et lanciez l'image `app` en container) sont :

- `DB_TYPE` : `postgres`
- `DB_URL` : `jdbc:postgresql://postgres:5432/jeu`
- `DB_USER` : `admin`
- `DB_PASSWORD` : `admin`
- `MONGO_URL` : `mongodb://mongo:27017`


---

## Docker (BDD) — configuration fournie

Le projet contient un fichier `docker-compose.yml` qui démarre plusieurs services :

1) postgres
   - Image: `postgres:16`
   - Container name: `jeu-postgres`
   - Database: `jeu`
   - Username: `admin`
   - Password: `admin`
   - Ports exposés: `5432:5432`
   - Script d'initialisation: `./db/postgres.sql` (monté dans `/docker-entrypoint-initdb.d/init.sql`)
   - Healthcheck configuré (`pg_isready`)

2) mysql
   - Image: `mysql:8`
   - Container name: `jeu-mysql`
   - Database: `jeu`
   - Username: `admin`
   - Password: `admin` (root: `root`)
   - Ports exposés: `3306:3306`
   - Script d'initialisation: `./db/mysql.sql`

3) mongo
   - Image: `mongo:7`
   - Container name: `jeu-mongo`
   - Ports exposés: `27017:27017`

Remarque : La base SQLite est locale et ne nécessite pas de conteneur Docker.

Démarrer les services :

```powershell
docker compose up -d
```

Vérifier les logs d'un service (ex. Postgres) :

```powershell
docker compose logs -f jeu-postgres
```

Arrêter et supprimer les services :

```powershell
docker compose down
```

---

## Utilisation de l'application

- L'application est une interface graphique JavaFX. Dans la fenêtre principale :
  - Choisir le SGBD via le menu déroulant "Base de données" (POSTGRES par défaut).
  - Saisir le nom du joueur dans le champ prévu.
  - Cliquer sur "Lancer la partie" pour démarrer une partie de 10 lancers.
  - Les lancers, le score intermédiaire et le résultat final s'affichent en temps réel.
  - À la fin, le score est sauvegardé via `ScoreManager` dans le repository sélectionné et la table des scores est rafraîchie.

## Dépendances

- org.openjfx:javafx-controls:21
- org.openjfx:javafx-fxml:21
- org.postgresql:postgresql:42.7.3
- com.mysql:mysql-connector-j:8.3.0
- org.xerial:sqlite-jdbc:3.45.1.0
- org.mongodb:mongodb-driver-sync:4.11.1
- org.junit.jupiter:junit-jupiter


