package de.quiz.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Die Startansicht (View) für das Quiz.
 * Hier kann der Spieler die Einstellungen (Anzahl der Fragen, Schwierigkeit)
 * festlegen und sieht seine bisherigen Statistiken (Highscore, gespielte Spiele).
 */
public class StartScreen extends JPanel {

    private JComboBox<String> difficultyBox;
    private JSpinner questionCountSpinner;
    private JButton startButton;
    private JLabel stats;

    /**
     * Erstellt den Startbildschirm und ordnet alle Elemente
     * wie Titel, Einstellungen und den Start-Button übersichtlich an.
     */
    public StartScreen() {
        // Haupt-Hintergrund und Layout
        setBackground(new Color(11, 11, 68));
        setLayout(new BorderLayout(30, 30));
        setBorder(new EmptyBorder(50, 50, 50, 50));

        // --- 1. Kopfzeile (Titel) ---
        JLabel titelText = new JLabel("<html>Willkommen<br>beim KIT-Quiz!</html>");
        titelText.setFont(new Font("Monospaced", Font.ITALIC | Font.BOLD, 46));
        titelText.setForeground(Color.WHITE);
        titelText.setHorizontalAlignment(SwingConstants.LEFT);
        add(titelText, BorderLayout.NORTH);

        // --- 2. Mitte (Zwei Spalten: Stats und Einstellungen) ---
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 50, 0));
        centerPanel.setOpaque(false);

        // Linke Spalte (Statistiken)
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 20));
        leftPanel.setOpaque(false);

        stats = new JLabel("<html>Highscore: 0<br><br>Gespielte Spiele: 0</html>");
        stats.setFont(new Font("Monospaced", Font.PLAIN, 20));
        stats.setForeground(Color.WHITE);
        leftPanel.add(stats);
        centerPanel.add(leftPanel);

        // Rechte Spalte (Einstellungen)
        JPanel rightPanel = new JPanel(new GridLayout(6, 1, 0, 5));
        rightPanel.setOpaque(false);

        JLabel anzahlLabel = new JLabel("Anzahl Fragen:");
        anzahlLabel.setForeground(Color.WHITE);
        anzahlLabel.setFont(new Font("Monospaced", Font.BOLD, 18));
        rightPanel.add(anzahlLabel);

        SpinnerModel spinnerModel = new SpinnerNumberModel(10, 5, 50, 1);
        questionCountSpinner = new JSpinner(spinnerModel);
        questionCountSpinner.setFont(new Font("Monospaced", Font.BOLD, 18));
        rightPanel.add(questionCountSpinner);

        // Platzhalter für etwas Abstand
        rightPanel.add(new JLabel(""));

        JLabel diffLabel = new JLabel("Schwierigkeit:");
        diffLabel.setForeground(Color.WHITE);
        diffLabel.setFont(new Font("Monospaced", Font.BOLD, 18));
        rightPanel.add(diffLabel);

        String[] difficulties = {"Easy", "Medium", "Hard"};
        difficultyBox = new JComboBox<>(difficulties);
        difficultyBox.setSelectedItem("Medium");
        difficultyBox.setFont(new Font("Monospaced", Font.BOLD, 18));
        rightPanel.add(difficultyBox);

        centerPanel.add(rightPanel);
        add(centerPanel, BorderLayout.CENTER);

        // --- 3. Fußzeile (Start Button) ---
        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);

        startButton = new OvalButton("Start Quiz");
        startButton.setPreferredSize(new Dimension(250, 60));
        bottomPanel.add(startButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * Gibt den Start-Button zurück.
     *
     * @return Der ovale Start-Button.
     */
    public JButton getStartButton() {
        return startButton;
    }

    /**
     * Gibt das Eingabefeld für die Fragenanzahl zurück.
     *
     * @return Der JSpinner für die Fragenanzahl.
     */
    public JSpinner getQuestionCountSpinner() {
        return questionCountSpinner;
    }

    /**
     * Gibt das Dropdown-Menü für die Schwierigkeit zurück.
     *
     * @return Die JComboBox mit den Schwierigkeitsgraden.
     */
    public JComboBox<String> getDifficultyBox() {
        return difficultyBox;
    }

    /**
     * Gibt das Label mit den Spielerstatistiken zurück.
     *
     * @return Das Statistik-Label (Highscore und gespielte Spiele).
     */
    public JLabel getStats() {
        return stats;
    }
}