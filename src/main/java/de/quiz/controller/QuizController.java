package de.quiz.controller;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import de.quiz.QuizApplication;
import de.quiz.model.QuizModel;
import de.quiz.view.GameScreen;
import de.quiz.view.StartScreen;
import edu.kit.aifb.atks.opentdb4j.Question;
import edu.kit.aifb.atks.opentdb4j.QuestionDifficulty;

import javax.swing.*;

/**
 * Der Controller des Quiz-Spiels.
 * Verbindet die View mit dem Model.
 * Reagiert auf Button-Klicks, wertet Antworten aus und steuert den Spielablauf.
 */
public class QuizController {

    private StartScreen startScreen;
    private GameScreen gameScreen;
    private QuizApplication mainWindow;
    private QuizModel model;

    private JButton selectedButton = null;
    private boolean isChecked = false;
    private int alterHighscoreBeimStart;

    /**
     * Erstellt den Controller und verknüpft alle wichtigen Bestandteile.
     *
     * @param startScreen Der Startbildschirm.
     * @param gameScreen  Der Spielbildschirm.
     * @param mainWindow  Das Hauptfenster, um zwischen den Screens zu wechseln.
     * @param quizModel   Das Datenmodell mit der Spiellogik.
     */
    public QuizController(StartScreen startScreen, GameScreen gameScreen, QuizApplication mainWindow, QuizModel quizModel) {
        this.startScreen = startScreen;
        this.gameScreen = gameScreen;
        this.model = quizModel;
        this.mainWindow = mainWindow;

        initListeners();
        updateStartScreenStats();
    }

    /**
     * Hilfsmethode: Packt alle vier Antwort-Buttons in ein Array für leichtere Verarbeitung.
     */
    private JButton[] getAnswerButtons() {
        return new JButton[]{
                gameScreen.getAnswerButton1(),
                gameScreen.getAnswerButton2(),
                gameScreen.getAnswerButton3(),
                gameScreen.getAnswerButton4()
        };
    }

    /**
     * Aktualisiert die Punkte- und Fragenanzeige im Spielbildschirm.
     */
    private void updateStatsLabel() {
        int frageNummer = model.getAktuelleFrageIndex() + 1;
        int gesamtFragen = model.getQuestions().size();
        gameScreen.getStatsLabel().setText("Question: " + frageNummer + "/" + gesamtFragen + " | Points: " + model.getPoints());
    }

    /**
     * Aktualisiert den Highscore und die gespielten Spiele auf dem Startbildschirm.
     */
    private void updateStartScreenStats() {
        startScreen.getStats().setText("<html>Highscore: " + model.getHighscore() + "<br><br>Gespielte Spiele: " + model.getGamesPlayed() + "</html>");
    }

    /**
     * Initialisiert alle Klick-Ereignisse (Listener) für die Buttons.
     */
    private void initListeners() {

        // --- START QUIZ-BUTTON ---
        startScreen.getStartButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int anzahl = (Integer) startScreen.getQuestionCountSpinner().getValue();
                String selectedDifficulty = (String) startScreen.getDifficultyBox().getSelectedItem();
                QuestionDifficulty questionDifficulty = QuestionDifficulty.valueOf(selectedDifficulty.toUpperCase());

                // Alten Highscore merken, bevor das Spiel startet!
                alterHighscoreBeimStart = model.getHighscore();
                model.starteNeuesSpiel();

                try {
                    model.ladeFragen(anzahl, questionDifficulty);
                    isChecked = false;
                    selectedButton = null;
                    showTheQuestion();
                    mainWindow.showScreen("de.quiz.view.GameScreen"); // Wechsel zum de.quiz.view.GameScreen

                } catch (Exception ex) {
                    System.out.println("Fehler beim Laden: " + ex.getMessage());
                    JOptionPane.showMessageDialog(mainWindow,
                            "Fehler beim Herunterladen der Fragen!\nBitte überprüfe deine Internetverbindung.\n(Details: " + ex.getMessage() + ")",
                            "Verbindungsproblem",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // --- KLICK AUF EINE ANTWORT ---
        ActionListener actionListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!isChecked) {
                    resetButtonHighlights();
                    selectedButton = (JButton) e.getSource(); // Welcher Button wurde geklickt?

                    selectedButton.setBackground(new Color(180, 80, 10)); // Orange markieren

                    if (model.getAktuelleFrageIndex() == model.getQuestions().size() - 1) {
                        gameScreen.getNextButton().setText("End Quiz");
                    } else {
                        gameScreen.getNextButton().setText("Next Question");
                    }
                    gameScreen.getNextButton().setEnabled(true); // Button freischalten
                }
            }
        };

        for (JButton button : getAnswerButtons()) {
            button.addActionListener(actionListener);
        }

