#QuizKIT – Who Wants to Be a Millionaire?

A Java-based quiz application inspired by "Who Wants to Be a Millionaire?", developed as an individual project during my studies at Karlsruhe Institute of Technology (KIT).

The application features an interactive graphical interface, dynamically retrieved multiple-choice questions and persistent game statistics.

<img width="791" height="591" alt="Bildschirmfoto 2026-11-30 um 23 16 29" src="https://github.com/user-attachments/assets/27122f48-631c-4654-af79-ef80cd58c6bb" />

<img width="792" height="590" alt="Bildschirmfoto 2026-11-30 um 23 14 16" src="https://github.com/user-attachments/assets/1c44b77c-31be-45a0-bfba-9cf78b70a902" />

## Features

- **Dynamic Questions:** Retrieve multiple-choice questions from the Open Trivia Database.
- **Customizable Games:** Choose between 5 and 50 questions per game.
- **Difficulty Levels:** Select Easy, Medium or Hard.
- **Interactive Gameplay:** Select answers and receive immediate visual feedback.
- **Scoring System:** Earn points for correct answers.
- **Game Statistics:** Keep track of your high score and number of games played.
- **Persistent History:** Store game results locally using CSV files.

## Technologies

- Java
- Java Swing
- Model-View-Controller (MVC)
- Open Trivia Database API
- CSV file handling
- JUnit 5

## Project Structure

```text
src/
├── main/
│   ├── java/de/quiz/
│   │   ├── controller/
│   │   ├── model/
│   │   ├── view/
│   │   └── QuizApplication.java
│   └── resources/
└── test/
    ├── java/de/quiz/model/
    └── resources/
```

## Architecture

The application follows the Model-View-Controller (MVC) design pattern:

- **Model:** Manages quiz data, game logic, scoring and history.
- **View:** Provides the graphical user interface using Java Swing.
- **Controller:** Handles user interactions and connects the model with the views.

## External Dependencies

The application uses `opentdb4j` to retrieve questions from the Open Trivia Database.

Setup instructions will be provided once the dependency configuration has been finalized.

## Development

This project was developed independently as part of my studies at Karlsruhe Institute of Technology (KIT).
