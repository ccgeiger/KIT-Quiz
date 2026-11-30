package de.quiz.model;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Verwaltet die Speicherdaten des Quiz-Spiels.
 * Diese Klasse speichert Spielverläufe in einer CSV-Datei und
 * berechnet daraus Statistiken wie den Highscore oder die Anzahl der Spiele.
 */
public class HistoryMaster {

    private String dateiname = "src/main/resources/quiz_history.csv";
    private List<String> history = new ArrayList<>();

    public HistoryMaster() {
    }
    protected HistoryMaster(String testPfad) {
        this.dateiname= testPfad;
    }
    /**
     * Fügt einen neuen Spielzug (eine beantwortete Frage) zur internen Liste hinzu.
     *
     * @param gameId  Die eindeutige ID des aktuellen Spiels.
     * @param question Die gestellte Frage.
     * @param diff     Der Schwierigkeitsgrad.
     * @param correct  Die richtige Antwort.
     * @param answer   Die vom Spieler gegebene Antwort.
     * @param points   Die erreichten Punkte für diese Frage.
     */
    public void addEntry(String gameId, String question, String diff, String correct, String answer, int points) {
        String zeile = gameId + ";" + question + ";" + diff + ";" + correct + ";" + answer + ";" + points;
        history.add(zeile);
    }

    /**
     * Speichert die komplette, aktuelle Historie in die CSV-Datei.
     * Überschreibt dabei die alte Datei mit den neuen, aktualisierten Daten.
     *
     * @throws IOException Wenn beim Schreiben der Datei ein Fehler auftritt.
     */
    public void saveToFile() throws IOException {
        try (PrintWriter printWriter = new PrintWriter(new FileWriter(dateiname))) {
            // Kopfzeile schreiben
            printWriter.println("game_id;question;difficulty;correct_answer;answer;points");

            // Alle gespeicherten Züge in die Datei schreiben
            for (String zeile : history) {
                printWriter.println(zeile);
            }
        }
    }

    /**
     * Lädt alte Spielstände aus der CSV-Datei in den internen Speicher.
     * Wenn noch keine Datei existiert, passiert nichts.
     *
     * @throws IOException Wenn beim Lesen der Datei ein Fehler auftritt.
     */
    public void loadFromFile() throws IOException {
        System.out.println("Loading history master...");

        Path filePath = Path.of(dateiname);
        if (!Files.exists(filePath)) return;

        history.clear(); // Alten Speicher leeren, bevor neu geladen wird

        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;
            br.readLine(); // Überspringt die Überschrift in der CSV

            while ((line = br.readLine()) != null) {
                history.add(line);
            }
        }
    }

    /**
     * Berechnet den absoluten Highscore aus allen gespeicherten Spielen.
     *
     * @return Die höchste erreichte Punktzahl eines einzelnen Spiels.
     */
    public int getHighscore() {
        Map<String, Integer> punkteProSpiel = new HashMap<>();

        // Einsortieren
        for (String entry : history) {
            String[] parts = entry.split(";");
            String gameId = parts[0];
            int points = Integer.parseInt(parts[5]);

            // Holt die bisherigen Punkte und addiert die neuen dazu
            int bisherigePunkte = punkteProSpiel.getOrDefault(gameId, 0);
            punkteProSpiel.put(gameId, bisherigePunkte + points);
        }

        int max = 0;
        for (int totalPoints : punkteProSpiel.values()) {
            if (totalPoints > max) {
                max = totalPoints;
            }
        }
        return max;
    }

    /**
     * Ermittelt die Gesamtanzahl der bisher gespielten Runden.
     *
     * @return Die Anzahl der einzigartigen Spiele (Game-IDs).
     */
    public int getGamesPlayed() {
        Set<String> einzigartigeSpiele = new HashSet<>();

        for (String entry : history) {
            String[] parts = entry.split(";");
            einzigartigeSpiele.add(parts[0]);
        }

        return einzigartigeSpiele.size();
    }
}