package de.quiz.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Die grafische Ansicht (View) für das eigentliche Quiz.
 * Hier werden die aktuelle Frage, die vier Antwortmöglichkeiten
 * sowie der aktuelle Punktestand angezeigt.
 */
public class GameScreen extends JPanel {

    private JLabel statsLabel;
    private JLabel questionTextLabel;
    private JButton answerButton1;
    private JButton answerButton2;
    private JButton answerButton3;
    private JButton answerButton4;
    private JButton nextButton;

    /**
     * Erstellt den Spielbildschirm, baut das Layout auf und
     * platziert alle benötigten GUI-Elemente (Labels und Buttons).
     */
    public GameScreen() {
        // Haupt-Hintergrund und Layout
        setBackground(new Color(11, 11, 68));
        setLayout(new BorderLayout(20, 20));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // --- 1. Kopfzeile (Statistiken) ---
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        statsPanel.setOpaque(false);

        statsLabel = new JLabel("Question 1/10 | Points: 0 | Highscore: 0");
        statsLabel.setForeground(Color.WHITE);
        statsLabel.setFont(new Font("Monospaced", Font.PLAIN, 14));
        statsPanel.add(statsLabel);
        add(statsPanel, BorderLayout.NORTH);

        // --- 2. Mitte (Frage und 4 Antworten) ---
        JPanel centerContainer = new JPanel(new BorderLayout(0, 40));
        centerContainer.setOpaque(false);

        //  Frage
        questionTextLabel = new JLabel("Fragen fragen Fragen", SwingConstants.CENTER);
        questionTextLabel.setForeground(Color.WHITE);
        questionTextLabel.setFont(new Font("Monospaced", Font.BOLD, 22));
        questionTextLabel.setPreferredSize(new Dimension(600, 100));
        centerContainer.add(questionTextLabel, BorderLayout.NORTH);

        //  4 Antwort-Buttons im 2x2 Raster
        JPanel answersPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        answersPanel.setOpaque(false);

        answerButton1 = new HexagonButton("A");
        answerButton2 = new HexagonButton("B");
        answerButton3 = new HexagonButton("C");
        answerButton4 = new HexagonButton("D");

        answersPanel.add(answerButton1);
        answersPanel.add(answerButton2);
        answersPanel.add(answerButton3);
        answersPanel.add(answerButton4);

        centerContainer.add(answersPanel, BorderLayout.CENTER);
        add(centerContainer, BorderLayout.CENTER);

        // --- 3. Fußzeile (Next / End Button) ---
        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);

        nextButton = new JButton("Next Question");
        nextButton.setFont(new Font("Monospaced", Font.BOLD, 16));
        nextButton.setPreferredSize(new Dimension(200, 40));
        nextButton.setEnabled(false);

        bottomPanel.add(nextButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * Gibt das Label für die Statistiken (Fragenummer, Punkte) zurück.
     *
     * @return Das Statistik-Label.
     */
    public JLabel getStatsLabel() {
        return statsLabel;
    }

    /**
     * Gibt das Label zurück, in dem der eigentliche Fragentext steht.
     *
     * @return Das Fragen-Label.
     */
    public JLabel getQuestionTextLabel() {
        return questionTextLabel;
    }

    /**
     * Gibt den ersten Antwort-Button zurück.
     *
     * @return Der erste de.quiz.view.HexagonButton.
     */
    public JButton getAnswerButton1() {
        return answerButton1;
    }

    /**
     * Gibt den zweiten Antwort-Button zurück.
     *
     * @return Der zweite de.quiz.view.HexagonButton.
     */
    public JButton getAnswerButton2() {
        return answerButton2;
    }

    /**
     * Gibt den dritten Antwort-Button zurück.
     *
     * @return Der dritte de.quiz.view.HexagonButton.
     */
    public JButton getAnswerButton3() {
        return answerButton3;
    }

    /**
     * Gibt den vierten Antwort-Button zurück.
     *
     * @return Der vierte de.quiz.view.HexagonButton.
     */
    public JButton getAnswerButton4() {
        return answerButton4;
    }

    /**
     * Gibt den Button zum Aufrufen der nächsten Frage zurück.
     *
     * @return Der Weiter-Button.
     */
    public JButton getNextButton() {
        return nextButton;
    }
}