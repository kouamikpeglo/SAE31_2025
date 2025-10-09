package fr.iut.fbleau.sae31.vue;

import javax.swing.*;
import java.awt.*;
import fr.iut.fbleau.sae31.model.Theme;

/**
 * Permet d’afficher un rappel coloré selon son thème (ou en gris si achromatique).
 */
public class DansLeTheme extends JPanel {
    private Theme theme;
    private String texte;

    public DansLeTheme(String texte, Theme theme) {
        this.theme = theme;
        this.texte = texte;
        this.setPreferredSize(new Dimension(200, 40));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(theme.getCouleur());
        g.fillRoundRect(5, 5, getWidth() - 10, getHeight() - 10, 10, 10);
        g.setColor(Color.BLACK);
        g.drawString(texte, 15, getHeight() / 2 + 5);
    }
}