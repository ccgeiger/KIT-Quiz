package de.quiz.model;

import edu.kit.aifb.atks.opentdb4j.OpenTDB;
import edu.kit.aifb.atks.opentdb4j.Question;
import edu.kit.aifb.atks.opentdb4j.QuestionDifficulty;
import edu.kit.aifb.atks.opentdb4j.QuestionType;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Das Datenmodell (Model) des Quiz-Spiels.
 * Hier liegt die gesamte Logik: Fragen laden, Punkte zählen
 * und die Verbindung zur Historie (de.quiz.model. HistoryMaster) steuern.
 */
public class QuizModel {

    private List<Question> questions;
    private int points;
    private int aktuelleFrageIndex;
    private String currentGameId;

    // Zuständig für das Laden und Speichern der CSV-Datei
    private HistoryMaster historyMaster = new HistoryMaster();

    /**
     * Erstellt ein neues Datenmodell und setzt den Startzustand.
     */
    public QuizModel() {
        this.points = 0;
        this.aktuelleFrageIndex = 0;
    }

    /**
     * Lädt neue Fragen aus der Online-Datenbank herunter.
     *
     * @param anzahl        Die Anzahl der gewünschten Fragen.
     * @param schwierigkeit Der Schwierigkeitsgrad (EASY, MEDIUM, HARD).
     * @throws Exception Wenn das Herunterladen fehlschlägt (z.B. keine Internetverbindung).
     */
    public void ladeFragen(int anzahl, QuestionDifficulty schwierigkeit) throws Exception {
        questions = OpenTDB.fetchQuestions(anzahl, QuestionType.MULTIPLE_CHOICE, schwierigkeit, null);
        points = 0;
        aktuelleFrageIndex = 0;
        System.out.println("Game starts with  " + questions.size() + " questions!");
    }

    /**
     * Startet eine neue Spiel-Session und erzeugt eine eindeutige Game-ID
     * basierend auf der exakten aktuellen Uhrzeit.
     */
    public void starteNeuesSpiel() {
        this.currentGameId = LocalDateTime.now().toString();
        this.points = 0;
        this.aktuelleFrageIndex = 0;
        System.out.println("Your Game-ID: " + this.currentGameId);
    }


    /**
     * Speichert eine beantwortete Frage in der Historie ab.
     *
     * @param question       Die gestellte Frage.
     * @param difficulty     Der Schwierigkeitsgrad.
     * @param correct        Die richtige Antwort.
     * @param answer         Die vom Spieler gegebene Antwort.
     * @param pointsReceived Die erreichten Punkte (100 oder 0).
     */
    public void speichereAntwortInHistorie(String question, String difficulty, String correct, String answer, int pointsReceived) {
        historyMaster.addEntry(currentGameId, question, difficulty, correct, answer, pointsReceived);
    }

    /**
     * Lädt die Historie aus der CSV-Datei.
     *
     * @throws IOException Wenn die Datei nicht gelesen werden kann.
     */
    public void ladeHistorie() throws IOException {
        historyMaster.loadFromFile();
    }

    /**
     * Speichert die Historie sicher in die CSV-Datei.
     *
     * @throws IOException Wenn die Datei nicht geschrieben werden kann.
     */
    public void speichereHistorie() throws IOException {
        historyMaster.saveToFile();
    }

    // --- GETTER & SETTER --------

    /**
     * @return Die Liste der heruntergeladenen Fragen.
     */
    public List<Question> getQuestions() {
        return questions;
    }

    /**
     * @return Die aktuell in dieser Runde gesammelten Punkte.
     */
    public int getPoints() {
        return points;
    }

    /**
     * @return Die Position der aktuellen Frage (Startet bei 0).
     */
    public int getAktuelleFrageIndex() {
        return aktuelleFrageIndex;
    }

    /**
     * @return Der absolute Highscore aller bisherigen Spiele.
     */
    public int getHighscore() {
        return historyMaster.getHighscore();
    }

    /**
     * @return Die Gesamtzahl aller einzigartigen gespielten Runden.
     */
    public int getGamesPlayed() {
        return historyMaster.getGamesPlayed();
    }

    /**
     * Erhöht den Zähler, um zur nächsten Frage zu springen.
     */
    public void nextQuestion() {
        aktuelleFrageIndex++;
    }

    /**
     * Fügt dem aktuellen Punktestand 100 Punkte hinzu.
     */
    public void addPoints() {
        points += 100;
    }
}