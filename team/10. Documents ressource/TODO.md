# TODOs

- [ ] Montrer la preview de l'exercice qu'on vient de creér quand on le soumet (cfr submitForm dans ProgramForm)
- [ ] Faire en sorte que la validation d'un formulaire par le modèle renvoie un booléen, et que si c'est false, on ait
  une autre méthode pour aller chercher les exceptions qu'il y a eu, comme ça le controller n'est pas obligé de savoir
  que quand il valide, il reçoit une liste des exceptions
- [ ] Implémenter la fonction customize dans PauseToBeAddedButton
- [ ] Faire en sorte que toutes les erreurs soient montrées quand on soumet un mauvais formulaire, pas seulement la
  dernière
- [ ] Montrer les variantes dans le programForm
- [ ] Meilleure gestion des RuntimeExceptions dans le TrainingController
- [ ] Enlever la view du controller à la méthode createNewExerciseInProgramButton dans ProgramFormController
- [ ] Améliorer l'OO partout
- [ ] Merge les deux setDeleteButtonVisibility dans les interfaces ProgramExercisesVBoxListener et
  ExerciseButtonListener (la méthode a le même nom dans les deux interfaces, il faut la mettre dans une super interface)
- [ ] Décrémenter le nombre de séries restantes quand on clique sur le bouton "J'ai fini ma série" plutôt qu'à la fin du
  countDown
- [ ] Supprimer l'accès à la méthode saveExerciseForm dans le service
- [ ] Héritage dans le submitForm de ProgramForm et ExerciseForm
- [ ] Ajouter une constante pour la vitesse de la barre de progression
