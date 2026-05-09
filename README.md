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