# TP6 - VLAN et segmentation logique

## Objectif
L'objectif de ce TP est de mettre en place la gestion des VLANs au sein du projet IPPlan-Manager afin d'assurer une segmentation logique du réseau. Il s'agit d'associer automatiquement les sous-réseaux générés par le moteur VLSM à des entités VLAN cohérentes pour isoler les flux et améliorer la sécurité

## Notions étudiées
* **Segmentation logique** : Découpage d'une infrastructure physique en plusieurs réseaux virtuels indépendants
* **VLAN (Virtual Local Area Network)** : Utilisation de la norme IEEE 802.1Q pour l'identification des réseaux
* **Gestionnaires métier** : Création de la classe `GestionnaireVLAN` pour centraliser les opérations de gestion (ajout, recherche, filtrage)
***Collections** : Utilisation intensive de `ArrayList` pour stocker et manipuler dynamiquement les objets VLAN
***Associations entre objets** : Relation entre la classe `VLAN` et `ResultatVLSM`

## Scénarios testés
1. **Scénario Technique ** : Segmentation d'un réseau pour les services TECHNIQUE (120 hôtes), WIFI (80), ADMINISTRATION (50) et SERVEURS (20)
2. **Scénario Université** : Configuration d'une infrastructure académique avec des besoins plus larges : ETUDIANTS (500 hôtes), WIFI_PUBLIC (200), ENSEIGNANTS (120), LABORATOIRES (60) et SERVEURS (30)

## Résultats obtenus
Pour le scénario Université, le système a généré les VLANs suivants :
* **VLAN 10 (ETUDIANTS)** : Capacité de 510 hôtes (Masque /23)
* **VLAN 20 (WIFI_PUBLIC)** : Capacité de 254 hôtes (Masque /24)
* **VLAN 30 (ENSEIGNANTS)** : Capacité de 126 hôtes (Masque /25)
* **VLAN 40 (LABORATOIRES)** : Capacité de 62 hôtes (Masque /26)
* **VLAN 50 (SERVEURS)** : Capacité de 30 hôtes (Masque /27)

## Difficultés rencontrées
* **Association automatique** : La difficulté principale résidait dans le passage des résultats bruts du moteur VLSM vers la structure d'objets VLAN tout en incrémentant correctement les IDs
* **Gestion des capacités** : S'assurer que le filtrage des "VLANs critiques" (> 100 hôtes) récupère bien la valeur de capacité stockée dans l'objet associé `ResultatVLSM`

## Réponses aux questions
Voici les réponses aux questions de compréhension figurant à la page 7 de votre document de TP:

1. **Pourquoi les VLANs sont-ils importants dans les réseaux modernes ?**
Les VLANs sont essentiels car ils permettent de découper logiquement un réseau physique en plusieurs réseaux virtuels indépendants. Cela permet d'améliorer la sécurité, de réduire les domaines de broadcast pour optimiser les performances et de mieux organiser les politiques réseau par département.


2. **Pourquoi un VLAN est-il souvent associé à un sous-réseau spécifique ?**
Un VLAN est associé à un sous-réseau pour faire correspondre la segmentation logique (le service ou groupe d'utilisateurs) à l'adressage IP. Cette association permet de contrôler et de filtrer plus facilement les communications entre les différents groupes via un routeur ou un commutateur de niveau 3.


3. **Pourquoi la séparation logique améliore-t-elle la sécurité ?**
Elle améliore la sécurité en isolant les flux de communication. Ainsi, un utilisateur d'un VLAN (ex: WIFI Invités) ne peut pas accéder directement aux ressources d'un autre VLAN (ex: ADMINISTRATION ou SERVEURS) sans une règle de routage spécifique, limitant ainsi la propagation d'attaques ou de logiciels malveillants.


4. **Quel est le rôle de la classe GestionnaireVLAN ?**
C'est une "classe métier" chargée de gérer la collection de tous les VLANs de l'infrastructure. Elle permet de centraliser les opérations comme l'ajout d'un VLAN, la recherche d'un VLAN par son ID, le calcul de statistiques ou l'affichage filtré des réseaux.


5. **Pourquoi la classe VLAN contient-elle un objet ResultatVLSM ?**
Elle contient cet objet pour créer un lien direct entre le réseau virtuel (logique) et le sous-réseau physique généré par le moteur VLSM. Cela permet au VLAN de connaître ses propres paramètres techniques comme son adresse IP, son masque et sa capacité d'hôtes.


6. **Pourquoi utilise-t-on encore ArrayList dans ce TP ?**
L'utilisation de `ArrayList` est maintenue car elle offre une grande flexibilité pour stocker et manipuler une liste dynamique d'objets (comme les VLANs) dont le nombre peut varier selon les besoins de l'utilisateur.


7. **Pourquoi les responsabilités des classes doivent-elles être séparées ?**
La séparation des responsabilités est un principe fondamental de la POO professionnelle (Modularité). Chaque classe a un rôle précis (ex: `MoteurVLSM` pour les calculs, `VLAN` pour la structure, `GestionnaireVLAN` pour la gestion), ce qui rend le code plus facile à lire, à tester et à faire évoluer.


8. **Pourquoi le projet commence-t-il maintenant à ressembler à une véritable application professionnelle ?**
Le projet devient professionnel car il ne se contente plus de faire des calculs isolés ; il implémente désormais une architecture métier complète qui reproduit la logique réelle d'un ingénieur réseau. Il utilise des gestionnaires, des associations entre objets complexes et une structure logicielle organisée en couches.