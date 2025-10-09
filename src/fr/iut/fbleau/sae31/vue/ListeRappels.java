package fr.iut.fbleau.sae31.vue;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import fr.iut.fbleau.sae31.model.Rappel;

/**
 * Affiche la liste des rappels dans la fenêtre principale.
 */
public class ListeRappels extends JPanel {
    private java.util.List<Rappel> rappels;

    public ListeRappels() {
        this.rappels = new ArrayList<>();
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    }

    public void ajouterRappel(Rappel r) {
        this.rappels.add(r);
        this.add(new DansLeTheme(r.getTitre(), r.getTheme()));
        this.revalidate();
        this.repaint();
    }

    public void vider() {
        this.removeAll();
        this.rappels.clear();
        this.revalidate();
        this.repaint();
    }
}
