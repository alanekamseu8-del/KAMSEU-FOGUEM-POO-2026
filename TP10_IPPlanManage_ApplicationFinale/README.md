
# RAPPORT DE TP10 : APPLICATION FINALE IPPLAN-MANAGER


## 1. Objectif

L'objectif de ce TP était d'unifier les différents modules développés tout au long du semestre (calcul VLSM, gestion des VLANs, persistance des données) pour créer **IPPlan-Manager**. Cette application console permet de passer d'une liste de besoins en hôtes à un plan d'adressage complet, validé, documenté et sauvegardé automatiquement.

## 2. Organisation du Projet (Architecture)

L'application respecte les principes de la POO avec une séparation claire des responsabilités :

| Package | Rôle |
| --- | --- |
| `ipplanmanager.main` | Point d'entrée de l'application (Classe `Main`). |
| `ipplanmanager.model` | Contient les objets métiers : `BesoinReseau`, `ResultatVLSM`, `VLAN`, `Recommandation`. |
| `ipplanmanager.service` | Logique métier : `MoteurVLSM`, `GestionnaireVLAN`, `MoteurRecommandation`, `ValidateurPlanAdressage`. |
| `ipplanmanager.repository` | Gestion des fichiers : `FichierPlanRepository` (CSV) et `BesoinRepository` (import). |
| `ipplanmanager.exception` | Gestion des erreurs personnalisées : `AdresseIPInvalideException`, `ConflitVLANException`. |
| `ipplanmanager.console` | Gestion des entrées/sorties via la classe `ConsoleService`. |

---

## 3. Scénarios Testés

### Scénario 1 : Campus IRT (Haute densité)

* **Besoins :** ETUDIANTS (500), WIFI_INVITES (200), ENSEIGNANTS (120), SERVEURS (30), LABORATOIRES (60).
* **Observation :** Test de la capacité du moteur à gérer des grands masques (/23) et à ordonner les besoins du plus grand au plus petit.

### Scénario 2 : PME (Taille moyenne)

* **Besoins :** ADMINISTRATION (50), COMPTABILITE (20), WIFI_INVITES (80), SERVEURS (15), VOIP (40).
* **Observation :** Vérification de l'adressage pour des besoins variés et gestion des VLANs par département.

### Scénario 3 : Entreprise Multi-services

* **Besoins :** TECHNIQUE (120), DIRECTION (25), CAMERAS (60), SUPPORT (35), INVITES (100).
* **Observation :** Test de la cohérence du plan et génération des recommandations pour les réseaux sensibles (CAMERAS).

---

## 4. Fichiers Générés (Dossier `/exports`)

Pour chaque exécution, l'application produit deux types de fichiers :

1. **Le Plan CSV (`_plan.csv`)** : Un tableau structuré listant les plages IP, masques et capacités, importable dans Excel.
2. **Le Rapport Technique (`_rapport.txt`)** : Un document texte résumant le projet, les VLANs attribués et les recommandations de sécurité ou d'optimisation.

---

## 5. Difficultés Rencontrées

* **Synchronisation des méthodes :** Adaptation des noms de méthodes entre le `Main` et les services (erreurs de symboles non trouvés).
* **Gestion des Exceptions :** Manipulation des blocs `try-catch` pour éviter que l'application ne crash lors d'une mauvaise saisie.
* **Résidus NetBeans :** Suppression des `UnsupportedOperationException` générées automatiquement par l'IDE qui bloquaient l'exécution.
* **Import CSV :** Liaison avec le `BesoinRepository` du TP9 pour s'assurer que le format des données était compatible.

---

## 6. Réponses aux Questions de Compréhension
Voici les réponses détaillées pour ton fichier **README.md**. Elles sont rédigées pour démontrer une bonne compréhension de l'architecture logicielle et des réseaux au **Dr. YANKAM**.

---

### Réponses aux Questions de Compréhension (README.md)

#### 1. Pourquoi le TP10 représente-t-il une application plus complète que les TPs précédents ?

Le TP10 est l'aboutissement du projet. Contrairement aux TPs précédents qui se concentraient sur des modules isolés (calcul VLSM seul ou gestion de fichiers seule), le TP10 **intègre tous ces composants**. C'est une application "bout-en-bout" qui gère le cycle de vie complet d'un projet réseau : de la saisie des besoins à la production de rapports techniques exportables.

