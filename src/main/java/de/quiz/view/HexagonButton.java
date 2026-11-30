package de.quiz.view;

import javax.swing.*;
import java.awt.*;

/**
 * Benutzerdefinierter Button in Form eines Hexagons.
 * Klasse erbt von JButton und passt grafische Darstellung an.
 */

public class HexagonButton extends JButton {
    /**
     * Erstellt einen neuen sechseckigen Button mit dem gewünschten Text.
     * Deaktiviert die Standard-Hintergründe von Java.
     *
     * @param text Der Text, der auf dem Button angezeigt werden soll.
     */
    public HexagonButton(String text) {
        super(text);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);

        setForeground(Color.WHITE);
        setFont(new Font("Monospaced", Font.PLAIN, 18));

        setBackground(new Color(20, 30, 120));
    }
    /**
     * Überschreibt die Standard-Zeichenmethode, um Sechseck zu zeichnen.
     * Nutzt aktuell gesetzte Hintergrundfarbe zum Ausmalen der Form.
     *
     * @param graphics Das Graphics-Objekt, das für die Zeichenoperationen verwendet wird.
     */
    @Override
    protected void paintComponent(Graphics graphics) {
        int w = getWidth();
        int h = getHeight();
        int spitze = 25;

        int[] xEcken = {0, spitze, w - spitze, w, w - spitze, spitze};
        int[] yEcken = {h / 2, 0, 0, h / 2, h, h};

        graphics.setColor(getBackground());
        graphics.fillPolygon(xEcken, yEcken, 6);
        super.paintComponent(graphics);
    }
}