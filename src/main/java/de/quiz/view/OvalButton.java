package de.quiz.view;

import javax.swing.*;
import java.awt.*;

/**
 * Benutzerdefinierter Button mit abgerundeten Ecken (Oval).
 * Diese Klasse erbt von JButton und wird speziell für einen
 * Start-Button im Quiz verwendet.
 */

public class OvalButton extends JButton {
    /**
     * Erstellt neuen ovalen Button mit dem gewünschten Text.
     * Deaktiviert die eckigen Standard-Hintergründe von Java.
     *
     * @param text Text, der auf dem Button angezeigt werden soll.
     */
    public OvalButton(String text) {
        super(text);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);

        setForeground(Color.WHITE);
        setFont(new Font("Monospaced", Font.PLAIN, 24));
    }
    /**
     * Überschreibt die Standard-Zeichenmethode, um das abgerundete Rechteck zu malen.
     * Nutzt die aktuell gesetzte Hintergrundfarbe zum Ausmalen der Form.
     *
     * @param graphics Das Graphics-Objekt, das für die Zeichenoperationen verwendet wird.
     */
    @Override
    protected void paintComponent(Graphics graphics) {
        int w = getWidth();
        int h = getHeight();
        int eckenRundung = 60;
        graphics.setColor(new Color(20, 30, 120));
        graphics.fillRoundRect(0, 0, w, h, eckenRundung, eckenRundung);

        super.paintComponent(graphics);
    }
}
