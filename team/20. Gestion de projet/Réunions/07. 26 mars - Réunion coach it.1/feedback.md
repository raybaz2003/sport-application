# Réunion coach itération 1

## Questions / Réponses

1. ___Question___ : Est-ce qu'utiliser DTO, DAO et DAOImpl est utile pour nos JSON, ou est-ce que cela ne sert que pour
   les bases de données ?
   <br> ___Réponse___ : Cela peut être utile. Cela fait le lien entre les données brutes et le modèle. ela ne dépend pas
   du type d’information, mais du nombre d’informations, donc c’est à nous de juger si cela va être worth it ou pas. Dès
   qu’on fait un design pattern, on a un trade-off entre la difficulté de l’implémenter, et la facilité que cela nous
   apporte. On peut toujours modifier cela par la suite
2. ___Question___ : Faut-il appliquer la Loi de Demeter partout ?
   <br> ___Réponse___ : Si on trouve un moyen de le faire, c’est OK. C’est plus simple de le faire sur des classes que
   l’on crée nous même.
3. ___Question___ : Est-ce que LowLevelViewController s’occupe de trop de responsabilités ?
   <br> ___Réponse___ : LowLevel et HighLevel ne sont pas très évident en terme de lisibilité. Est-ce nécessaire de
   gérer cela comme ceci ou plutôt séparer les vues ?
4. ___Question___ : Est-ce que faire un contrôleur de contrôleur serait mieux pour faire un seul singleton qui soit ce
   contrôleur principal, plutôt que d’avoir plusieurs singletons ?
   <br> ___Réponse___ : Regarder la vidéo sur le MVC avancé. Le problème du singleton est que c’est une variable locale,
   il faut éviter d'en abuser. Si on définit l’interface directement dans le ViewController, on fait le lien
   automatiquement
5. ___Question___ : Comment faire la release automatique ?
   <br> ___Réponse___ : Demander à Yannick + bonne chance

## Feedback

- Bien assister aux _Code Reviews_
- Améliorer le Readme
- JavaDoc : OK
- MVC : Souci au niveau des singletons, mais bonne structure. Bien pour une première itération. Si on corrige les
  singletons, c’est pas mal
- Tests : On n'a pas fait de TDD
- Gestion des exceptions : Il faudrait dégager les printStackTrace. Comment gérer les exceptions ? 3 questions à se
  poser <span style="color : darkred">(Question d'examen)</span>
    1. Est-ce qu’on peut gérer l’exception sur place ?
    2. Jusqu’où faut-il faire remonter l’erreur ? -> Il faut faire remonter l’erreur jusqu’à ce que la méthode appelante
       puisse en faire quelque chose, exemple : informer l’utilisateur
    3. Que dire à la méthode appelante quand on remonte une exception ? → Créer des exceptions
- Static : perte des avantages de l’orienté-objet
- On pourrait avoir un fichier avec toutes les constantes
- Améliorer le code (notamment les exceptions et noms de variables)
