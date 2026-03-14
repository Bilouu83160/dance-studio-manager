# 💃 Dance Studio Manager
### Mon tout premier projet axé back-end (première API REST) : De l'idée à la réalité

Bienvenue sur mon projet **Dance Studio** ! Il occupe une place particulière pour moi car il s'agit de ma **toute première expérience en développement Backend**. J'ai relevé le défi de passer du simple HTML/CSS à une architecture complète avec Spring Boot, en apprenant la logique métier et la gestion de base de données.

L'objectif ? Créer une solution concrète pour gérer les adhérents d'un studio, de leur inscription jusqu'au suivi automatique de leur abonnement.

## Pourquoi ce projet ?
J'ai conçu cette application pour répondre aux besoins réels d'une structure associative :
- **Centralisation** : Une base de données propre pour ne plus perdre d'informations.
- **Recherche intuitive** : Un moteur de recherche multicritère qui trouve un membre même avec un email partiel.
- **Automatisation** : Le système calcule dynamiquement si l'abonnement est encore valide dès que la fiche est consultée.


### ⚙️ Backend (Apprentissage de Spring Boot 3)
- **Sécurité & Validation** : Mise en place de validations strictes (@Email, @Pattern pour le téléphone, @Size) pour garantir l'intégrité des données.
- **Logique Métier** : Utilisation des hooks JPA (`@PrePersist`, `@PreUpdate`) pour automatiser le statut des membres sans intervention humaine.
- **Persistence** : MySQL avec des requêtes JPQL personnalisées pour des performances optimales.

### Frontend (JavaScript Moderne)
- **Single Page Experience** : Utilisation de la `Fetch API` pour des échanges asynchrones sans rechargement de page.
- **Interface & Design** : Du CSS pur avec **Flexbox** et des **Keyframes** pour une interface fluide et agréable à utiliser.

## Prochaines Étapes (Work in Progress)
Ce projet n'est que le début ! Je prévois déjà de l'améliorer avec des concepts plus avancés :
- **Sécurisation de l'API** : Implémentation de **Spring Security** pour protéger les accès.
- **Authentification** : Mise en place de rôles (Admin / Adhérent) et sécurisation par JWT.
- **Relations Complexes** : Ajout de profils utilisateurs détaillés avec des relations `@OneToMany` et `@ManyToOne` (ex: un adhérent lié à plusieurs factures ou cours).
- **Interface Utilisateur dédiée** : Création d'un espace membre personnalisé.

---
**Bilouu83160.**
*C'est mon premier projet back-end, n'hésitez pas à explorer le code et à me faire vos retours !*