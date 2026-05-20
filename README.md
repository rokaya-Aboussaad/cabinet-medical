# Cabinet Médical — Spring Boot + MySQL

Application simple pour débutants : gestion des médecins, catégories, médicaments et facturation avec PDF.

## Prérequis

1. **Java 17** ou plus — [https://adoptium.net](https://adoptium.net)
2. **MySQL** installé et démarré
3. **Maven** (ou utilisez l’IDE IntelliJ / Eclipse qui inclut Maven)

## Installation MySQL

1. Créez une base (optionnel, l’app peut la créer seule) :
   ```sql
   CREATE DATABASE cabinet_medical;
   ```
2. Modifiez `src/main/resources/application.properties` :
   - `spring.datasource.username` = votre utilisateur MySQL (souvent `root`)
   - `spring.datasource.password` = votre mot de passe

## Lancer l’application

Dans le dossier `cabinet-medical` :

```bash
mvn spring-boot:run
```

Ou lancez la classe `CabinetMedicalApplication` depuis votre IDE.

Ouvrez le navigateur : **http://localhost:8080**

## Fonctionnalités

| Menu | Description |
|------|-------------|
| Médecins | CRUD (nom, catégorie, prix) |
| Catégories | CRUD (Consultation, Scanner, etc.) |
| Médicaments | CRUD (nom, prix) |
| Facturation | Caisse, calcul auto, enregistrement, PDF |

### Facturation (exemple)

1. Ajoutez d’abord un médecin (ex. Dr Ahmed, Consultation, 300 DH).
2. Allez dans **Facturation**.
3. Choisissez catégorie → médecin → quantité → **Ajouter au panier**.
4. Ajoutez des médicaments de la même façon.
5. Cliquez **Enregistrer la facture**, puis **Imprimer PDF**.

## Structure du code (pour apprendre)

```
src/main/java/com/cabinet/
├── model/          → Entités JPA (tables MySQL)
├── repository/     → Accès base de données
├── service/        → Logique métier (facture, PDF)
├── controller/     → Pages web et API
├── dto/            → Objets pour le formulaire de facturation
└── config/         → Données de démarrage (exemples)

src/main/resources/
├── templates/      → Pages HTML (Thymeleaf)
├── static/         → CSS et JavaScript
└── application.properties
```

## Pas d’authentification

Comme demandé, aucun login : un seul utilisateur utilise l’application.

## Dépannage

- **Erreur connexion MySQL** : vérifiez que MySQL tourne et les identifiants dans `application.properties`.
- **Port 8080 occupé** : changez `server.port=8081` dans `application.properties`.
- **Liste médecins vide en facturation** : créez des médecins liés à une catégorie.

Bon apprentissage.
