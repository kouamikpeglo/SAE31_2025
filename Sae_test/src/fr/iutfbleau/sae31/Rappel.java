package fr.iutfbleau.sae31;

/**
 * Représente un rappel avec un identifiant, un titre, un contenu, un thème, un rang et une date.
 * <p>
 * Un rappel est une note ou une information que l'on souhaite conserver et organiser
 * par thème et par rang de priorité. La date correspond à la date du rappel.
 * </p>
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 4.0
 */
public class Rappel {

    private int id;
    private String titre;
    private String contenu;
    private int theme;
    private int rang;
    private String date;

    /**
     * Construit un nouveau rappel avec toutes ses informations.
     *
     * @param id      l'identifiant unique du rappel
     * @param titre   le titre du rappel
     * @param contenu le contenu du rappel
     * @param theme   le thème du rappel (représenté par un entier)
     * @param rang    le rang ou la priorité du rappel
     * @param date    la date du rappel sous forme de chaîne
     */
    public Rappel(int id, String titre, String contenu, int theme, int rang, String date) {
        this.id = id;
        this.titre = titre;
        this.contenu = contenu;
        this.theme = theme;
        this.rang = rang;
        this.date = date;
    }

    /**
     * Retourne l'identifiant du rappel.
     *
     * @return l'identifiant du rappel
     */
    public int getId() { return id; }

    /**
     * Retourne le titre du rappel.
     *
     * @return le titre du rappel
     */
    public String getTitre() { return titre; }

    /**
     * Retourne le contenu du rappel.
     *
     * @return le contenu du rappel
     */
    public String getContenu() { return contenu; }

    /**
     * Retourne le thème du rappel.
     *
     * @return le thème du rappel
     */
    public int getTheme() { return theme; }

    /**
     * Retourne le rang ou la priorité du rappel.
     *
     * @return le rang du rappel
     */
    public int getRang() { return rang; }

    /**
     * Retourne la date du rappel.
     *
     * @return la date du rappel sous forme de chaîne
     */
    public String getDate() { return date; }

    /**
     * Définit le titre du rappel.
     *
     * @param titre le nouveau titre
     */
    public void setTitre(String titre) { this.titre = titre; }

    /**
     * Définit le contenu du rappel.
     *
     * @param contenu le nouveau contenu
     */
    public void setContenu(String contenu) { this.contenu = contenu; }

    /**
     * Définit le thème du rappel.
     *
     * @param theme le nouveau thème
     */
    public void setTheme(int theme) { this.theme = theme; }

    /**
     * Définit le rang ou la priorité du rappel.
     *
     * @param rang le nouveau rang
     */
    public void setRang(int rang) { this.rang = rang; }

    /**
     * Définit la date du rappel.
     *
     * @param date la nouvelle date sous forme de chaîne
     */
    public void setDate(String date) { this.date = date; }
}
