package de.quiz.model;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class HistoryMasterTest {

    @Test
    void addEntry() {
    }

    @Test
    void saveToFile() {
    }

    @Test
    void loadFromFile() throws IOException {
        String fakePfad = "src/test/resources/quiz_history_test.csv";
        HistoryMaster testMaster = new HistoryMaster(fakePfad);
        testMaster.loadFromFile();
        assertEquals(1, testMaster.getGamesPlayed(), "Es sollte genau 1 Spiel geladen worden sein!");
    }

    @Test
    void getHighscore() {
    }

    @Test
    void getGamesPlayed() {
    }

    @Test
    void ladeFragen() {

    }

    @Test
    void starteNeuesSpiel() {
    }

    @Test
    void speichereAntwortInHistorie() {
    }




}