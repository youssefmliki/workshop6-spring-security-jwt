# Workshop 5: Spring Boot REST API with MongoDB

## 📋 Description

Application complète de gestion d'étudiants avec architecture full-stack:
- **Backend**: Spring Boot 3.3 + Spring Data MongoDB
- **Frontend**: Angular 18 avec design moderne
- **Database**: MongoDB
- **API REST**: CRUD complet avec validation

## 🏗️ Structure du Projet

```
SYMFONY/
├── student-api/              # Backend Spring Boot
│   ├── src/main/java/com/example/studentapi/
│   │   ├── StudentApiApplication.java
│   │   ├── entity/Student.java
│   │   ├── repository/StudentRepository.java
│   │   ├── controller/StudentController.java
│   │   └── exception/GlobalExceptionHandler.java
│   ├── src/main/resources/
│   │   └── application.properties
│   ├── pom.xml
│   └── README.md
│
└── student-crud/             # Frontend Angular
    ├── src/app/
    │   ├── components/
    │   ├── services/
    │   └── models/
    ├── package.json
    └── README.md
```

## 🚀 Prérequis

- **Java 17+**
- **Maven 3.6+**
- **MongoDB 4.4+**
- **Node.js 18+**
- **Angular CLI**

## 📦 Installation

### 1. Backend (Spring Boot)

```bash
cd student-api
mvn clean install
mvn spring-boot:run
```

L'API sera disponible sur: `http://localhost:8082`

Voir `student-api/README.md` pour plus de détails.

### 2. Frontend (Angular)

```bash
cd student-crud
npm install
ng serve
```

L'application sera disponible sur: `http://localhost:4200`

## 🔧 Configuration

### MongoDB

Par défaut, l'application se connecte à:
- **Host**: localhost
- **Port**: 27017
- **Database**: studentsdb

Modifier dans `student-api/src/main/resources/application.properties` si nécessaire.

### Ports

- **Spring Boot API**: 8082
- **Angular Frontend**: 4200
- **MongoDB**: 27017

## 📡 API Endpoints

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/api/students` | Liste tous les étudiants |
| GET | `/api/students/{id}` | Récupère un étudiant |
| POST | `/api/students` | Crée un nouvel étudiant |
| PUT | `/api/students/{id}` | Met à jour un étudiant |
| DELETE | `/api/students/{id}` | Supprime un étudiant |

## ✅ Validation

- **firstName**: Requis, minimum 2 caractères
- **lastName**: Requis, minimum 2 caractères
- **birthDate**: Requis
- **Age**: L'étudiant doit avoir au moins 20 ans

## 🧪 Test

### Test API avec cURL

```bash
# GET tous les étudiants
curl http://localhost:8082/api/students

# POST créer un étudiant
curl -X POST http://localhost:8082/api/students \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Doe","birthDate":"2000-05-15"}'
```

### Test dans le Navigateur

1. Démarrer MongoDB
2. Démarrer Spring Boot (`mvn spring-boot:run`)
3. Démarrer Angular (`ng serve`)
4. Ouvrir `http://localhost:4200`
5. Tester les opérations CRUD

## 📚 Documentation

- `student-api/README.md` - Documentation backend
- `student-api/ECLIPSE_IMPORT_GUIDE.md` - Guide d'importation Eclipse
- `student-api/MONGODB_SETUP.md` - Guide d'installation MongoDB
- `student-crud/START_APPLICATION.md` - Guide de démarrage

## 🛠️ Technologies Utilisées

### Backend
- Spring Boot 3.3.0
- Spring Data MongoDB
- Spring Web
- Jakarta Validation
- Maven

### Frontend
- Angular 18
- TypeScript
- RxJS
- Reactive Forms
- SCSS

### Database
- MongoDB

## 📝 Fonctionnalités

- ✅ CRUD complet (Create, Read, Update, Delete)
- ✅ Validation côté serveur et client
- ✅ Gestion des erreurs centralisée
- ✅ CORS configuré
- ✅ Interface utilisateur moderne et responsive
- ✅ Validation de l'âge (minimum 20 ans)

## 🐛 Dépannage

### MongoDB ne démarre pas
- Vérifier que le service MongoDB est en cours d'exécution
- Vérifier le port 27017

### Erreur CORS
- Vérifier que `@CrossOrigin` est présent dans `StudentController.java`
- Redémarrer Spring Boot

### Port déjà utilisé
- Modifier le port dans `application.properties`
- Mettre à jour l'URL dans `student.service.ts`

## 📄 License

MIT

## 👤 Auteur

Workshop 5 - Spring Boot avec MongoDB

---

**Note**: Ce projet fait partie d'un workshop sur le développement d'APIs REST avec Spring Boot et MongoDB.





