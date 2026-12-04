# Application en couches : Gestion d'etudiants avec Spring Boot

## 2. Student information

- Student name : Firas Trabelsi

## 3. Project description

Cette application propose une API REST pour gérer une liste d'etudiants en mémoire. Elle illustre la séparation entre les couches modèle, dépôt, service et contrôleur.

## 4. Technologies

- Java 17
- Spring Boot
- Spring Web
- Maven

## 5. Application launch

```bash
./mvnw spring-boot:run
```

## 6. Application architecture

```text
Client (Postman)
      |
      v
Controller
      |
      v
Service
      |
      v
Repository
      |
      v
In-memory List
```

- **Controller** : reçoit les requêtes HTTP et retourne les réponses HTTP.
- **Service** : contient la logique métier et valide les informations.
- **Repository** : conserve les étudiants dans une liste Java en mémoire.
- **Model** : représente les données d'un étudiant.

## 7. REST API documentation

| Method | Endpoint                              | Description              | Status codes |
| ------ | ------------------------------------- | ------------------------ | ------------ |
| GET    | `/api/etudiants`                      | List all students        | 200          |
| GET    | `/api/etudiants?filiere=Informatique` | Filter by field of study | 200          |
| GET    | `/api/etudiants/{id}`                 | Retrieve a student       | 200, 404     |
| POST   | `/api/etudiants`                      | Create a student         | 201, 400     |
| DELETE | `/api/etudiants/{id}`                 | Delete a student         | 204, 404     |

## 8. Why constructor injection?

1. Les dépendances sont explicitement déclarées dans le constructeur.
2. Une dépendance requise ne peut pas être omise lors de la construction de l'objet.
3. L'injection par constructeur facilite les tests unitaires en permettant de fournir directement les dépendances.
4. Les dépendances peuvent être déclarées avec le mot clé `final`.
5. Elle évite l'injection sur les champs et réduit le couplage entre les classes.

## 9. Conclusion

Ce TP permet de comprendre une architecture en couches et l'injection de dépendances avec Spring Boot. Il montre aussi comment relier des services REST aux composants Spring tout en séparant clairement les responsabilités.
