# Configuration IDE pour le projet Hibernate

## Option 1: IntelliJ IDEA (Recommandé)

### 1. Ouvrir le projet
- Ouvrez IntelliJ IDEA
- Sélectionnez "Open" et choisissez le dossier `tp4`
- IntelliJ détectera automatiquement le fichier `pom.xml` et configurera le projet Maven

### 2. Configuration du SDK
- File → Project Structure → Project
- Sélectionnez Java 11 ou supérieur comme Project SDK
- Si Java n'est pas installé, téléchargez-le depuis [Oracle](https://www.oracle.com/java/technologies/downloads/) ou [OpenJDK](https://adoptium.net/)

### 3. Configuration de la base de données
- View → Tool Windows → Database
- Ajoutez une nouvelle connexion MySQL :
  - Host: localhost
  - Port: 3306
  - Database: hibernate_db
  - Username: root
  - Password: (votre mot de passe MySQL)

### 4. Exécution
- Ouvrez la classe `test.Test`
- Clic droit → Run 'Test.main()'

## Option 2: Eclipse

### 1. Importer le projet
- File → Import → Existing Maven Projects
- Sélectionnez le dossier `tp4`

### 2. Configuration
- Project → Properties → Java Build Path → Libraries
- Ajoutez le JDK 11+ si nécessaire

### 3. Exécution
- Clic droit sur `test.Test` → Run As → Java Application

## Option 3: VS Code

### 1. Extensions nécessaires
- Extension Pack for Java (Microsoft)
- Maven for Java (Microsoft)

### 2. Ouvrir le projet
- File → Open Folder → Sélectionnez le dossier `tp4`

### 3. Exécution
- Ouvrez `test.Test`
- Clic droit → Run Java

## Option 4: Compilation manuelle

Si aucun IDE n'est disponible, utilisez les scripts fournis :

### Windows (PowerShell)
```powershell
.\run_project.ps1
```

### Windows (Command Prompt)
```cmd
compile_and_run.bat
```

### Linux/Mac
```bash
# Installation des dépendances
mkdir -p lib
wget -O lib/hibernate-core-5.6.15.Final.jar https://repo1.maven.org/maven2/org/hibernate/hibernate-core/5.6.15.Final/hibernate-core-5.6.15.Final.jar
wget -O lib/mysql-connector-java-8.0.33.jar https://repo1.maven.org/maven2/mysql/mysql-connector-java/8.0.33/mysql-connector-java-8.0.33.jar
wget -O lib/javax.persistence-api-2.2.jar https://repo1.maven.org/maven2/javax/persistence/javax.persistence-api/2.2/javax.persistence-api-2.2.jar

# Compilation
mkdir -p target/classes
javac -cp "lib/*" -d target/classes src/main/java/entities/*.java src/main/java/dao/*.java src/main/java/services/*.java src/main/java/util/*.java src/main/java/test/*.java

# Exécution
java -cp "target/classes:lib/*" test.Test
```

## Dépannage

### Erreur "Java not found"
- Installez Java JDK 11+ depuis [Oracle](https://www.oracle.com/java/technologies/downloads/) ou [OpenJDK](https://adoptium.net/)
- Ajoutez Java au PATH système

### Erreur "Maven not found"
- Installez Maven depuis [Apache Maven](https://maven.apache.org/download.cgi)
- Ajoutez Maven au PATH système
- Ou utilisez un IDE qui inclut Maven

### Erreur de connexion MySQL
- Vérifiez que MySQL est démarré
- Vérifiez les identifiants dans `hibernate.cfg.xml`
- Vérifiez que la base de données `hibernate_db` existe

### Erreur de compilation
- Vérifiez que Java 11+ est installé
- Vérifiez que toutes les dépendances sont téléchargées
- Utilisez un IDE pour une meilleure gestion des dépendances

