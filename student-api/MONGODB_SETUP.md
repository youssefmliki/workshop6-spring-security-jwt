# Guide d'Installation et Configuration MongoDB

## Installation MongoDB

### Windows

#### Méthode 1: Installation via Installer (Recommandé)

1. **Télécharger MongoDB Community Server**
   - Aller sur: https://www.mongodb.com/try/download/community
   - Version: MongoDB Community Server
   - Platform: Windows
   - Package: MSI
   - Cliquer sur **Download**

2. **Installer MongoDB**
   - Exécuter le fichier `.msi` téléchargé
   - Choisir **Complete** installation
   - Cocher **Install MongoDB as a Service**
   - Cocher **Run service as Network Service user**
   - Cocher **Install MongoDB Compass** (GUI recommandé)
   - Cliquer sur **Install**

3. **Vérifier l'Installation**
   - MongoDB démarre automatiquement comme service Windows
   - Vérifier dans **Services** (services.msc) que "MongoDB" est en cours d'exécution

#### Méthode 2: Installation Manuelle

1. **Télécharger et Extraire**
   ```bash
   # Télécharger depuis https://www.mongodb.com/try/download/community
   # Extraire dans C:\Program Files\MongoDB\Server\{version}\
   ```

2. **Créer le Dossier de Données**
   ```bash
   mkdir C:\data\db
   ```

3. **Démarrer MongoDB**
   ```bash
   cd "C:\Program Files\MongoDB\Server\{version}\bin"
   mongod.exe --dbpath "C:\data\db"
   ```

### Linux (Ubuntu/Debian)

```bash
# Importer la clé publique
wget -qO - https://www.mongodb.org/static/pgp/server-7.0.asc | sudo apt-key add -

# Ajouter le repository
echo "deb [ arch=amd64,arm64 ] https://repo.mongodb.org/apt/ubuntu jammy/mongodb-org/7.0 multiverse" | sudo tee /etc/apt/sources.list.d/mongodb-org-7.0.list

# Mettre à jour et installer
sudo apt-get update
sudo apt-get install -y mongodb-org

# Démarrer MongoDB
sudo systemctl start mongod
sudo systemctl enable mongod
```

### macOS

```bash
# Utiliser Homebrew
brew tap mongodb/brew
brew install mongodb-community
brew services start mongodb-community
```

## Vérification de l'Installation

### Vérifier que MongoDB est en cours d'exécution

#### Windows:
```bash
# Vérifier le service
sc query MongoDB

# Ou dans Services (services.msc)
# Chercher "MongoDB" et vérifier qu'il est "Running"
```

#### Linux/macOS:
```bash
# Vérifier le statut
sudo systemctl status mongod
# ou
brew services list
```

### Tester la Connexion

```bash
# Ouvrir MongoDB Shell
mongosh

# Ou ancienne version:
mongo
```

Si la connexion réussit, vous verrez:
```
Current Mongosh Log ID: ...
Connecting to: mongodb://127.0.0.1:27017/?directConnection=true&serverSelectionTimeoutMS=2000
Using MongoDB: 7.0.x
Using Mongosh: 1.x.x
```

## Configuration de la Base de Données

### Créer la Base de Données (Automatique)

La base de données `studentsdb` sera créée automatiquement lors de la première connexion de l'application Spring Boot.

### Créer Manuellement (Optionnel)

```bash
# Ouvrir MongoDB Shell
mongosh

# Créer et utiliser la base de données
use studentsdb

# Vérifier
show dbs
```

### Vérifier les Collections

```bash
# Dans mongosh
use studentsdb
show collections
# Devrait afficher "students" après la première insertion
```

## MongoDB Compass (GUI - Recommandé)

### Installation

1. **Télécharger MongoDB Compass**
   - https://www.mongodb.com/products/compass
   - Installer l'application

2. **Se Connecter**
   - Ouvrir MongoDB Compass
   - URI de connexion: `mongodb://localhost:27017`
   - Cliquer sur **Connect**

3. **Explorer la Base de Données**
   - Sélectionner `studentsdb`
   - Voir la collection `students`
   - Visualiser les documents

## Configuration pour Spring Boot

### Fichier application.properties

Le fichier est déjà configuré dans le projet:
```properties
spring.data.mongodb.uri=mongodb://localhost:27017/studentsdb
spring.data.mongodb.database=studentsdb
```

### Connexion avec Authentification (Optionnel)

Si vous voulez ajouter une authentification:

1. **Créer un Utilisateur**
```bash
mongosh
use admin
db.createUser({
  user: "studentuser",
  pwd: "studentpass",
  roles: [{ role: "readWrite", db: "studentsdb" }]
})
```

2. **Mettre à jour application.properties**
```properties
spring.data.mongodb.uri=mongodb://studentuser:studentpass@localhost:27017/studentsdb
```

## Commandes MongoDB Utiles

### Dans MongoDB Shell (mongosh)

```bash
# Se connecter
mongosh

# Lister les bases de données
show dbs

# Utiliser une base de données
use studentsdb

# Lister les collections
show collections

# Voir tous les étudiants
db.students.find()

# Voir un étudiant formaté
db.students.find().pretty()

# Compter les étudiants
db.students.countDocuments()

# Supprimer tous les étudiants
db.students.deleteMany({})

# Supprimer un étudiant par ID
db.students.deleteOne({_id: ObjectId("...")})
```

## Dépannage

### MongoDB ne démarre pas

**Windows:**
```bash
# Vérifier les logs
# C:\Program Files\MongoDB\Server\{version}\log\mongod.log

# Redémarrer le service
net stop MongoDB
net start MongoDB
```

**Linux:**
```bash
# Vérifier les logs
sudo tail -f /var/log/mongodb/mongod.log

# Redémarrer
sudo systemctl restart mongod
```

### Port 27017 déjà utilisé

```bash
# Windows: Trouver le processus
netstat -ano | findstr :27017

# Linux/macOS
lsof -i :27017

# Tuer le processus si nécessaire
```

### Erreur de Permissions

**Windows:**
- Vérifier que le dossier `C:\data\db` existe
- Vérifier les permissions d'écriture

**Linux:**
```bash
sudo chown -R mongodb:mongodb /var/lib/mongodb
sudo chmod -R 755 /var/lib/mongodb
```

### Connexion Refusée

1. Vérifier que MongoDB est en cours d'exécution
2. Vérifier le firewall (port 27017)
3. Vérifier l'URI dans `application.properties`

## Test de Connexion depuis Spring Boot

Lorsque vous démarrez l'application Spring Boot, vous devriez voir dans les logs:

```
MongoDB connection successful
```

Si vous voyez des erreurs de connexion, vérifiez:
- MongoDB est démarré
- L'URI est correcte
- Le port 27017 est accessible

## Sauvegarde et Restauration (Optionnel)

### Sauvegarder
```bash
mongodump --db=studentsdb --out=/backup/path
```

### Restaurer
```bash
mongorestore --db=studentsdb /backup/path/studentsdb
```

## Ressources

- Documentation MongoDB: https://docs.mongodb.com/
- MongoDB University: https://university.mongodb.com/
- MongoDB Compass: https://www.mongodb.com/products/compass





