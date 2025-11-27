# Guide pour Pousser le Workshop 5 vers GitHub

## Prérequis

1. **Compte GitHub** créé
2. **Git installé** sur votre machine
3. **Accès Internet** pour pousser vers GitHub

## Option 1: Créer un Nouveau Dépôt GitHub

### Étape 1: Créer le Dépôt sur GitHub

1. Aller sur https://github.com
2. Cliquer sur le **"+"** en haut à droite → **"New repository"**
3. Remplir les informations:
   - **Repository name**: `workshop5-spring-boot-mongodb` (ou votre choix)
   - **Description**: "Spring Boot REST API with MongoDB - Student Management System"
   - **Visibility**: Public ou Private (selon votre choix)
   - **NE PAS** cocher "Initialize with README" (on a déjà des fichiers)
4. Cliquer sur **"Create repository"**

### Étape 2: Initialiser Git Localement

Ouvrir PowerShell dans le dossier du projet et exécuter:

```powershell
# Aller dans le dossier racine du projet
cd C:\Users\MSI\Desktop\SYMFONY

# Initialiser Git (si pas déjà fait)
git init

# Vérifier l'état
git status
```

### Étape 3: Configurer Git (si première fois)

```powershell
git config --global user.name "Votre Nom"
git config --global user.email "votre.email@example.com"
```

### Étape 4: Créer/Améliorer .gitignore

Le fichier `.gitignore` existe déjà dans `student-api/`. Créons-en un à la racine:

```powershell
# Créer .gitignore à la racine
New-Item -Path .gitignore -ItemType File -Force
```

Contenu du `.gitignore` (à ajouter):

```
# Maven
target/
pom.xml.tag
pom.xml.releaseBackup
pom.xml.versionsBackup
pom.xml.next
release.properties
dependency-reduced-pom.xml
buildNumber.properties
.mvn/timing.properties
.mvn/wrapper/maven-wrapper.jar

# IDE
.idea/
*.iml
*.iws
*.ipr
.vscode/
.classpath
.project
.settings/
.springBeans
.sts4-cache/

# Node/Angular
node_modules/
dist/
.angular/
*.log
npm-debug.log*
yarn-debug.log*
yarn-error.log*

# OS
.DS_Store
Thumbs.db
*.swp
*.swo
*~

# Environment
.env
.env.local
application-local.properties
```

### Étape 5: Ajouter les Fichiers

```powershell
# Ajouter tous les fichiers
git add .

# Vérifier ce qui sera commité
git status
```

### Étape 6: Faire le Premier Commit

```powershell
git commit -m "Initial commit: Workshop 5 - Spring Boot REST API with MongoDB"
```

### Étape 7: Connecter au Dépôt GitHub

```powershell
# Ajouter le remote (remplacer USERNAME et REPO_NAME)
git remote add origin https://github.com/USERNAME/workshop5-spring-boot-mongodb.git

# Vérifier le remote
git remote -v
```

### Étape 8: Pousser vers GitHub

```powershell
# Pousser vers GitHub (première fois)
git branch -M main
git push -u origin main
```

Si vous êtes invité à vous authentifier:
- **Username**: Votre nom d'utilisateur GitHub
- **Password**: Utiliser un **Personal Access Token** (pas votre mot de passe)

## Option 2: Pousser Seulement le Projet Spring Boot

Si vous voulez pousser seulement `student-api/`:

```powershell
# Aller dans student-api
cd student-api

# Initialiser Git
git init

# Ajouter les fichiers
git add .

# Commit
git commit -m "Workshop 5: Spring Boot REST API with MongoDB"

# Ajouter remote
git remote add origin https://github.com/USERNAME/workshop5-spring-boot-mongodb.git

# Pousser
git branch -M main
git push -u origin main
```

## Créer un Personal Access Token (GitHub)

Si Git demande une authentification:

1. Aller sur GitHub → **Settings** → **Developer settings**
2. **Personal access tokens** → **Tokens (classic)**
3. **Generate new token (classic)**
4. Donner un nom: "Workshop 5"
5. Cocher les scopes: **repo** (toutes les permissions repo)
6. **Generate token**
7. **COPIER LE TOKEN** (il ne sera plus visible)
8. Utiliser ce token comme mot de passe lors du `git push`

## Structure Recommandée pour GitHub

```
workshop5-spring-boot-mongodb/
├── student-api/              # Backend Spring Boot
│   ├── src/
│   ├── pom.xml
│   ├── README.md
│   └── ...
├── student-crud/             # Frontend Angular (optionnel)
│   ├── src/
│   ├── package.json
│   └── ...
├── .gitignore
└── README.md                  # README principal
```

## Créer un README Principal

Créer un `README.md` à la racine avec:

```markdown
# Workshop 5: Spring Boot REST API with MongoDB

## Description

Application de gestion d'étudiants avec:
- **Backend**: Spring Boot 3.3 + MongoDB
- **Frontend**: Angular 18
- **Database**: MongoDB

## Structure

- `student-api/` - Backend Spring Boot
- `student-crud/` - Frontend Angular

## Prérequis

- Java 17+
- Maven 3.6+
- MongoDB 4.4+
- Node.js 18+
- Angular CLI

## Installation

Voir les README dans chaque dossier:
- `student-api/README.md` - Instructions backend
- `student-crud/README.md` - Instructions frontend

## Auteur

Votre nom

## License

MIT
```

## Commandes Rapides (Résumé)

```powershell
# 1. Initialiser
git init

# 2. Ajouter fichiers
git add .

# 3. Commit
git commit -m "Workshop 5: Spring Boot REST API with MongoDB"

# 4. Ajouter remote (remplacer URL)
git remote add origin https://github.com/USERNAME/REPO_NAME.git

# 5. Pousser
git branch -M main
git push -u origin main
```

## Dépannage

### Erreur: "remote origin already exists"
```powershell
git remote remove origin
git remote add origin https://github.com/USERNAME/REPO_NAME.git
```

### Erreur: "failed to push some refs"
```powershell
git pull origin main --allow-unrelated-histories
git push -u origin main
```

### Changer l'URL du remote
```powershell
git remote set-url origin https://github.com/USERNAME/NEW_REPO_NAME.git
```

## Vérification

Après le push, vérifier sur GitHub:
- Tous les fichiers sont présents
- Le README s'affiche correctement
- La structure des dossiers est correcte





