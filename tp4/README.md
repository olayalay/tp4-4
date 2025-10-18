# TP Hibernate - Gestion de Machines et Salles

Ce projet est un exemple d'utilisation d'Hibernate avec MySQL pour la gestion de machines et de salles.

## Structure du Projet

```
hibernate1/
├── src/
│   └── main/
│       ├── java/
│       │   ├── dao/
│       │   │   └── IDao.java              # Interface générique pour les opérations CRUD
│       │   ├── entities/
│       │   │   ├── Machine.java           # Entité Machine
│       │   │   └── Salle.java             # Entité Salle
│       │   ├── services/
│       │   │   ├── MachineService.java    # Service pour la gestion des machines
│       │   │   └── SalleService.java      # Service pour la gestion des salles
│       │   ├── test/
│       │   │   └── Test.java              # Classe de test principale
│       │   └── util/
│       │       └── HibernateUtil.java     # Utilitaire pour la configuration Hibernate
│       └── resources/
│           └── hibernate.cfg.xml          # Configuration Hibernate
├── pom.xml                                # Configuration Maven
└── README.md                              # Ce fichier
```

## Prérequis

- Java 11 ou supérieur
- Maven 3.6 ou supérieur
- MySQL 8.0 ou supérieur
- IDE (IntelliJ IDEA, Eclipse, VS Code, etc.)

## Configuration

### 1. Base de données MySQL

Créez une base de données MySQL :

```sql
CREATE DATABASE hibernate_db;
USE hibernate_db;
```

### 2. Configuration Hibernate

Modifiez le fichier `src/main/resources/hibernate.cfg.xml` selon votre configuration MySQL :

```xml
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/hibernate_db</property>
<property name="hibernate.connection.username">votre_utilisateur</property>
<property name="hibernate.connection.password">votre_mot_de_passe</property>
```

## Compilation et Exécution

### 1. Compilation avec Maven

```bash
mvn clean compile
```

### 2. Exécution des tests

```bash
mvn exec:java -Dexec.mainClass="test.Test"
```

Ou directement avec Java :

```bash
java -cp target/classes:target/dependency/* test.Test
```

## Fonctionnalités

### Entités

- **Salle** : Représente une salle avec un code unique et un type
- **Machine** : Représente une machine avec une référence unique, une marque et un prix
- **Relation** : Une salle peut contenir plusieurs machines (One-to-Many)

### Opérations CRUD

Chaque service implémente l'interface `IDao` qui fournit :
- `create()` : Création d'une nouvelle entité
- `findById()` : Recherche par ID
- `findAll()` : Récupération de toutes les entités
- `update()` : Mise à jour d'une entité
- `delete()` : Suppression d'une entité
- `count()` : Comptage des entités

### Recherches spécialisées

- **SalleService** :
  - `findByCode()` : Recherche par code
  - `findByType()` : Recherche par type

- **MachineService** :
  - `findByReference()` : Recherche par référence
  - `findByMarque()` : Recherche par marque
  - `findBySalle()` : Recherche par salle
  - `findByPrixRange()` : Recherche par fourchette de prix

## Exemple d'utilisation

```java
// Création des services
SalleService salleService = new SalleService();
MachineService machineService = new MachineService();

// Création d'une salle
Salle salle = new Salle("S001", "Laboratoire");
salleService.create(salle);

// Création d'une machine
Machine machine = new Machine("REF001", "Dell", 1500.0, salle);
machineService.create(machine);

// Recherche
List<Salle> salles = salleService.findAll();
List<Machine> machines = machineService.findByMarque("Dell");
```

## Tables générées

Hibernate créera automatiquement les tables suivantes :

- `salles` : id_salle, code, type
- `machines` : id_machine, reference, marque, prix, id_salle

## Notes importantes

- Le projet utilise Hibernate 5.6.15 avec JPA annotations
- La configuration `hibernate.hbm2ddl.auto` est définie sur `update` pour créer/mettre à jour les tables automatiquement
- Les relations sont configurées avec lazy loading pour optimiser les performances
- Toutes les opérations de base de données sont gérées avec des transactions

## Dépannage

1. **Erreur de connexion MySQL** : Vérifiez que MySQL est démarré et que les identifiants sont corrects
2. **Erreur de compilation** : Assurez-vous que Java 11+ et Maven sont installés
3. **Tables non créées** : Vérifiez que la base de données existe et que les permissions sont correctes
