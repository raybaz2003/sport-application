# Guide de bonnes pratiques

---
Ceci reprend la plupart des conventions d'Oracle dont voici le [lien](https://www.oracle.com/java/technologies/javase/codeconventions-introduction.html)

## Conventions de nommage

- Écrire tout le code en anglais
- Classes et Interfaces : Noms en CamelCase, commençant par une majuscule. Exemple : `ExerciseProgram`
- Les noms des classes devraient être des noms 
- Méthodes et Variables : Noms en CamelCase, commençant par une minuscule. Exemple : `calculateCalories` ou `totalCalories`
- Les méthodes devraient avoir un verbe dans leur nom
- Éviter les noms de variables "jetables", sauf pour les variables temporaires. Exemple : `i`, `k`, etc.
- Constantes : Noms en majuscules, avec des underscores pour séparer les mots. Exemple : `MAX_SIZE`
- Packages : Tout en minuscules
- CSS : Il faut que l'on se décide pour mettre toutes les couleurs dans le même format (rgb, hex, etc.)

### Tests

- Les classes de tests doivent être nommées selon la convention `TestClass` pour les tests de la classe `Class`
- Tous les tests doivent être placés dans le dossier `src/test` 
- Il faut utiliser l'annotation `@Test` de `junit`avant toutes les méthodes de tests
- Il faut créer un test pour chaque bug trouvé afin de ne pas devoir le comprendre deux fois
- Les tests doivent couvrir toutes les classes et méthodes importantes, mais ils ne doivent pas être superflus
- Les tests ne doivent pas être trop simples
- Il faut pouvoir tous les exécuter en une seule fois, ou avoir une suite de tests qui permet d'exécuter tous les tests unitaires en une seule fois

## Organisation du code

- Classes courtes et focalisées : Chaque classe a une responsabilité unique
- Méthodes courtes et focalisées : Une méthode ne doit pas dépasser 12 lignes, et ne doit avoir qu'un seul objectif
- Regroupement par fonctionnalité : Organiser les méthodes au sein d'une classe de manière logique

## Déclaration d'une classe

Les différents éléments qui composent la définition de la classe ou de l'interface devraient être indiqués dans l'ordre suivant :

1. Les commentaires de documentation au format javadoc de la classe ou de l'interface
2. La déclaration de la classe ou de l'interface
3. Le commentaire d'implémentation de la classe si nécessaire. Ce commentaire devrait contenir toute information sur la classe ou l'interface qui n'était pas appropriée pour le commentaire de documentation
4. Les variables de classes (déclarées avec le mot clé static) triées par ordre d'accessibilité : d'abord les variables déclarées public, protected, package-private (sans modificateur d'accès) et enfin private
5. Les variables d'instances triées par ordre d'accessibilité : d'abord les variables déclarées public, protected, package friendly (sans modificateur d'accès) et enfin private
6. Le ou les constructeurs
7. Les méthodes : elles devraient être regroupées par fonctionnalité plutôt que selon leur accessibilité

## Indentation

- Utiliser 4 espaces pour l'indentation. Sur IntelliJ, un tab = 4 espaces
- Éviter les lignes trop longues
- Quand une expression est trop longue pour une ligne, il faut la séparer selon ces principes
  - Séparer après une virgule
  - Séparer avant un opérateur
  - Préférer les séparations haut-niveau plutôt que bas-niveau
  - Aligner la nouvelle ligne sur le début de l'expression qui se trouve au même niveau que la ligne précédente

## Commentaires

Il existe 2 types de commentaires, les commentaires d'implémentation, délimités par `/*...*/` et `//`, et les commentaires de documentation, délimités par `/**...*/`.
 
Lors d'une remise, il faut absolument supprimer tous les blocs de code commentés.

Éviter les commentaires qui ont des chances de ne plus être valables au fur et à mesure que le code évolue.

## Déclarations

