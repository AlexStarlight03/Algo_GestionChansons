# 420-930-ma-tp1

Pour exécuter le code :

```
mvn clean package
java -jar target\gestionnaire-musical-1.0-SNAPSHOT.jar
```

## Analyse de la complexité

Pour chacune des deux structures (liste doublement chaînée et arbre de recherche binaire), comparer la complexité des algorithmes utilisés pour l’implémentation des méthodes suivantes :

### ajouter(chanson) : Algorithmes d’ajout/insertion

Liste doublement chaînée - O(1)

Arbre de recherche binaire - O (log n) ou O(n) dans le pire des cas où l'arbre est déséquilibré.

### recherche(duree) : Algorithmes de recherche

Liste doublement chaînée - O(n)

Arbre de recherche binaire - O(log n) ou O(n) dans le pire des cas oèu l'arbre est déséquilibré.

### afficher(ordre) : Algorithmes de tri ou de parcours (dans le cas d’un arbre déjà trié)

Liste doublement chaînée - O(n log n)

Arbre de recherche binaire - O(n)

### supprimer(duree) : Algorithmes de suppression

Liste doublement chaînée - O(n)

Arbre de recherche binaire - O(log n) ou O(n) dans le pire des cas oèu l'arbre est déséquilibré.

### En fonction de l’analyse de la complexité ci-haut, justifier quelle structure devrait être privilégiée pour l’application de gestionnaire musical.

> Pour notre application, il serait pertinant d'utiliser l'arbre de recherche binaire. Toutes nos recherches sont faites par la durée d'une chanson, qui est une donnée quantitative facilement triable. L'arbre binaire nous assurerait que les chanson sont toujours classées, même quand nous en ajoutons des nouvelles. La liste nous oblige à soit trier la liste avant analyse, et donc la retrier après chaque ajout, ou de passer chaque éléments 1 à 1 en espérant trouver la durée appropriée. Bien que l'ajout avec une liste doublement chaînée est moins complexe, pour toutes les autres manipulation l'arbre a une complexité moins élevé dans la majorité des cas, et dans le cas d'un arbre débalancé, celui-ci équivaut à la liste doublement chaînée. Pour ces avantages, l'arbre de recherche binaire est donc la structure la plus appropriée pour la demande du projet.

## Journal de développement

### Les étapes de votre travail

> Pour la liste doublement chainée ainsi qui l'arbre de recherche binaire, il sera nécessaire d'implémenter les méthodes manquantes: L'ajout, la recherche, la supression ainsi que le classement croissant/décroissant. Pour avoir beaucoup travaillé avec les listes chainées dans le passé, j'ai décidé de commencer avec cette partie du travail. Le plus logique est d'implémenter les méthodes en ordre de complexité. L'ajout serait donc la première chose à faire, ensuite la suppression, la la recherche et finalement le classement. J'ai aussi gardé cet ordre de développement pour la section de l'arbre de recherche binaire.

> La programmation des méthodes pour les deux structures a été simple et sans embûches. J'ai rapidement coder le tout. J'ai par la suite pris le temps de tester les 2 versions, ce qui m'a permis d'ajouter quelques 'checks' que je n'avais pas pensé à faire avant, comme vérifier si le Head ou le premier Noeud n'étaient pas vide avant de commencer l'exécution de la méthode demandée.

### Les décisions prises, en particulier par rapport aux choix d’algorithmes (ex.: tri dans la liste)

> Pour la liste doublement chainées, je suis allée faire des recherches sur les algorithmes de tri les plus utilisé, et je suis tombé sur le Merge Sort, que nous avons en plus vu en classe. Il semble que cet algorithme est le plus utilisé pour faire des tris de liste comme nous devions faire. J'ai donc lu la matière et comment il fonctionne et j'ai coder par moi-même le Merge Sort, pour m'assurer de bien le comprendre, avant d'aller voir les modèles de cet algorithme. Il n'y avait pas vraiment d'autres décisions à prendre par rapport au code, le tout est droit au but et je devais seulement me garder en tête quelle structure j'utilisais actuellement pour m'assurer de coder la bonne chose.

### Les difficultés rencontrées

> Je n'ai pas rencontré de difficulté en général dans ce projet. Ma seule difficulté est lorsque j'ai coder le Merge Sort par moi-même, je ne comprenait pas pourquoi mon code semblait fonctionné mais il me manquait certaines chansons; et ce n'était pas les mêmes qu'il manquait selon si l'affichage était en ordre croissant ou décroissant. J'avais simplement pas pensé, dans la fonction merge et que je set le suivant, je dois en fait set le résultat du merge avec le suivant. Après plusieurs tests je suis allée en ligne voir comment l'algorithme est coder et j'ai ensuite compris que je devais continuer à merge le reste des résultats récursivement pour ne pas 'abandonner' des chansons.

### Les tests effectués

> Pour les deux structures, j'ai effectués plusieurs tests sur chaque commandes avec des éléments vides, des durée qui n'existent pas, de chansons avec une même durée, etc, pour m'assurer que mon code fonctionne en tout temps.
