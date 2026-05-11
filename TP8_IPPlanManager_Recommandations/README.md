

# Rapport : TP8 - Moteur de Recommandations (IPPlan-Manager)

## Objectif

L'objectif de ce TP était de transformer notre outil technique de calcul VLSM en un système expert capable d'analyser un plan d'adressage et de proposer des conseils stratégiques (sécurité, performance, évolutivité). Ce projet met l'accent sur le **polymorphisme** et l'**extensibilité** du code.

## Notions étudiées

* **Interfaces Java** : Utilisation de `RegleRecommandation` pour définir un contrat standard.
* **Polymorphisme** : Capacité du moteur à traiter différentes règles sans connaître leur type spécifique.
* **Architecture Découplée** : Séparation de la logique de calcul (VLSM) et de la logique de conseil (Recommandations).
* **Gestion des Exceptions** : Manipulation des erreurs de capacité réseau (`ReseauInsuffisantException`).

## Scénarios testés

Nous avons testé un scénario complexe impliquant des besoins variés pour une infrastructure type :

1. **ADMINISTRATION** : 50 hôtes (Test de la règle de sécurité admin).
2. **WIFI_INVITES** : 120 hôtes (Test de la règle d'isolation WiFi).
3. **SERVEURS** : 20 hôtes (Test de la règle de protection des ressources critiques).
4. **CAMERAS** : 80 hôtes.
5. **VOIP** : 60 hôtes.
*Le réseau de départ utilisé était `192.168.0.0/23` pour garantir une capacité suffisante (510 hôtes).*

## Recommandations obtenues

Le moteur a généré les conseils suivants :

* **Sécurisation Administration** : Restriction d'accès recommandée pour le VLAN ADMINISTRATION.
* **Isolation WiFi** : Conseil de mise en place d'un portail captif et d'une isolation pour WIFI_INVITES.
* **Protection Serveurs** : Recommandation de pare-feu et d'ACLs pour le VLAN SERVEURS.
* **Marge d'évolution faible** : Alerte sur les VLANs dont la capacité réelle est trop proche du besoin initial (ex: si marge < 10 IPs).

## Difficultés rencontrées

* **Incohérence des Signatures** : Erreur de compilation lors de l'appel de `genererPlan` due à l'oubli de l'argument CIDR dans le `Main`.
* **Mise à jour des Constructeurs** : Difficulté à répercuter l'ajout de l'attribut `hotesDemandes` dans la classe `ResultatVLSM` vers le `MoteurVLSM`.
* **Capacité Réseau** : Compréhension de l'erreur "Réseau insuffisant" lorsqu'un masque /24 était utilisé pour plus de 254 hôtes.

## Réponses aux questions
1. Pourquoi avons-nous créé une interface RegleRecommandation au lieu d'une classe simple ?
L'interface permet de définir un contrat. Elle oblige toutes les règles (WiFi, Admin, Marge) à posséder la méthode analyser(). Cela permet au moteur de traiter n'importe quelle règle sans savoir précisément ce qu'elle fait à l'intérieur, garantissant ainsi la flexibilité du système.

2. Expliquez comment le polymorphisme est utilisé dans la méthode analyserVLANs.
Le polymorphisme est appliqué lorsque le moteur parcourt sa liste de règles : for (RegleRecommandation regle : regles). Bien que chaque objet de la liste soit différent (RecommandationWifi, RecommandationGrandVLAN, etc.), Java appelle la version spécifique de la méthode analyser() correspondant à la classe réelle de l'objet.

3. Quel est l'avantage d'ajouter les règles dynamiquement avec ajouterRegle() ?
L'avantage est l'extensibilité (Principe Ouvert/Fermé). Vous pouvez ajouter de nouvelles fonctionnalités (comme la règle d'administration ou de marge) sans jamais modifier le code source de la classe MoteurRecommandation. Le programme est ainsi plus facile à maintenir.

4. Pourquoi la règle RecommandationMargeAdresse nécessite-t-elle l'ajout de hotesDemandes dans ResultatVLSM ?
Parce que le calcul VLSM "arrondit" toujours à la puissance de 2 supérieure (ex: 120 hôtes deviennent un bloc de 128, soit 126 utilisables). Pour savoir s'il reste assez de place pour évoluer, la règle doit comparer la capacité finale (126) au besoin réel de départ (120). Sans stocker le chiffre "120", cette information serait perdue après le calcul.

5. À quoi sert le bloc try-catch dans la classe Main lors de l'appel au moteur VLSM ?
Il sert à gérer la sécurité du réseau. Si la somme des besoins des étudiants, caméras et serveurs dépasse la capacité totale de l'adresse IP fournie (ex: /24), la méthode lève une ReseauInsuffisantException. Le catch permet au programme de ne pas "planter" violemment et d'afficher un message d'erreur clair à l'utilisateur.

6. Quelle est la différence entre la "Capacité" et le "Besoin Initial" dans vos résultats ?
Besoin Initial : C'est le nombre exact d'utilisateurs ou de machines déclarés (ex: 50 pour l'ADMIN).

Capacité : C'est le nombre total d'adresses disponibles dans le sous-réseau créé par le masque (ex: 62 hôtes pour un /26). La capacité est toujours supérieure ou égale au besoin.

7. Comment la règle RecommandationAdministration détecte-t-elle les réseaux sensibles ?
Elle utilise la manipulation de chaînes de caractères (String). En transformant le nom du VLAN en majuscules (toUpperCase()) et en cherchant les mots-clés "ADMIN" ou "ADMINISTRATION" avec la méthode .contains(), elle peut identifier automatiquement les réseaux qui nécessitent une sécurité accrue.

8. Pourquoi est-il important de séparer le MoteurVLSM du MoteurRecommandation ?
C'est le principe de responsabilité unique. Le MoteurVLSM s'occupe uniquement des mathématiques binaires et de l'adressage IP. Le MoteurRecommandation s'occupe de l'analyse métier et du conseil. Cette séparation permet de tester ou de modifier l'un sans risquer de casser l'autre


### Résultat du test (Visualisation attendue) :

> **===== RAPPORT DE RECOMMANDATIONS RÉSEAU =====**
> [SÉCURITÉ] VLAN ADMINISTRATION : Limiter l'accès aux administrateurs réseau.
> [SÉCURITÉ] VLAN WIFI_INVITES : Isoler ce réseau des ressources internes.
> [ÉVOLUTION] VLAN SERVEURS : Marge faible détectée (Ex: 12 adresses restantes).
> **BUILD SUCCESSFUL**