        // --- KLICK AUF NEXT QUESTION ---
        gameScreen.getNextButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!isChecked) {
                    checkAnswer(selectedButton);
                    isChecked = true;
                    if (model.getAktuelleFrageIndex() == model.getQuestions().size() - 1) {
                        gameScreen.getNextButton().setText("End Quiz");
                    } else {
                        gameScreen.getNextButton().setText("Next Question");
                    }
                } else {
                    model.nextQuestion(); // Zur nächsten Frage springen
                    isChecked = false;
                    selectedButton = null;
                    showTheQuestion();
                }
            }
        });
    }

    /**
     * Lädt die nächste Frage ins UI oder beendet das Spiel, wenn alle Fragen durch sind.
     */
    private void showTheQuestion() {
        // Spielende prüfen und Pop-up anzeigen
        if (model.getAktuelleFrageIndex() >= model.getQuestions().size()) {
            int erreichtePunkte = model.getPoints();
            String nachricht = "";

            if (erreichtePunkte > alterHighscoreBeimStart) {
                nachricht = "Glückwunsch!Du bist auf dem richtigen Weg!!\nNew Highscore: " + erreichtePunkte + " \n(Alter Highscore war: " + alterHighscoreBeimStart + ")";
            } else if (erreichtePunkte == alterHighscoreBeimStart) {
                nachricht = "Not bad, but not good...\nErreichte Punkte: " + erreichtePunkte + " \n(Highscore bleibt bei: " + alterHighscoreBeimStart + ")";
            } else {
                nachricht = "Du warst mal besser...\nErreichte Punkte: " + erreichtePunkte + " \n(Alter Highscore bleibt: " + alterHighscoreBeimStart + ")";
            }

            JOptionPane.showMessageDialog(mainWindow, nachricht, "Ergebnis", JOptionPane.PLAIN_MESSAGE);
            updateStartScreenStats();
            mainWindow.showScreen("de.quiz.view.StartScreen"); // Zurück zum Start
            return;
        }

        // Neue Frage laden
        List<Question> fragen = model.getQuestions();
        Question aktuelleFrage = fragen.get(model.getAktuelleFrageIndex());
        gameScreen.getQuestionTextLabel().setText("<html>" + aktuelleFrage.question() + "</html>");

        // Antworten mischen
        List<String> alleAntworten = new ArrayList<>();
        alleAntworten.add(aktuelleFrage.correctAnswer());
        alleAntworten.addAll(aktuelleFrage.incorrectAnswers());
        Collections.shuffle(alleAntworten);

        JButton[] buttons = getAnswerButtons();

        // Buttons neu beschriften
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setText("<html>" + alleAntworten.get(i) + "</html>");
            buttons[i].setEnabled(true);
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setBackground(new Color(20, 30, 120));
            buttons[i].setOpaque(false);
            buttons[i].setBorderPainted(false);
        }

        gameScreen.getNextButton().setText("Antwort wählen...");
        gameScreen.getNextButton().setEnabled(false);
        updateStatsLabel();
    }

    /**
     * Prüft die ausgewählte Antwort, verteilt Punkte und speichert sie in der Historie.
     *
     * @param userButton Der Button, den der Spieler angeklickt hat.
     */
    private void checkAnswer(JButton userButton) {
        Question aktuelleFrage = model.getQuestions().get(model.getAktuelleFrageIndex());
        String myAnswer = userButton.getText().replace("<html>", "").replace("</html>", "");
        String richtigeAntwort = aktuelleFrage.correctAnswer();

        int pointsforCSV = 0;
        if (myAnswer.equals(richtigeAntwort)) {
            model.addPoints();
            pointsforCSV = 100;
        }

        model.speichereAntwortInHistorie(aktuelleFrage.question(), aktuelleFrage.difficulty().toString(), richtigeAntwort, myAnswer, pointsforCSV);

        JButton[] buttons = getAnswerButtons();

        // Buttons Grün/Rot einfärben
        for (JButton b : buttons) {
            String buttonText = b.getText().replace("<html>", "").replace("</html>", "");

            if (buttonText.equals(richtigeAntwort)) {
                b.setBackground(Color.GREEN);
            } else if (b == userButton && !myAnswer.equals(richtigeAntwort)) {
                b.setBackground(Color.RED);
            } else {
                b.setBackground(new Color(20, 30, 120));
            }
            b.setEnabled(false); // Nach Antwort keine Klicks mehr erlaubt
        }

        gameScreen.getNextButton().setEnabled(true);
        updateStatsLabel();
    }

    /**
     * Setzt die Farbmarkierungen der Buttons zurück auf den Standard.
     */
    private void resetButtonHighlights() {
        for (JButton b : getAnswerButtons()) {
            b.setBackground(new Color(20, 30, 120));
            b.setOpaque(false);
        }
    }
}