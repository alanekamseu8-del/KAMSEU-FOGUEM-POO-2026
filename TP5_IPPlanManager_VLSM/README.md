
TP5 – Moteur VLSM 

## Objectif

Développer un moteur VLSM capable de proposer automatiquement un plan d'adressage à partir des besoins exprimés.

## Notions étudiées

VLSM, tri de collections, classe de service métier, calcul CIDR, conversion IP-entier, génération automatique de sous-réseaux .

## Scénarios testés

1. Scénario Standard** : 120 (TECH), 80 (WIFI), 50 (ADMIN), 20 (SERVEURS), 10 (DIRECTION) .


2. Petite Entreprise** : 40 (WIFI_INVITES), 40 (LABO), 25 (ADMIN), 12 (COMPTA), 8 (SERVEURS) .


3. Campus** : 500 (ETUDIANTS), 200 (WIFI_PUBLIC), 120 (PERSONNEL), 60 (LABO), 40 (ADMIN) .



## Résultats obtenus

Les plans d'adressage générés respectent la hiérarchie des besoins : les plus grands réseaux sont placés en début de plage (ex: /25 pour 120 hôtes) et les adresses réseau avancent sans chevauchement .

## Difficultés rencontrées

* Manipulation des décalages de bits (opérateurs `<<` et `>>>`) pour le calcul du masque décimal.


* Logique de tri décroissant avec l'interface `Comparator` .


* Gestion de l'incrémentation des adresses IP en passant par le format entier .



Réponses aux questions 

1. **Pourquoi le VLSM permet-il d'économiser les adresses IP ?**
Il permet d'attribuer à chaque besoin le plus petit sous-réseau capable de le contenir au lieu d'utiliser des masques de taille fixe, évitant ainsi de gaspiller des adresses inutilisées.


2. **Pourquoi faut-il traiter les plus grands besoins en premier ?**
Pour éviter de fragmenter l'espace d'adressage disponible, ce qui pourrait empêcher de placer correctement les réseaux de grande taille plus tard .


3. **Quelle est la différence entre un besoin réseau et un résultat VLSM ?**
Le besoin est l'exigence initiale de l'utilisateur (nom et nombre d'hôtes), alors que le résultat est la solution technique calculée par le moteur (IP, CIDR, masque, capacité).


4. **Pourquoi la classe MoteurVLSM est-elle une classe de service métier ?**
Parce qu'elle ne sert pas seulement à stocker des données mais applique une logique métier (algorithme de calcul et de tri) pour transformer des entrées en résultats .


5. **Pourquoi transforme-t-on une adresse IP en entier pour certains calculs ?**
Pour faciliter les calculs mathématiques, notamment pour ajouter la taille d'un bloc à une adresse afin de trouver l'adresse du sous-réseau suivant.


6. **Quel est le rôle de la méthode calculerCidrPourHotes() ?**
Elle cherche automatiquement le masque CIDR le plus petit (le plus économe) capable de supporter le nombre d'hôtes demandé .


7. **Pourquoi une adresse de réseau et une adresse de broadcast ne sont-elles pas attribuées aux machines ?**
L'adresse réseau identifie le groupe d'hôtes et l'adresse de broadcast est réservée à la diffusion de messages à tout le réseau. Elles ont des rôles protocolaires réservés.


8. **Pourquoi le moteur VLSM représente-t-il une étape importante dans le projet IPPlan-Manager ?**
C'est le cœur technique qui permet à l'application de passer d'un simple stockage d'informations à un véritable outil capable de concevoir automatiquement des plans d'adressage optimisés.