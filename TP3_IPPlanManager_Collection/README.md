

TP3 : Gestion des réseaux, sous-réseaux et collections d'objets 

## Objectifs du TP

L'objectif principal de ce TP est d'introduire deux notions fondamentales de la Programmation Orientée Objet (POO) : les **relations entre objets** (composition) et les **collections**.

À la fin de ce TP, je suis capable de :
 Comprendre et implémenter la notion de composition.


 Utiliser la collection **ArrayList** pour stocker des objets.


Parcourir une liste d'objets à l'aide d'une **boucle for-each**.


 Rechercher dynamiquement un objet dans une collection.



## Notions étudiées

* 
**Composition :** Un objet peut contenir d'autres objets (ex: une Infrastructure contient des équipements).


* 
**ArrayList :** Utilisation de `java.util.ArrayList` pour gérer des listes dynamiques.


* 
**Relations entre objets :** Création de liens entre `Equipement`, `InterfaceReseau` et `SousReseau`.



## Tests réalisés


Création d'infrastructure :** Instanciation d'une infrastructure complète avec plusieurs sous-réseaux (ADMIN, TECH, WiFi).

Gestion des interfaces :** Ajout de plusieurs interfaces réseau (eth0, eth1, Gigabit) à un même équipement.


Recherche d'équipement :** Test de la méthode `rechercherEquipement()` pour vérifier si un appareil existe dans la liste.


Affichage global :** Vérification que tous les éléments s'affichent correctement via la méthode `afficher()` de la classe principale.



## Difficultés rencontrées


* Gestion des erreurs de syntaxe lors de l'utilisation des boucles sur les listes.
* Compréhension de l'instanciation des listes dans le constructeur pour éviter les erreurs de type `NullPointerException`.
* Placement correct des méthodes à l'intérieur des accolades de la classe.

## Réponses aux questions (Section 16)

1. Composition : C'est une relation où un objet possède d'autres objets comme membres.
2. ArrayList :Utilisée pour sa flexibilité et sa capacité à s'agrandir automatiquement.
3. Variable vs Collection : Une variable stocke un seul élément ; une collection en stocke plusieurs.
4. Interfaces multiples : Indispensable pour permettre à un équipement de communiquer sur plusieurs réseaux (ex: un routeur).
5. Sous-réseaux :Utilisés pour segmenter le trafic, améliorer la sécurité et l'organisation.
6. Boucle for-each :Sert à parcourir chaque élément d'une liste de manière simple et lisible.
7. InfrastructureReseau : Elle centralise toute la logique du réseau en un seul point.
8. Collections indispensable : Elles permettent de gérer des volumes de données imprévisibles et dynamiques.

