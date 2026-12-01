# QuizKIT – Who Wants to Be a Millionaire?

A Java-based quiz application inspired by *Who Wants to Be a Millionaire?*, developed as an individual project during my studies at Karlsruhe Institute of Technology (KIT).

The application features an interactive graphical user interface, dynamically retrieved multiple-choice questions and persistent game statistics.

## Screenshots

<!-- Add screenshots of your application here -->

| Start Screen | Gameplay |
|:------------:|:--------:|
|   <img width="787" height="590" alt="Bildschirmfoto 2026-12-01 um 19 54 05" src="https://github.com/user-attachments/assets/de71ce0b-348f-4a89-9bd7-f5ab029af288" />
   |  <img width="783" height="589" alt="Bildschirmfoto 2026-12-01 um 19 54 49" src="https://github.com/user-attachments/assets/37e19835-da9b-43af-8086-fcd1fa128cdd" />
  |

## Features

- **Dynamic Questions:** Retrieve multiple-choice questions from the Open Trivia Database.
- **Customizable Games:** Choose between 5 and 50 questions per game.
- **Difficulty Levels:** Select Easy, Medium or Hard.
- **Interactive Gameplay:** Answer multiple-choice questions through a graphical interface.
- **Scoring System:** Earn 100 points for each correct answer.
- **Highscore:** Keep track of your highest score.
- **Game Statistics:** Display the number of games played.
- **Persistent History:** Store individual answers and game results locally in a CSV file.

## Technologies

- **Java** – Application development
- **Java Swing** – Graphical user interface
- **MVC Architecture** – Separation of application logic, user interface and interaction
- **Open Trivia Database API** – Dynamic question retrieval using the `opentdb4j` library
- **CSV** – Local data storage
- **JUnit 5** – Unit testing

## Project Structure

```text
QuizKIT/
├── src/
│   ├── main/
│   │   ├── java/de/quiz/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── view/
│   │   │   └── QuizApplication.java
│   │   └── resources/
│   └── test/
│       ├── java/de/quiz/model/
│       └── resources/
├── lib/
│   └── opentdb4j-1.0.1.jar
├── docs/
│   └── images/
├── README.md
└── .gitignore
```

## Architecture

The application follows the Model-View-Controller (MVC) design pattern:

- **Model:** Manages quiz data, game logic, scoring and game history.
- **View:** Provides the graphical user interface using Java Swing.
- **Controller:** Handles user interactions and connects the model with the views.

## Setup and Installation

### Requirements

- Java Development Kit (JDK)
- IntelliJ IDEA or another Java IDE
- Internet connection to retrieve quiz questions

### External Library

The application uses `opentdb4j` to retrieve questions from the Open Trivia Database.

1. Download `opentdb4j-1.0.1.jar` from the [official KIT download](https://s.kit.edu/opentdb4j-jar).
2. Create a folder named `lib` in the project root.
3. Place the downloaded
