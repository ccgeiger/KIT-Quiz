package de.quiz.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class QuizModelTest {

    @Test
    void testAddPoints() {
        QuizModel model = new QuizModel();
        model.addPoints();
        model.addPoints();

        assertEquals(200, model.getPoints(), "Die Punkte wurden nicht richtig addiert!");
    }


}