# ReadMe

Version minimum de Java pour l'utilisation du projet : Java 21
<br>
Version minimum de JavaFX pour l'utilisation du projet : JavaFX 21

## Comment lancer le projet ?

### Première alternative : Télécharger le jar

Via la page de release du projet, il est possible de télécharger un zip contenant le jar du projet, ainsi que le dossier
./data/ nécessaire au bon fonctionnement du projet.
Ce dossier doit être dans le même dossier que le jar pour que le programme fonctionne correctement. Ensuite, il suffit
de lancer le jar via la commande suivante :

```shell
java -jar "g11-iteration-<numéro de l'iteration>.jar"
```

---

### Deuxième alternative : Télécharger le code source (Nécessite Maven)

Si le jar ne fonctionne pas, il est possible de télécharger le code source du projet via la release également.
Une fois le code source téléchargé, il suffit de se placer dans le dossier du code source, et de lancer la commande suivante :

```shell
mvn clean install
```
Ensuite, il suffit de lancer le projet via la commande suivante :

```shell
mvn clean javafx:run
```

Assurez-vous d'avoir le dossier ./data/ dans le même dossier que le code source pour que le programme fonctionne
correctement.
Si vous souhaitez créer un jar, il suffit de faire la commande suivante depuis le dossier du code source :

```shell
mvn clean package
``` 

---

### Troisième alternative : Cloner le projet

Si vous souhaitez cloner le projet, il suffit de cloner le projet via la commande suivante, et de checkout la release
souhaitée :

```shell
git clone https://gitlab.ulb.be/ulb-infof307/2024-groupe-11.git
git checkout "Groupe11-Iteration<numéro de l'itération>"
```

Ensuite, suivez les étapes de la deuxième alternative pour lancer le projet.


---

## Ressources utiles aux développeurs

[Lien vers le PV de la dernière réunion](./team/20.%20Gestion%20de%20projet/Réunions/07.%2026%20mars%20-%20Réunion%20coach%20it.1)

[Lien vers l'ordre du jour de la prochaine réunion](TBD)

[Lien vers le burndown chart](https://universitelibrebruxelles-my.sharepoint.com/:x:/g/personal/nico_janke_ulb_be/EUIQR7zEn7pPrNkLohiSIiMBCk5eGlBnZMtcEaXBcF6Nbg?e=1CXVYM)

[Lien vers le trello](https://trello.com/b/MF0Qkhfu/projet-info-f307)

---
[Lien vers le guide des bonnes pratiques](./team/10.%20Documents%20ressource/Guide%20de%20bonnes%20pratiques.md)

[Lien vers un ReadMe sur les Observer patterns](./team/10.%20Documents%20ressource/Observer_Template.md)

---

## Comment merge sa branche sur le main ? Méthode automatique

1. Avoir python
2. Faire le commit et le push sur sa branche
3. Exécuter le script python suivant :

```python
python3 mergeBranchToMain.py <NomDeVotreBranche>
```

4. Si vous avez des conflits, le programme vous indique comment les résoudre

---

## Comment merge sa branche sur le main ? Méthode manuelle

1. Synchroniser sa version du main avec la version distante
```shell
git checkout main
git pull
```
2. Allez sur votre branche
```shell
git checkout votre_branche
```
   Commit et push votre avancée sur cette branche
3. Vérifier qu'il n'y a pas de problème avec les tests (s'il y en a, vous recevrez un mail)
4. Merge le main dans votre branche
```shell
git merge main
```
5. Gérer les conflits (s'il y en a)
6. Commit les potentiels changements suite aux conflits sur votre branche
7. Vérifier que rien de nouveau n'a été ajouté dans le main entretemps. (Vérifier sur discord ou faire la manipulation suivante)
```shell
git checkout main
git pull
```
Si le main a changé, repartez à l'étape 2
8.  Merge votre branche dans le main
```shell
git checkout main
git merge votre_branche
git push
 ```

 
---

## Comment créer une nouvelle paire de Controller/ViewController ?

Lancer le script python suivant depuis la racine du projet :

```shell
python3 createNewController.py <NomDuController>
```
