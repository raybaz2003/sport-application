# VitalFit — workout planner (JavaFX desktop app)

[![CI](https://github.com/raybaz2003/sport-application/actions/workflows/ci.yml/badge.svg)](https://github.com/raybaz2003/sport-application/actions/workflows/ci.yml)

A desktop application to create exercises, build training programs and follow a guided workout
session with built-in timers. Written in **Java 21** with **JavaFX**, structured with an MVC
architecture, and covered by unit tests.

> **My role** (team project, *INFO-F307 Software Engineering and Project Management*, Université
> libre de Bruxelles, 2023–2024): the team worked in weekly Extreme Programming iterations (user
> stories, client meetings, continuous integration), each member taking on stories every week.
> On top of my own stories, I refactored the code across every package and file of the project,
> which gave me a working knowledge of the entire code base.
>
> An AI assistant was used only afterwards, in November 2026, to translate the project to English,
> document it, set up CI and fix a few bugs.

**Languages and technologies:** Java 21 · JavaFX 21 (FXML) · ControlsFX · Jackson (JSON) ·
Maven · JUnit 5 · Mockito

---

## Screenshots

| Exercise details | Creating an exercise |
|---|---|
| ![Exercise details: category, description, type, difficulty and muscles worked](docs/screenshots/exercise-details.png) | ![New exercise form with the muscle picker](docs/screenshots/exercise-form.png) |
| **Training program** | **Guided workout** |
| ![A training program with its exercises and pauses](docs/screenshots/program.png) | ![A workout in progress: instructions, sets left and progress bar](docs/screenshots/workout.png) |

## Features

- **Exercises.** Create exercises with a name, a description, a difficulty level, a category
  (which groups variants of the same exercise, e.g. push-ups) and the muscles they work, picked on
  a muscle grid (19 muscle groups). Each exercise has a type: repetitions, distance (m),
  duration (s) or break (s).
- **Training programs.** Build a program by choosing existing exercises and setting, for each one,
  the repetitions, distance or duration, the number of sets and the rest time between sets. Breaks can be inserted between exercises. Programs can be
  opened again and modified.
- **Guided training session.** Start a program and the app walks you through it exercise by
  exercise. Timed exercises, rest periods and breaks run on an automatic countdown; repetition exercises wait
  for you to confirm. A summary screen closes the session.
- **Local storage.** Everything is saved as JSON files in `data/default User/` (exercises,
  programs, categories, muscles), so the app works offline without a database server.
- **Input validation.** Invalid names, empty muscle selections, missing exercises and similar
  errors are caught with dedicated exceptions and shown to the user.

## Architecture

The code follows **Model–View–Controller**, with a few classic design patterns:

```
src/main/java/ulb/
├── Main.java                 # Entry point
├── controllers/
│   ├── core/                 # Base Controller, listener interfaces, a Visitor used to build controllers
│   ├── factories/            # Factory classes that create each controller with its view and services
│   └── specific/             # Sidebar, entry list, exercise/program forms, training session
├── models/
│   ├── forms/                # Domain objects: ExerciseForm, ProgramForm, ExerciseInProgram, ExerciseType…
│   ├── services/             # Business logic behind interfaces (IExerciseFormService, IProgramFormService)
│   ├── repositories/json/    # JSON persistence with Jackson, behind repository interfaces
│   └── exceptions/           # Typed exceptions for invalid fields and storage errors
└── views/                    # FXML view controllers and custom JavaFX components
src/main/resources/           # FXML layouts (forms, training screens) and images
src/test/java/                # 28 JUnit 5 / Mockito test classes, 145 tests (models, services, repositories)
data/default User/            # Sample data: 11 exercises, 6 categories, 3 programs
```

- **Repository + Service layers** keep storage (JSON files) separate from business rules, so the
  storage could be swapped for a database without touching the UI.
- **Factories and a Visitor** build controllers and wire them to their views, which keeps the
  main controller small.
- **Listener interfaces** connect views to controllers, so views never call business code directly.

## How to run

### Requirements

- **JDK 21** (e.g. [Eclipse Temurin 21](https://adoptium.net/))
- **Maven 3.9+**

JavaFX is downloaded automatically by Maven, so you don't need to install it separately.

### Run from source

```bash
git clone https://github.com/raybaz2003/sport-application.git
cd sport-application
mvn clean javafx:run
```

Run Maven from the repository root: the app reads and writes its data in `./data/default User/`.

### Run the tests

```bash
mvn test
```

GitHub Actions compiles the project and runs the 145 unit tests on JDK 21 for every push.

### Build a standalone JAR

```bash
mvn clean package
java -jar target/vitalfit-1.0-SNAPSHOT-jar-with-dependencies.jar
```

Launch the JAR from a folder that contains the `data/` directory (for example the repository root),
otherwise the app starts without its sample data.
