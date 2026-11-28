# Observer Template

Grâce à ce pattern, le ViewController aura "accès" à des méthodes du Controller.
Le ViewController n'aura accès qu'aux méthodes déclarées dans l'interface. Le ViewController pourra notifier le
Controller via le listener

---

## Interface.java

```java
public interface Listener {
    // Définir ici les méthodes que le ViewController pourra appeler
}
```

<ins>Rôle</ins> : définit un contrat que tous les observateurs doivent implémenter.
Il sert à établir une liaison entre le `ViewController` et le `Controller`

---

## Controller.java

```java
public class Controller implements Listener {
    private final ControllerListener mainController;

    Controller(ViewController viewController, ControllerListener mainController) {
        viewController.setListener(this);
        this.mainController = mainController;
    }
    // Implémenter les méthodes définies dans l'interface
}
```

<ins>Rôle</ins> : Il implémente l'interface `Listener` et, par conséquent, permet au `ViewController` de l'appeler, pour
avoir accès au modèle.

<ins>Comportement</ins> : Lorsque `link` est appelé, `Controller` enregistre une référence au `ViewController` passé en
paramètre.
Cela permet au `Controller` d'interagir avec le `ViewController`, potentiellement en réponse à des événements ou des
actions de l'utilisateur.

---

## ViewController.java

```java
public class ViewController {
    private Listener listener;

    public void setListener(Listener listener) {
        this.listener = listener;
    }
}
```

<ins>Rôle</ins> : Typiquement, un contrôleur de vue gère la logique de présentation d'une interface
utilisateur dans une application MVC (Model-View-Controller).

<ins>Comportement</ins> : Lorsque `Controller` sera créé, il va définir le listener de `ViewController` sur lui-même,
pour lui permettre d'appeler les méthodes définies dans l'interface `Listener`.

## MainController.java

```java
public class MainController extends Application implements ControllerListener {

    private void loadViewAndController(Stage stage, FXMLName fxmlName) throws IOException, NullRootException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(String.format(Constants.FILE_PATH_TEXT_FORMAT, "", "", fxmlName.getPath(), ".fxml")));
        Parent root = fxmlLoader.load();
        switch (fxmlName) {
            case MAIN:
                new SidebarController(fxmlLoader.getController(), this);
                setupWindow(stage, root);
                break;
            case EXERCISES_OR_PROGRAMS:
                new EntryListController(fxmlLoader.getController(), this, currentScope);
                break;
            case EXERCISE_FORM:
                break;
            case PROGRAM_FORM:
                break;
            case ONGOING_EXERCISE:
                break;
            case PAUSE:
                break;
            case TRAINING_END:
                break;
            case TRAINING_START:
                break;
        }
    }
}
```

<ins>Rôle</ins> : Il implémente l'interface `ControllerListener` et, par conséquent, permet au `Controller` de
l'appeler, pour réaliser des actions.

<ins>Comportement</ins> : Pour charger un nouveau FXML, il faut le demander à `MainController` qui va
instancier le `Controller` associé au FXML et lui passer une référence sur lui-même,
ce qui permettra au nouveau controller de communiquer avec le `MainController`.

## ControllerListener.java

```java
public interface ControllerListener {
    void changeView(FXMLName fxmlName) throws IOException, NullRootException;

    void setScope(NameLabel nameLabel);
}
```

<ins>Rôle</ins> : Ici, on retrouve les méthodes que le `Controller` pourra appeler sur le `MainController`.