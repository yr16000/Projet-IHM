# Gorilla game (JavaFX)

Grid game built for the user interface course (IHM), Polytech Paris-Saclay, 2025.

Team: Ahmed El Khouly, Yanis Rabia.

You play a gorilla on a board full of humans. Move with the arrow keys and
attack with the space bar. Bananas give health, traps take it away. You win
when every human is gone and lose when the gorilla dies.

## Screenshots

| Menu | Map editor | Game |
|---|---|---|
| ![Main menu](docs/menu.png) | ![Map editor](docs/editor.png) | ![Game in progress](docs/game.png) |

## Features

- Menus: home, map choice, pause, win and game-over screens
- Map editor to build your own board
- Several gorilla skins
- Save a game and load it later (JSON with Gson)
- Timer shown on the result screen

## Controls

| Key | Action |
|---|---|
| Arrows | Move |
| Space | Attack nearby humans |

## Run

Requires Java 21 and Maven:

```
mvn javafx:run
```

Or open the project in IntelliJ IDEA (or any IDE with Maven support) and run
`org.example.projet_ihm.Main`.

## Structure

The code follows an MVC split:

```
src/main/java/org/example/projet_ihm/
  MODEL/        game logic: Partie, Plateau, Gorille, Humain, Banane, Piege
  VIEW/         one class per screen
  CONTROLLER/   game loop, keyboard, menus
  UTILS/        save and load
src/main/resources/   FXML screens and images
```
