# TP Backend — Student App (Spring Boot + MySQL)

Travail pratique noté (contrôle continu) du module **Développement des Applications BackEnd** — DUT Conception et Développement de Logiciel, Semestre 3, 2026/2027 (Dr S. Riadi).

**Réalisé par :ABDELJALIL AGNI

## Description

API REST de gestion d'étudiants (opérations CRUD), construite en suivant le cours : architecture Controller → Service → Repository, avec persistance des données dans MySQL grâce à Spring Data JPA.

## Technologies

- Java
- Spring Boot (Spring Web, Spring Data JPA)
- MySQL
- Maven (Maven Wrapper inclus : aucune installation de Maven nécessaire)

## Structure du projet

```
student-app/
├── pom.xml
├── mvnw / mvnw.cmd
├── mysql-commands.sql
└── src/main/java/com/example/student_app/
    ├── StudentAppApplication.java   # classe principale
    ├── Student.java                 # entité
    ├── StudentRepository.java       # accès aux données (JpaRepository)
    ├── StudentService.java          # logique métier
    └── StudentController.java       # endpoints REST
```

## Prérequis

- JDK 17 ou plus récent
- MySQL (serveur démarré, port 3306)
- Postman (pour tester l'API)

## Configuration

1. Créer la base de données (voir `mysql-commands.sql`) :
   ```sql
   create database mydatabase;
   ```
2. Ouvrir `src/main/resources/application.properties` et remplacer la valeur de `spring.datasource.password` par votre mot de passe MySQL.

La table est créée automatiquement au démarrage (`spring.jpa.hibernate.ddl-auto=update`).

## Lancer l'application

Windows :

```
mvnw.cmd spring-boot:run
```

L'application démarre sur **http://localhost:8090**.

## Endpoints

| Méthode | URL | Description |
|---|---|---|
| GET | `/students/` | Lister tous les étudiants |
| GET | `/students/{id}` | Obtenir un étudiant par son id |
| POST | `/students/` | Créer un étudiant (corps JSON) |
| PUT | `/students/` | Modifier un étudiant (corps JSON) |
| DELETE | `/students/?id=1` | Supprimer un étudiant |

Exemple de corps JSON pour POST / PUT : à adapter aux attributs de la classe `Student`.

