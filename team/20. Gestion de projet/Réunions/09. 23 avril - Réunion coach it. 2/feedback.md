# Réunion client itération 2

## Feedback 

- ExerciseForm (ligne 99) : alternative pour "instanceof"? 
- JSONUtilities : réduire la taille du code. Déléguer les responsabilités si possible
- ! noms des variables (e2 par exemple)
- Plugin pour IntelliJ : 
    1. SonarLint : pour la qualité du code (quand installé, clic droit -> Analyze with SonarLint)
    2. QAPlug : aussi pour la qualité du code (clic droit -> Run PMD)
- Autre alternative pour inspecter la structure du projet : CodeMR (payant mais 30 jours d'essais)

## Questions / Réponses

-  ___Question___ : Doit-on split le fichier constantes en plusieurs? 
   ___Réponse___ : Non, pas nécessaire.

- ___Question___ : Langue pour les messages d'erreur?
   ___Réponse___ : Français

- ___Question___ : Doit-on mettre les messages d'erreurs dans le code ou dans les constantes? 
    ___Réponse___ : OK de les mettres dans les constantes (en +, ça pourrait être utile si on doit traduire l'application)
- ___Question___ : Si on a une erreur grave, peut-on fermer l'application?
    ___Réponse___ : Eviter le plus possible de le faire. Revenir au menu principal par exemple

- ___Question___ : Comment gérer les duplicatas de fonctions (comme pour le preview des exercices)
    ___Réponse___ : Superclass, class utilitaire