- Une déclaration par ligne plutôt que plusieurs, pour permettre de mettre des commentaires. Si possible, initialiser les variables là où elles sont déclarées.
- Mettre les déclarations au début de blocs (c'est-à-dire avant du code délimité par `{` et `}`), sauf pour les boucles `for`, pour lesquelles une variable temporaire peut être déclarée dans le corps.
- Pas d'espace entre le nom d'une méthode et les parenthèses.
- L'accolade ouvrante doit se trouver sur la même ligne que la déclaration, avec une espace entre la déclaration et l'accolade
- L'accolade fermante doit se trouver sur une ligne à part et correspondre au bon niveau d'indentation, sauf si la méthode est vide, dans ce cas, elle doit se situer juste après l'accolade ouvrante. Exemple : `int emptyMethod() {}`
- Il faut séparer les méthodes par une ligne blanche
- Il ne devrait pas y avoir de parenthèses dans un `return`, sauf si elles rendent le code plus facile à comprendre

## Instructions if
Les instructions `if` doivent ressembler à ceci

```
if (condition) {
    statements;
}
if (condition) {
    statements;
} else {
    statements;
}
if (condition) {
    statements;
} else if (condition) {
    statements;
} else {
    statements;
}
```

## Boucles for
Les boucles `for` doivent ressembler à ceci
```
for (initialization; condition; update) {
    statements;
}
```
ou 
```
for (initialization; condition; update);
```
si toutes les opérations sont faites dans cette ligne

## Boucles while
Les boucles `while` doivent ressembler à ceci
```
while (condition) {
    statements;
}
```
ou
```
while (condition);
```
### Boucles do-while
```
do {
    statements;
} while (condition);
```

## Switch-cases
Un switch-case doit ressembler à ceci
```
switch (condition) {
    case ABC:
        statements;
    /* falls through */
    case DEF:
        statements;
        break;
    case XYZ:
        statements;
        break;
    default:
        statements;
        break;
}
```

## Blocs try-catch
Un bloc try-catch doit ressembler à ceci
```
try {
    statements;
} catch (ExceptionClass e) {
    statements;
} finally {
    statements;
}
```
Le `finally` est optionnel

## Espaces
Une ligne blanche d'espace devrait être ajoutée 
- Entre les méthodes
- Entre les variables locales d'une méthode et sa première instruction
- Entre sections logiques dans une méthode pour améliorer la lisibilité

Une espace devrait être ajoutée
- Entre un mot clé suivi d'une parenthèse et cette parenthèse. 
- Après les virgules dans une liste d'arguments
- Avant et après tous les opérateurs sauf le `.`
- Après les points-virgules dans la déclaration d'une boucle `for`
- Après un cast

Une espace ne doit pas être ajoutée
- Entre un nom de méthode et les parenthèses
- Entre un signe `-` et une valeur que l'on souhaite rendre négative
- Entre une variable et les opérateurs d'incrémentation `++` et de décrémentation `--`

## Divers
- Éviter d'utiliser un objet pour accéder à une variable ou méthode statique, il faut plutôt utiliser le nom de la classe.
- Les constantes numériques devraient être évitées (préférer une constante déclarée), sauf -1, 0 et 1
- Éviter d'assigner plusieurs variables à la même valeur en une seule ligne
- Ne pas utiliser l'opérateur d'assignation à un endroit où il pourrait être confondu avec l'opérateur d'égalité. Exemple :
```
if (c++ = d++) {        // AVOID! (java disallows)
    ...
}
```
devrait être écrit
```
if ((c++ = d++) != 0) {
    ...
}
```
- Ne pas utiliser d'assignations composées : Exemple :
```
d = (a = b + c) + r
```
- Utiliser des parenthèses lors de l'utilisation d'opérateurs tels que `&&`, ou `||`, pour éviter les problèmes liés à la priorité des opérateurs. Exemple : 
```
if (a == b && c == d)     // AVOID!
if ((a == b) && (c == d)) // RIGHT
```
- Il est préférable de minimiser le nombre d'instructions `return` dans un bloc de code. Exemple :
```
if (booleanExpression) {
    return true;
} else {
    return false;
}
```
devrait être écrit
```
return booleanExpression;
```
Autre exemple :
```
if (condition) {
    return x;
}
return y;
```
devrait être écrit
```
return (condition ? x : y);
```
- Si une expression contenant un opérateur binaire apparait avant le `?` dans l'opérateur ternaire `?:`, elle devrait être contenue dans des parenthèses 

