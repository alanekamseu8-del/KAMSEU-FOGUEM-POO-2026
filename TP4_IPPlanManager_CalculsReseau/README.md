

TP4 : Calculs réseau 

Objectif 

 Introduction des calculs réseau automatiques dans le projet IPPlan-Manager.


* Automatisation de la logique algorithmique pour éviter les erreurs manuelles.



#Notions étudiées 
Classes utilitaires** : Création de `CalculateurReseau` pour centraliser les traitements techniques.


Méthodes statiques** : Utilisation du mot-clé `static` pour des méthodes appartenant à la classe sans nécessiter d'instanciation.

Calculs réseau** : Calcul du nombre d'hôtes, identification des classes (A, B, C) et conversion CIDR en masque décimal.



##Tests réalisés 

* Test du réseau Administration : `192.168.1.0/24`.

* Test du réseau Technique : `172.16.0.0/16`.

* Test du réseau WiFi : `10.0.0.0/8`.

* Vérification de l'affichage automatique de la classe, du masque décimal et de la capacité en hôtes.




#Difficultés rencontrées 

* Manipulation des puissances avec `Math.pow()` pour le calcul des hôtes ($2^{(32-CIDR)} - 2$).


* Découpage de l'adresse IP (parsing) avec la méthode `split("\\.")` pour analyser le premier octet.



#Réponses aux questions 

1. **Pourquoi a-t-on créé une classe utilitaire ?**
Pour organiser le code, éviter les répétitions et centraliser les opérations techniques qui ne représentent pas des objets métier réels.


2. **Quel est le rôle du mot-clé `static` ?**
Il permet de définir des méthodes qui appartiennent à la classe elle-même, ce qui permet de les appeler sans avoir à créer un objet (ex: `CalculateurReseau.methode()`).


3. **Pourquoi les calculs réseau sont-ils importants dans un outil IPAM ?**
Ils permettent d'accélérer les déploiements, d'optimiser les ressources IP et d'aider les techniciens en évitant les erreurs de calcul manuel.


4. **Quelle est l'utilité du CIDR ?**
Le CIDR simplifie la notation des masques de sous-réseau et permet une gestion plus flexible et précise de l'espace d'adressage IP.


5. **Pourquoi le nombre d'hôtes dépend-il du masque réseau ?**
Car le masque (ou CIDR) détermine le nombre de bits réservés à la partie "hôte" ($32 - CIDR$); plus il y a de bits pour les hôtes, plus la capacité est grande.


6. **Pourquoi certaines adresses IP sont-elles privées ?**
Elles sont réservées pour une utilisation interne au sein d'une organisation (ex: `10.x.x.x`, `192.168.x.x`) et ne sont pas routables sur l'Internet public.


7. **Pourquoi la séparation entre logique métier et logique de calcul améliore-t-elle le projet ?**
Cela facilite la maintenance et l'évolution du programme en isolant les calculs techniques des objets comme les équipements ou les réseaux.


8. **Pourquoi les outils de planification réseau doivent-ils automatiser les calculs ?**
Pour garantir la fiabilité des données réseau (broadcast, plage utilisable) et libérer l'administrateur des tâches répétitives sujettes aux erreurs.