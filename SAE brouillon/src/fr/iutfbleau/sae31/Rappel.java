package fr.iutfbleau.sae31;

import java.awt.Color;

public class Rappel {
    private int id;
    private String titre;
    private String contenu;
    private int theme;
    private int rang;

    // Tableau de couleurs pour les thèmes
    private static final Color[] THEME_COLORS = {
        new Color(255, 204, 204), // Thème 0 : Rose pâle
        new Color(204, 255, 204), // Thème 1 : Vert pâle
        new Color(204, 204, 255), // Thème 2 : Bleu pâle
        new Color(255, 255, 204), // Thème 3 : Jaune pâle
        new Color(255, 204, 255)  // Thème 4 : Violet pâle
    };

    public Rappel(int id, String titre, String contenu, int theme, int rang) {
        this.id = id;
        this.titre = titre;
        this.contenu = contenu;
        this.theme = theme;
        this.rang = rang;
    }

    // Getters et setters
    public int getId() { return id; }
    public String getTitre() { return titre; }
    public String getContenu() { return contenu; }
    public int getTheme() { return theme; }
    public int getRang() { return rang; }
    public void setTitre(String titre) { this.titre = titre; }
    public void setContenu(String contenu) { this.contenu = contenu; }
    public void setTheme(int theme) { this.theme = theme; }
    public void setRang(int rang) { this.rang = rang; }

    public static Color getColorForTheme(int theme) {
        if (theme >= 0 && theme < THEME_COLORS.length) {
            return THEME_COLORS[theme];
        }
        return Color.WHITE;
    }
}