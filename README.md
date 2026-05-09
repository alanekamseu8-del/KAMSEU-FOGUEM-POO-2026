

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