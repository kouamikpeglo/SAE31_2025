package fr.iutfbleau.sae31;

public class Rappel {
    private String titre;
    private String contenu;
    private int theme;  // 0 à 4 pour les 5 thèmes
    private int rang;

    public Rappel(String titre, String contenu, int theme, int rang) {
        this.titre = titre;
        this.contenu = contenu;
        this.theme = theme;
        this.rang = rang;
    }

    // Getters et setters
    public String getTitre() { return titre; }
    public String getContenu() { return contenu; }
    public int getTheme() { return theme; }
    public int getRang() { return rang; }

    @Override
    public String toString() {
        return titre;
    }
}
