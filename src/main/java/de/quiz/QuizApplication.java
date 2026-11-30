package de.quiz;

import de.quiz.controller.QuizController;
import de.quiz.model.QuizModel;
import de.quiz.view.GameScreen;
import de.quiz.view.StartScreen;

import java.awt.*;
import java.io.IOException;
import javax.swing.*;

/**
 * Das Hauptfenster des Quiz-Spiels.
 * Diese Klasse erbt von JFrame und verwaltet als zentraler Dreh- und Angelpunkt
 * den Programmstart, das CardLayout zum Wechseln der Bildschirme sowie
 * das automatische Laden und Speichern der Historie.
 */
public class QuizApplication extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPane;

    /**
     * Erstellt das Hauptfenster, initialisiert die Benutzeroberfläche,
     * lädt die Spielhistorie und verknüpft die Views mit dem Controller.
     */
    public QuizApplication() {
        // Grundeinstellungen für das Fenster
        setTitle("QuizKIT - Wer wird Millionär? -  Celine Geiger");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null); // Zentriert das Fenster auf dem Bildschirm

        // Container und CardLayout vorbereiten
        Container c = getContentPane();
        cardLayout = new CardLayout();
        contentPane = new JPanel(cardLayout);

        // --- 1. Karte: Startbildschirm (inklusive ScrollPane bei kleinen Fenstern) ---
        StartScreen startScreen = new StartScreen();
        JScrollPane startScroll = new JScrollPane(startScreen);
        startScroll.setBorder(null); // Entfernt den Standard-Rahmen der ScrollPane
        contentPane.add(startScroll, "de.quiz.view.StartScreen");

        // --- 2. Karte: Spielbildschirm ---
        GameScreen gameScreen = new GameScreen();
        JScrollPane gameScroll = new JScrollPane(gameScreen);
        gameScroll.setBorder(null);
        contentPane.add(gameScroll, "de.quiz.view.GameScreen");

        c.add(contentPane, BorderLayout.CENTER);

        // Datenmodell erstellen und versuchen, alte Spielstände zu laden
        QuizModel quizModel = new QuizModel();
        try {
            quizModel.ladeHistorie();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Fehler beim Laden der alten Spielstände!\nDas Spiel startet mit einer leeren Historie.\n(" + e.getMessage() + ")",
                    "Dateifehler",
                    JOptionPane.WARNING_MESSAGE);
        }

        // Controller erstellen (Verbindet Datenmodell mit den Ansichten)
        QuizController quizController = new QuizController(startScreen, gameScreen, this, quizModel);

        // WindowListener hinzufügen: Speichert die CSV-Datei automatisch beim Schließen
        this.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                try {
                    quizModel.speichereHistorie();
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null,
                            "Achtung, die Spielstände konnten nicht gespeichert werden!\n(" + ex.getMessage() + ")",
                            "Speicherfehler",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Zum Start den de.quiz.view.StartScreen anzeigen
        cardLayout.show(contentPane, "de.quiz.view.StartScreen");
    }

    /**
     * Wechselt die aktuelle Ansicht des Hauptfensters.
     *
     * @param screenName Der Name des anzuzeigenden Bildschirms ("de.quiz.view.StartScreen" oder "de.quiz.view.GameScreen").
     */
    public void showScreen(String screenName) {
        cardLayout.show(contentPane, screenName);
    }

    /**
     * Die Main-Methode. Startpunkt des gesamten Java-Programms.
     *
     * @param args Optionale Start-Argumente für die Konsole (werden nicht verwendet).
     */
    public static void main(String[] args) {
        // Fenster erstellen und sichtbar machen
        QuizApplication window = new QuizApplication();
        window.setVisible(true);
    }
}