#### 2. Quel est le rôle de la classe ApplicationIPPlanManager ?

C'est la classe **Orchestrateur** (ou Contrôleur). Son rôle est de piloter le flux de l'application. Elle fait le lien entre les différents services (calcul, validation, recommandation) et les données (modèles et fichiers). Elle ne fait pas les calculs elle-même, mais elle appelle les bons objets au bon moment.

#### 3. Pourquoi la classe Main doit-elle rester courte ?

Le `Main` est uniquement le **point d'entrée**. Le garder court permet de respecter le principe de séparation des responsabilités. Si toute la logique était dans le `Main`, le code serait impossible à tester et à maintenir. Une classe `Main` courte permet de lancer l'application en une ligne, laissant toute la logique métier encapsulée dans les services.

#### 4. Pourquoi est-il important de séparer les packages model, service, repository, exception, console et main ?

C'est l'architecture **Multi-couches**. Cette séparation permet :

* **La Maintenance :** Modifier la façon de sauvegarder (repository) sans toucher au calcul (service).
* **La Lisibilité :** On sait exactement où trouver une classe selon sa fonction.
* **La Réutilisabilité :** On peut réutiliser le `MoteurVLSM` dans une application Web ou Mobile sans changer une seule ligne de code.

#### 5. Pourquoi la saisie utilisateur est-elle placée dans ConsoleService ?

Pour isoler l'**Interface Utilisateur (UI)** de la **Logique Métier**. Si demain on décide de remplacer la console par une interface graphique (GUI), on aura juste à remplacer `ConsoleService` sans modifier le moteur de calcul VLSM.

#### 6. Pourquoi faut-il valider l’adresse réseau avant de générer le plan VLSM ?

Parce que le principe du "Garbage In, Garbage Out" s'applique : si l'adresse de départ est invalide (ex: `192.168.1.500`), tous les calculs suivants seront faux. Valider en amont garantit la **cohérence mathématique** du plan d'adressage et évite les erreurs critiques durant le calcul.

#### 7. Pourquoi le moteur de recommandations est-il exécuté après la génération des VLANs ?

Les recommandations techniques se basent souvent sur le résultat final (taille des sous-réseaux, types de services associés aux VLANs). Par exemple, pour recommander une sécurité accrue sur un VLAN "SERVEURS", il faut d'abord que ce VLAN soit créé et que son adressage soit défini.

#### 8. Pourquoi la sauvegarde des résultats rend-elle l’application réellement exploitable ?

Sans sauvegarde, les résultats disparaissent dès que l'on ferme la console. La sauvegarde (CSV/TXT) permet de transmettre le travail à une équipe technique, d'importer les données dans d'autres outils (Excel, simulateurs comme Packet Tracer) ou de garder une trace historique des configurations réseau.

#### 9. Pourquoi le rapport technique est-il important dans un contexte professionnel ?

Dans une entreprise, un ingénieur réseau ne livre pas juste des chiffres. Le rapport technique justifie les choix d'adressage, explique les segmentations VLAN et fournit des **conseils de sécurité (recommandations)**. C'est un document de référence pour l'audit et la maintenance future du réseau.

#### 10. Quelles améliorations pourraient être ajoutées à IPPlan-Manager dans une version future ?

* **Interface Graphique (GUI) :** Utiliser JavaFX ou Swing pour une utilisation plus intuitive.
* **Base de Données :** Remplacer les fichiers CSV par une base SQL (MySQL/PostgreSQL) pour stocker plusieurs projets.
* **Visualisation réseau :** Générer un schéma réseau automatique (topologie) basé sur le plan d'adressage.
* **Vérification de sécurité :** Ajouter un module de détection automatique des ports sensibles pour chaque sous-réseau.

---

---

## 7. Conclusion Personnelle

Ce projet m'a permis de comprendre que la **Programmation Orientée Objet** n'est pas qu'une théorie, mais un outil puissant pour structurer des systèmes complexes. En appliquant la POO aux réseaux, j'ai appris à modéliser des concepts abstraits (comme un masque de sous-réseau ou un VLAN) en objets manipulables. IPPlan-Manager est une preuve concrète que le développement logiciel peut automatiser des tâches réseau fastidieuses et réduire les erreurs humaines.

---