

# Compte-rendu : TP7 - Validations avancées et détection des conflits

## Objectif

L'objectif de ce TP était de renforcer la robustesse de l'application **IPPlan-Manager** en intégrant des mécanismes de gestion d'erreurs sophistiqués. Il s'agissait de passer d'un simple calculateur à un outil de gestion capable de détecter les erreurs humaines (chevauchements, IP invalides, IDs en double) et les limites techniques (capacité réseau insuffisante).

## Scénarios testés

Nous avons mis en place trois scénarios principaux pour éprouver le système :

1. **Génération et validation normale** : Test de l'algorithme VLSM sur un réseau `/23` pour vérifier que le calcul et la validation passent sans erreur.
2. **Détection de conflit VLAN** : Tentative d'enregistrement de plusieurs VLANs avec le même identifiant (ID 10) pour tester l'exception `ConflitVLANException`.
3. **Vérification de la capacité réseau (Critère spécifique)** : Tentative de génération d'un plan pour des besoins de **352 adresses** dans un réseau de départ de type **/24 (256 adresses)** pour déclencher la `ReseauInsuffisantException`.

## Résultats obtenus

Les résultats ont été concluants et conformes aux attentes :

* **Validation réussie** : Pour le réseau `/23`, le système affiche "Validation terminée : aucun conflit détecté".
* **Conflit VLAN** : Le système a correctement intercepté le doublon et affiché : `Erreur VLAN : l'identifiant 10 est déjà utilisé`.
* **Capacité insuffisante** : Le moteur a bloqué le calcul avant son exécution en signalant : `Reseau insuffisant : Le réseau /24 offre 256 IPs, mais vos besoins demandent 352 IPs`.

## Difficultés rencontrées

* **Gestion des constructeurs** : Adapter les constructeurs de `ResultatVLSM` et `VLAN` pour qu'ils acceptent tous les paramètres nécessaires au rapport final sans créer d'erreurs de compilation.
* **Logique des exceptions** : S'assurer que l'exception de capacité (`ReseauInsuffisantException`) soit lancée **avant** le début du calcul VLSM pour éviter des résultats incohérents.
* **Syntaxe Java** : Résolution des erreurs de portée des blocs `try/catch` et des problèmes de casse (majuscules/minuscules) sur les noms de méthodes.

## Réponses aux questions
1. Pourquoi utiliser des exceptions personnalisées (ex: ConflitVLANException) plutôt que de simples codes d'erreur ou des if/else ?
Les exceptions personnalisées permettent de séparer la logique métier (le calcul) de la gestion des erreurs. Contrairement aux if/else qui alourdissent le code, les exceptions permettent de "remonter" une erreur spécifique à travers plusieurs couches de code jusqu'au bloc catch final, rendant le programme plus clair et plus facile à maintenir.

2. Quel est l'intérêt de trier les besoins par nombre d'hôtes décroissant avant le calcul VLSM ?
Le tri décroissant est la règle d'or du VLSM. Allouer les plus grands sous-réseaux en premier permet de respecter l'alignement des masques de sous-réseaux et d'éviter le gaspillage d'adresses. Si on commençait par les petits besoins, on risquerait de fragmenter l'espace d'adressage et de ne plus pouvoir placer les grands blocs nécessaires.

3. Expliquez la différence entre throw et throws dans votre code.

throw (sans 's') : C'est l'action de lancer l'exception. On l'utilise à l'intérieur d'une méthode pour déclencher l'erreur (ex: throw new ReseauInsuffisantException(...)).

throws (avec 's') : C'est une déclaration dans la signature de la méthode. Elle prévient le reste du programme que cette méthode est "dangereuse" et peut potentiellement renvoyer une erreur que l'appelant devra gérer.

4. Comment la détection de chevauchement de réseaux est-elle techniquement réalisée ?
La détection repose sur une comparaison croisée. Pour chaque paire de réseaux (A et B), on vérifie si l'adresse de début ou de fin du réseau B tombe à l'intérieur de l'intervalle [Début_A, Fin_A]. Si les plages d'adresses s'entrecroisent, une ChevauchementReseauException est levée.

5. Quel est le rôle du mot-clé super(message) dans le constructeur de vos exceptions ?
Le mot-clé super(message) appelle le constructeur de la classe parente Exception. Cela permet de transmettre le message d'erreur personnalisé à la pile système de Java, afin qu'il puisse être récupéré plus tard via la méthode e.getMessage() dans le bloc catch.

6. Pourquoi est-il important de valider la capacité totale du réseau de départ avant de générer le plan ?
C'est une sécurité indispensable pour la cohérence des données. Sans cette validation (via ReseauInsuffisantException), le moteur pourrait générer des adresses qui sortent totalement de la plage autorisée par le masque parent, créant ainsi un plan d'adressage techniquement impossible à implémenter sur des équipements réels.

7. Quel est l'avantage du bloc try-catch pour l'utilisateur final de l'application ?
Pour l'utilisateur, cela transforme un plantage brutal du logiciel en une interface informative. Au lieu que le programme s'arrête avec une erreur incompréhensible, l'utilisateur reçoit un message clair lui expliquant ce qu'il doit corriger (ex: "ID déjà utilisé" ou "Réseau trop petit"), ce qui améliore la fiabilité perçue de l'outil.

8. Dans le GestionnaireVLAN, comment garantissez-vous qu'aucun doublon d'identifiant n'est possible ?
La garantie repose sur une vérification systématique avant chaque ajout. Avant d'insérer un nouveau VLAN dans la liste (ArrayList), on utilise une boucle (ou la méthode equals) pour comparer son ID avec tous les IDs déjà présents. Si une correspondance est trouvée, l'ajout est bloqué par le lancement d'une ConflitVLANException.
