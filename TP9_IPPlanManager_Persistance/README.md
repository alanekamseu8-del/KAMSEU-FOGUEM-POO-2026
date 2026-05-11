
# Compte-rendu : TP9 - Persistance et organisation professionnelle


## 1. Objectif

L'objectif de ce TP était de structurer l'application **IPPlan-Manager** selon une architecture professionnelle en utilisant des **packages** et de mettre en œuvre la **persistance des données**. Il s'agissait de passer d'une exécution volatile à un système capable de lire des besoins réseau depuis des fichiers CSV et de générer des rapports complets exploitables.

## 2. Notions étudiées

* **Architecture en packages :** Séparation des responsabilités (`model`, `service`, `repository`, `exception`, `main`).
* **Pattern Repository :** Centralisation de la logique d'accès aux données (lecture/écriture CSV).
* **Pattern Service :** Isolation de la logique métier (calcul VLSM, moteur de recommandation).
* **Gestion des flux (I/O) :** Utilisation de `BufferedReader` et `BufferedWriter` pour manipuler les fichiers textes.
* **Gestion des exceptions :** Propagation et capture des erreurs personnalisées (`ReseauInsuffisantException`, `ConflitVLANException`).

## 3. Fichiers utilisés

### Fichiers d'entrée

* `exports/besoins.csv` : Liste initiale des besoins.
* `exports/besoins_pme.csv` : Liste des besoins pour le scénario de test PME (générée dynamiquement).

### Fichiers générés (Scénario PME)

* `exports/plan_pme.csv` : Le plan d'adressage calculé (Adresse, Masque, Plage IP).
* `exports/vlans_pme.csv` : Liste des VLANs configurés avec leurs ID.
* `exports/recom_pme.txt` : Liste des alertes de sécurité et optimisations.
* `exports/rapport_pme.txt` : Synthèse complète du projet.

## 4. Scénarios testés

### Scénario "PME"

Nous avons testé la robustesse du système avec les données suivantes :

* **ADMINISTRATION** (50 hôtes), **COMPTABILITE** (20 hôtes), **WIFI_INVITES** (80 hôtes), **SERVEURS** (15 hôtes), **VOIP** (40 hôtes).
* **Résultat :** Le système a correctement trié les réseaux par taille décroissante. Le `WIFI_INVITES` a obtenu un bloc `/25` et a déclenché une recommandation de sécurité spécifique.

## 5. Difficultés rencontrées

1. **Visibilité entre packages :** Lors du passage aux packages, plusieurs classes n'étaient plus visibles. J'ai dû ajouter les mots-clés `public` et importer explicitement les classes dans le `Main`.
2. **Gestion de l'en-tête CSV :** Lors de la lecture du fichier, la première ligne (Nom;NombreHotes) provoquait une erreur de conversion (`NumberFormatException`). J'ai résolu cela en ajoutant un `reader.readLine()` initial pour sauter l'en-tête.
3. **Encodage des caractères :** Certains accents ne s'affichaient pas correctement dans la console NetBeans, ce qui a nécessité une vérification de l'encodage UTF-8 du projet.

## 6. Réponses aux questions

 1. Qu’est-ce que la persistance des données ?

La **persistance** est la capacité des données à survivre après l'arrêt du programme. Sans persistance, toutes les informations (besoins saisis, calculs VLSM) sont stockées en mémoire vive (RAM) et disparaissent dès que l'on ferme l'application. En utilisant des fichiers (ou une base de données), on rend les données "persistantes" sur le disque dur.

2. Pourquoi une application professionnelle doit-elle sauvegarder ses résultats ?

Une application professionnelle doit sauvegarder ses résultats pour :

* **La traçabilité :** Garder un historique des plans d'adressage générés.
* **Le partage :** Transmettre les résultats à d'autres services ou techniciens.
* **La reprise :** Pouvoir recharger un travail en cours sans tout recommencer.
* **L'archivage légal :** Documenter l'état du réseau à un instant T.

3. Quelle est la différence entre un fichier CSV et un rapport texte ?

* **Fichier CSV (Comma-Separated Values) :** C'est un format **structuré** destiné à être lu par des machines ou des logiciels (Excel, bases de données). Il sert à stocker des données brutes.
* **Rapport Texte (.txt) :** C'est un format **non structuré** (ou semi-structuré) destiné à être lu par des humains. Il contient des phrases, une mise en forme et des explications que le CSV ne possède pas.

 4. Pourquoi a-t-on créé un package `repository` ?

Le package `repository` sert à **isoler la source des données**. Son rôle unique est de lire et d'écrire (la persistance). Cela permet de changer de support de stockage (passer du CSV à une base de données SQL par exemple) sans jamais avoir à modifier le reste du code de l'application.

5. Pourquoi a-t-on créé un package `service` ?

Le package `service` contient la **logique métier** (les "cerveaux" de l'application). C'est ici que se font les calculs mathématiques du VLSM et les analyses de sécurité. En isolant ces traitements, on s'assure qu'ils sont indépendants de l'affichage (IHM) et du stockage.

6. Pourquoi ne faut-il pas écrire tout le code dans la classe `Main` ?

Écrire tout dans le `Main` crée un code dit "plat" ou "monolithique" qui est :

* **Illisible :** Trop de lignes au même endroit.
* **Difficile à tester :** On ne peut pas tester le calcul VLSM sans lancer toute l'application.
* **Fragile :** Une petite modification à un endroit peut casser tout le système.
* **Non réutilisable :** On ne peut pas appeler une fonction spécifique depuis une autre classe.

 7. Pourquoi le fichier `besoins.csv` rend-il l’application plus flexible ?

Il apporte de la **flexibilité** car l'utilisateur peut modifier les besoins du réseau (ajouter des départements ou changer le nombre d'hôtes) simplement en modifiant un fichier texte, **sans avoir besoin de recompiler le code Java** ou d'être un développeur. L'application devient un outil universel.

8. Pourquoi la séparation en packages améliore-t-elle la maintenabilité du projet ?

La séparation en packages améliore la maintenabilité car :

* **Localisation des erreurs :** Si un calcul est faux, on sait qu'il faut regarder dans `service`. Si un fichier ne s'ouvre pas, c'est dans `repository`.
* **Travail en équipe :** Plusieurs développeurs peuvent travailler sur différents packages en même temps sans se gêner.
* **Évolutivité :** On peut ajouter de nouvelles fonctionnalités (ex: un nouveau type de rapport) en ajoutant simplement une classe dans le package concerné, sans risquer de déstabiliser les autres parties du projet.