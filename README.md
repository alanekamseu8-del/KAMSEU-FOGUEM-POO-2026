<<<<<<< HEAD
# TP2 : Encapsulation et Validation - IPPlan-Manager

## 1. Objectifs du TP
Sécuriser les données du projet en utilisant l'encapsulation pour éviter les informations réseau incohérentes.

## Notions étudiées
private : C'est un modificateur d'accès qui rend les attributs d'une classe invisibles pour les autres classes. Cela force l'utilisateur à passer par des méthodes autorisées pour lire ou modifier les données.

Getters (Accesseurs) : Ce sont des méthodes publiques qui permettent de lire la valeur d'un attribut privé. Ils commencent généralement par get (ex: getValeur()).

Setters (Mutateurs) : Ce sont des méthodes publiques qui permettent de modifier la valeur d'un attribut privé. Ils sont essentiels pour contrôler la qualité des données avant de les enregistrer.

Validation : C'est la logique ajoutée à l'intérieur des setters pour vérifier si une donnée est correcte (ex: vérifier qu'une IP n'est pas vide ou qu'un masque CIDR est compris entre 0 et 32).

this : Ce mot-clé fait référence à l'objet actuel. Il permet de lever l'ambiguïté lorsque le nom d'un paramètre est identique au nom d'un attribut de la classe (ex: this.valeur = valeur;).

## Tests réalisés
Validation des adresses IP : Test d'instanciation avec une valeur null. Le setter a détecté l'erreur et a attribué la valeur par défaut 0.0.0.0.

Contrôle du masque CIDR : Test d'un réseau avec un masque de 45. Le programme a automatiquement corrigé cette valeur à 24.

Modification par Setters : Après avoir créé un équipement, nous avons modifié son nom et son type via les setters pour vérifier que la mise à jour fonctionne correctement.

Détection d'adresse locale : Test de la méthode estAdresseLocale() avec une IP en 192.168.1.1 (retourne true) et une IP en 8.8.8.8 (retourne false).

## Difficultés rencontrées
Gestion des valeurs par défaut : S'assurer que chaque classe propose une solution de repli cohérente lorsque l'utilisateur saisit une donnée erronée.

Interdépendance des objets : Bien manipuler l'objet InterfaceReseau à l'intérieur de la classe Equipement tout en respectant l'encapsulation de chaque niveau.

## Réponses aux questions de compréhension 

1)Pourquoi private ? Pour protéger les données contre des modifications directes incohérentes.

2)Public vs Privé : Un attribut public est accessible partout, un privé seulement dans sa propre classe.

3)Getters/Setters : Permettent de lire et modifier les données tout en les contrôlant via des validations.

4)Importance des validations : Évite les erreurs de configuration réseau (IP invalides, masques impossibles).

5)Rôle de this : Désigne l'instance courante et différencie les attributs des paramètres de même nom.

6)Appel des setters dans le constructeur : Garantit que les données sont validées dès la création de l'objet.

7)Validation du masque : Crucial car un masque IPv4 ne peut pas techniquement dépasser 32 bits.

8)Sécurité : L'encapsulation limite les bugs en contrôlant strictement les points d'entrée des données.
=======


#TP1 - IPPlan-Manager 

##Objectif du TP 

Ce TP permet de découvrir les premières classes Java du projet IPPlan-Manager, qui a pour but d'aider un administrateur à préparer un plan d'adressage réseau.

##Classes créées 

Les classes suivantes ont été développées pour représenter les entités du réseau:


AdresseIP : Stocke l'adresse IPv4 sous forme de texte.

 
ReseauIP : Définit un réseau par son adresse, son masque CIDR et une description.



InterfaceReseau : Représente une interface physique ou logique (nom, IP, état).



Equipement : Modélise un matériel réseau (routeur, switch, PC) possédant une interface.


Main : Classe principale servant à tester l'instanciation des objets.



##Travail réalisé 

Conformément aux instructions de la section 13, j'ai complété le programme en ajoutant:

1.Un deuxième réseau : Mise en place d'un réseau WiFi invité.


2.Nouveaux équipements: Instanciation d'un Switch et d'un Point d'accès WiFi.


3.Tests d'interfaces: Création d'une interface inactive et d'une interface **sans adresse IP** pour vérifier la robustesse des méthodes d'affichage.


4.Affichage exhaustif: Tous les objets créés sont listés dans la console avec leurs détails respectifs.



##Réponses aux questions 

1. L'utilisation d'une classe permet de respecter le principe d'encapsulation. Cela permet d'ajouter ultérieurement des méthodes de validation (vérifier le format IPv4) ou de calcul sans modifier le reste du code.

2. Une classe est un modèle ou un plan de construction (le code source), tandis qu'un **objet** est une instance concrète et réelle créée en mémoire à partir de ce modèle.

3. Le rôle du constructeur est d'initialiser les attributs d'un objet au moment précis de sa création avec le mot-clé `new`.

4.Cela modélise une relation de composition : une interface réseau possède physiquement une adresse IP. Cela permet à l'interface d'utiliser les fonctionnalités de la classe `AdresseIP`.

5.Un équipement réseau communique via une interface. Cette structure permet à l'équipement de déléguer la gestion de sa connectivité à l'objet `InterfaceReseau.

6 La limite principale est qu'un équipement ne peut posséder qu'une seule interface réseau à la fois (`interfacePrincipale`), alors que dans la réalité, un routeur ou un serveur peut en avoir plusieurs.

7.Elle ne contient pas encore la logique algorithmique nécessaire pour effectuer des calculs de sous-réseaux, valider les masques ou générer des plages d'adresses utilisables.
>>>>>>> 5e49eeb3fe5dc9c748ad99624924cb3c22fe6471
