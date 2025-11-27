# Guide d'Importation dans Eclipse

## Prérequis Eclipse

1. **Eclipse IDE for Enterprise Java and Web Developers** (recommandé)
   - Télécharger depuis: https://www.eclipse.org/downloads/
2. **M2Eclipse Plugin** (généralement inclus)
3. **Java 17** configuré dans Eclipse

## Étapes d'Importation

### Étape 1: Préparer Eclipse

1. Ouvrir Eclipse
2. Vérifier que Java 17 est configuré:
   - Window → Preferences → Java → Installed JREs
   - Ajouter Java 17 si nécessaire

### Étape 2: Importer le Projet Maven

#### Option A: Import Maven Project (Recommandé)

1. **File → Import...**
2. Dans la fenêtre Import, développer **Maven**
3. Sélectionner **Existing Maven Projects**
4. Cliquer sur **Next**
5. Dans **Root Directory**, cliquer sur **Browse...**
6. Naviguer et sélectionner le dossier `student-api` (celui qui contient `pom.xml`)
7. Vérifier que `pom.xml` apparaît dans la liste et est coché
8. Cliquer sur **Finish**
9. Eclipse va:
   - Télécharger automatiquement les dépendances Maven
   - Configurer le projet
   - Indexer les fichiers

#### Option B: Import General Project

1. **File → Import...**
2. Sélectionner **General → Existing Projects into Workspace**
3. Cliquer sur **Next**
4. Dans **Select root directory**, naviguer vers le dossier parent contenant `student-api`
5. Cocher la case `student-api` dans la liste
6. **Ne pas cocher** "Copy projects into workspace" (si vous voulez garder l'emplacement original)
7. Cliquer sur **Finish**
8. Clic droit sur le projet → **Configure → Convert to Maven Project**
9. Eclipse va télécharger les dépendances

### Étape 3: Vérifier la Configuration

1. Clic droit sur le projet → **Properties**
2. Vérifier:
   - **Project Facets**: Java 17, Dynamic Web Module (si applicable)
   - **Java Build Path**: JRE System Library [JavaSE-17]
   - **Maven**: Dependencies correctement résolues

### Étape 4: Résoudre les Problèmes Courants

#### Si les dépendances ne se téléchargent pas:
1. Clic droit sur le projet → **Maven → Update Project...**
2. Cocher **Force Update of Snapshots/Releases**
3. Cliquer sur **OK**

#### Si le projet a des erreurs:
1. **Project → Clean...**
2. Sélectionner `student-api`
3. Cliquer sur **Clean**
4. Attendre la reconstruction

#### Si Java version incorrecte:
1. Clic droit sur le projet → **Properties**
2. **Java Build Path → Libraries**
3. Supprimer l'ancienne JRE
4. **Add Library → JRE System Library → Next**
5. Sélectionner **Workspace default JRE (JavaSE-17)**
6. Cliquer sur **Finish**

### Étape 5: Exécuter l'Application

1. Ouvrir `StudentApiApplication.java` dans:
   - `src/main/java/com/example/studentapi/StudentApiApplication.java`
2. Clic droit sur le fichier
3. **Run As → Java Application**
4. Vérifier la console pour:
   - "Started StudentApiApplication"
   - Port 8080 en écoute

### Étape 6: Tester l'API

1. Ouvrir un navigateur ou Postman
2. Tester: `http://localhost:8080/api/students`
3. Devrait retourner: `[]` (liste vide au début)

## Configuration Recommandée Eclipse

### Plugins Utiles:
- **Spring Tools 4** (STS4)
  - Help → Eclipse Marketplace
  - Rechercher "Spring Tools 4"
  - Installer

### Paramètres:
- **Window → Preferences → Maven**
  - Cocher "Download repository index updates on startup"
  - Cocher "Do not automatically update dependencies from remote repositories"

## Structure du Projet dans Eclipse

Après l'importation, vous devriez voir:

```
student-api
├── src/main/java
│   └── com.example.studentapi
│       ├── StudentApiApplication.java
│       ├── entity
│       ├── repository
│       ├── controller
│       └── exception
├── src/main/resources
│   └── application.properties
├── src/test/java
├── JRE System Library [JavaSE-17]
├── Maven Dependencies
└── pom.xml
```

## Vérification Finale

✅ Le projet s'ouvre sans erreurs  
✅ Toutes les dépendances Maven sont résolues  
✅ `StudentApiApplication.java` peut être exécuté  
✅ L'application démarre sur le port 8080  
✅ MongoDB est connecté (vérifier les logs)

## Support

Si vous rencontrez des problèmes:
1. Vérifier les logs Eclipse (Console)
2. Vérifier que MongoDB est en cours d'exécution
3. Vérifier la configuration Java (version 17)
4. Nettoyer et reconstruire le projet





