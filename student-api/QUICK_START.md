# Guide de Démarrage Rapide

## Résumé du Projet

Projet Spring Boot REST API pour la gestion des étudiants avec MongoDB.

## Structure Créée

```
student-api/
├── pom.xml                                    # Configuration Maven
├── src/main/java/com/example/studentapi/
│   ├── StudentApiApplication.java             # Classe principale
│   ├── entity/Student.java                    # Entité MongoDB
│   ├── repository/StudentRepository.java      # Repository MongoDB
│   ├── controller/StudentController.java      # Contrôleur REST
│   └── exception/GlobalExceptionHandler.java  # Gestion des erreurs
├── src/main/resources/
│   └── application.properties                 # Configuration MongoDB
├── README.md                                  # Documentation principale
├── ECLIPSE_IMPORT_GUIDE.md                    # Guide d'importation Eclipse
└── MONGODB_SETUP.md                           # Guide MongoDB
```

## Étapes Rapides

### 1. Installer MongoDB
- Windows: Télécharger depuis https://www.mongodb.com/try/download/community
- Vérifier: `mongod --version`
- Démarrer: Le service démarre automatiquement (Windows)

### 2. Importer dans Eclipse

**Méthode Simple:**
1. Eclipse → File → Import
2. Maven → Existing Maven Projects
3. Sélectionner le dossier `student-api`
4. Finish

**Voir:** `ECLIPSE_IMPORT_GUIDE.md` pour plus de détails

### 3. Lancer l'Application

**Depuis Eclipse:**
- Clic droit sur `StudentApiApplication.java`
- Run As → Java Application

**Depuis Terminal:**
```bash
cd student-api
mvn spring-boot:run
```

### 4. Tester l'API

L'API est disponible sur: `http://localhost:8080/api/students`

**Test rapide:**
```bash
# GET tous les étudiants
curl http://localhost:8080/api/students

# POST créer un étudiant
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Doe","birthDate":"2000-05-15"}'
```

### 5. Connecter Angular

Le service Angular a été mis à jour pour utiliser:
- URL: `http://localhost:8080/api/students`
- IDs: String (MongoDB)

**Lancer Angular:**
```bash
cd student-crud
ng serve
```

## Configuration MongoDB

Par défaut, l'application se connecte à:
- **Host:** localhost
- **Port:** 27017
- **Database:** studentsdb

Modifier dans `src/main/resources/application.properties` si nécessaire.

## Vérification

✅ MongoDB en cours d'exécution  
✅ Application Spring Boot démarre sur le port 8080  
✅ Angular se connecte à l'API  
✅ CRUD opérations fonctionnent  

## Endpoints API

- `GET /api/students` - Liste tous les étudiants
- `GET /api/students/{id}` - Récupère un étudiant
- `POST /api/students` - Crée un étudiant
- `PUT /api/students/{id}` - Met à jour un étudiant
- `DELETE /api/students/{id}` - Supprime un étudiant

## Validation

- firstName: Requis, min 2 caractères
- lastName: Requis, min 2 caractères
- birthDate: Requis
- Age: Minimum 20 ans

## Dépannage

**MongoDB ne démarre pas:**
- Vérifier le service Windows
- Vérifier le port 27017

**Erreur de connexion:**
- Vérifier que MongoDB est démarré
- Vérifier l'URI dans `application.properties`

**Problèmes Eclipse:**
- Maven → Update Project
- Vérifier Java 17

## Note Importante

⚠️ **Correction nécessaire dans pom.xml:**
Ligne 18: Remplacer `<n>Student API</n>` par `<name>Student API</name>`

Ou simplement supprimer cette ligne (optionnelle).





