

public class Rappel{
    private int id;
    private String titre;
    private String contenu;
    private int theme;
    private int rang;

    public Rappel(int id, String titre, String contenu, int theme, int rang) {
        this.id = id;
        this.titre = titre;
        this.contenu = contenu;
        this.theme = theme;
        this.rang = rang;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getTitre() {
        return titre;
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }
    public int getContenu() {
        return contenu;
    }
    public void setContenu(String contenu) {
        this.contenu = contenu;
    }
    public int getTheme() {
        return theme;
    }
    public void setTheme(int theme) {
        this.theme = theme;
    }
    public int getRang() {
        return rang;
    }
    public void setRang(int rang) {
        this.rang = rang;
    }

    @Override

    public String toString() {
        return  titre;
    }
}