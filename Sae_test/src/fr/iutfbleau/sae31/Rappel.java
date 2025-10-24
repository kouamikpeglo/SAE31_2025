package fr.iutfbleau.sae31;

/**
 * Représente un rappel avec un titre, un contenu, un thème et un rang.
 */
public class Rappel {
    private int id;
    private String titre;
    private String contenu;
    private int theme;
    private int rang;
    private String date;

    public Rappel(int id, String titre, String contenu, int theme, int rang, String date) {
        this.id = id;
        this.titre = titre;
        this.contenu = contenu;
        this.theme = theme;
        this.rang = rang;
        this.date = date;
    }

    // Getters et setters
    public int getId() { return id; }
    public String getTitre() { return titre; }
    public String getContenu() { return contenu; }
    public int getTheme() { return theme; }
    public int getRang() { return rang; }
    public String getDate() {  // Méthode pour obtenir la date
        return date;
    }

   

    public void setTitre(String titre) { this.titre = titre; }
    public void setContenu(String contenu) { this.contenu = contenu; }
    public void setTheme(int theme) { this.theme = theme; }
    public void setRang(int rang) { this.rang = rang; }
    public void setDate(String date) { this.date = date;
}
}