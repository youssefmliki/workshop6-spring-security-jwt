# Student API - Spring Boot with MongoDB

RESTful API pour la gestion des étudiants, construite avec Spring Boot et MongoDB.

## Prérequis

- Java 17 ou supérieur
- Maven 3.6+
- MongoDB 4.4+ (installé et en cours d'exécution)
- Eclipse IDE (pour l'importation)

## Structure du Projet

```
student-api/
├── src/
│   ├── main/
│   │   ├── java/com/example/studentapi/
│   │   │   ├── StudentApiApplication.java
│   │   │   ├── entity/
│   │   │   │   └── Student.java
│   │   │   ├── repository/
│   │   │   │   └── StudentRepository.java
│   │   │   ├── controller/
│   │   │   │   └── StudentController.java
│   │   │   └── exception/
│   │   │       └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## Installation et Configuration

### 1. Installer MongoDB

#### Windows:
1. Télécharger MongoDB depuis https://www.mongodb.com/try/download/community
2. Installer MongoDB
3. Démarrer le service MongoDB (généralement automatique)

#### Vérifier l'installation:
```bash
mongod --version
```

### 2. Démarrer MongoDB

```bash
# Windows (si installé comme service, il démarre automatiquement)
# Sinon, démarrer manuellement:
mongod --dbpath "C:\data\db"
```

### 3. Configuration MongoDB

L'application est configurée pour se connecter à:
- **Host**: localhost
- **Port**: 27017
- **Database**: studentsdb

La base de données sera créée automatiquement lors de la première connexion.

## Importation dans Eclipse

### Méthode 1: Import Maven Project

1. Ouvrir Eclipse
2. File → Import
3. Sélectionner: **Maven → Existing Maven Projects**
4. Cliquer sur **Next**
5. Dans **Root Directory**, naviguer vers le dossier `student-api`
6. Vérifier que `pom.xml` est sélectionné
7. Cliquer sur **Finish**
8. Eclipse va télécharger automatiquement les dépendances Maven

### Méthode 2: Import General Project

1. File → Import
2. Sélectionner: **General → Existing Projects into Workspace**
3. Naviguer vers le dossier parent contenant `student-api`
4. Cocher `student-api`
5. Cliquer sur **Finish**
6. Clic droit sur le projet → **Configure → Convert to Maven Project**

## Exécution de l'Application

### Depuis Eclipse:

1. Clic droit sur `StudentApiApplication.java`
2. Run As → Java Application

### Depuis la ligne de commande:

```bash
cd student-api
mvn spring-boot:run
```

L'application démarre sur: **http://localhost:8080**

## Endpoints API

### GET /api/students
Récupère tous les étudiants
```bash
GET http://localhost:8080/api/students
```

### GET /api/students/{id}
Récupère un étudiant par ID
```bash
GET http://localhost:8080/api/students/{id}
```

### POST /api/students
Crée un nouvel étudiant
```bash
POST http://localhost:8080/api/students
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "birthDate": "2000-05-15"
}
```

### PUT /api/students/{id}
Met à jour un étudiant
```bash
PUT http://localhost:8080/api/students/{id}
Content-Type: application/json

{
  "firstName": "Jane",
  "lastName": "Doe",
  "birthDate": "1999-03-20"
}
```

### DELETE /api/students/{id}
Supprime un étudiant
```bash
DELETE http://localhost:8080/api/students/{id}
```

## Validation

- **firstName**: Requis, minimum 2 caractères
- **lastName**: Requis, minimum 2 caractères
- **birthDate**: Requis
- **Age**: L'étudiant doit avoir au moins 20 ans

## Connexion Angular Frontend

Dans votre service Angular (`student.service.ts`), mettre à jour l'URL:

```typescript
private apiUrl = 'http://localhost:8080/api/students';
```

## Vérification MongoDB

### Utiliser MongoDB Compass (GUI):
1. Télécharger: https://www.mongodb.com/products/compass
2. Se connecter à: `mongodb://localhost:27017`
3. Voir la base de données `studentsdb` et la collection `students`

### Utiliser MongoDB Shell (mongo):
```bash
mongo
use studentsdb
db.students.find()
```

## Dépannage

### MongoDB ne démarre pas:
- Vérifier que le port 27017 n'est pas utilisé
- Vérifier les permissions du dossier de données

### Erreur de connexion:
- Vérifier que MongoDB est en cours d'exécution
- Vérifier l'URI dans `application.properties`

### Problèmes Maven dans Eclipse:
- Clic droit sur le projet → Maven → Update Project
- Vérifier que Java 17 est configuré dans Project Properties





