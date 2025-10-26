package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Comparator;

/**
 * <b>ListeRappelsPanel</b> — Panneau principal affichant la liste des rappels.
 *
 * Ce panneau permet :
 * <ul>
 *     <li>De rechercher un rappel par titre,</li>
 *     <li>De trier les rappels par rang, nom ou date,</li>
 *     <li>D’accéder aux fonctionnalités de création, modification et suppression.</li>
 * </ul>
 * Les rappels sont affichés dans un {@link JList} personnalisé avec un {@link RappelCellRenderer}.
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 6.0
 *
 * @see Rappel
 * @see PapillonFrame
 * @see RappelCellRenderer
 * @see RechercheDocumentListener
 * @see TriActionListener
 */
public class ListeRappelsPanel extends JPanel {

    /** Référence vers la fenêtre principale. */
    private PapillonFrame parent;

    /** Liste graphique des rappels. */
    private JList<Rappel> listeRappels;

    /** Modèle de données associé à la liste. */
    private DefaultListModel<Rappel> model;

    /** Barre de recherche permettant de filtrer les rappels. */
    private JTextField barreRecherche;

    /** Menu déroulant pour choisir le critère de tri. */
    private JComboBox<String> menuTri;

    /**
     * Constructeur principal du panneau de liste.
     *
     * @param parent la fenêtre principale {@link PapillonFrame}
     */
    public ListeRappelsPanel(PapillonFrame parent) {
        this.parent = parent;
        setLayout(new BorderLayout());

        // --- Barre de recherche et menu de tri ---
        JPanel panneauRechercheEtTri = new JPanel(new BorderLayout());
        barreRecherche = new JTextField(20);
        menuTri = new JComboBox<>(new String[]{"Par rang", "Par nom", "Par date"});

        panneauRechercheEtTri.add(new JLabel("Rechercher : "), BorderLayout.WEST);
        panneauRechercheEtTri.add(barreRecherche, BorderLayout.CENTER);
        panneauRechercheEtTri.add(menuTri, BorderLayout.EAST);

        // Écouteurs pour la recherche et le tri
        barreRecherche.getDocument().addDocumentListener(new RechercheDocumentListener(this));
        menuTri.addActionListener(new TriActionListener(this));

        // --- Liste des rappels ---
        model = new DefaultListModel<>();
        listeRappels = new JList<>(model);
        listeRappels.setCellRenderer(new RappelCellRenderer());

        // --- Boutons d’action ---
        JButton boutonSupprimer = new JButton("Supprimer");
        boutonSupprimer.addActionListener(new SupprimerRappelListener(this, parent));

        JButton boutonModifier = new JButton("Modifier");
        boutonModifier.addActionListener(new ModifierRappelListener(this, parent));

        JButton boutonNouveau = new JButton("Nouveau");
        boutonNouveau.addActionListener(new NouveauRappelListener(parent));

        JPanel boutonsPanel = new JPanel(new FlowLayout());
        boutonsPanel.add(boutonNouveau);
        boutonsPanel.add(boutonModifier);
        boutonsPanel.add(boutonSupprimer);

        // --- Ajout des composants ---
        add(panneauRechercheEtTri, BorderLayout.NORTH);
        add(new JScrollPane(listeRappels), BorderLayout.CENTER);
        add(boutonsPanel, BorderLayout.SOUTH);

        // --- Double clic sur un rappel ---
        listeRappels.addMouseListener(new DoubleClicRappelListener(this, parent));
    }

    /**
     * Retourne le rappel actuellement sélectionné dans la liste.
     *
     * @return le {@link Rappel} sélectionné, ou {@code null} si aucun
     */
    public Rappel getSelectedRappel() {
        return listeRappels.getSelectedValue();
    }

    /**
     * Indique si un rappel est actuellement sélectionné.
     *
     * @return {@code true} si un élément est sélectionné, {@code false} sinon
     */
    public boolean hasSelectedRappel() {
        return !listeRappels.isSelectionEmpty();
    }

    /**
     * Met à jour la liste des rappels à afficher.
     *
     * @param rappels la liste de rappels à afficher
     */
    public void mettreAJourListe(List<Rappel> rappels) {
        model.clear();
        rappels.sort(Comparator.comparingInt(Rappel::getRang));
        for (Rappel r : rappels) {
            model.addElement(r);
        }
    }

    /**
     * Filtre la liste des rappels selon un texte de recherche.
     * Le filtrage se fait sur le titre du rappel, insensible à la casse.
     *
     * @param texteRecherche le texte à rechercher dans les titres
     */
    public void filtrerRappels(String texteRecherche) {
        List<Rappel> rappels = parent.getRappels();
        model.clear();
        for (Rappel r : rappels) {
            if (r.getTitre().toLowerCase().contains(texteRecherche.toLowerCase())) {
                model.addElement(r);
            }
        }
    }

    /**
     * Trie les rappels selon le critère sélectionné dans le menu déroulant.
     *
     * @param critereTri le critère choisi ("Par rang", "Par nom", ou "Par date")
     */
    public void trierRappels(String critereTri) {
        List<Rappel> rappels = parent.getRappels();
        model.clear();

        Comparator<Rappel> comparator;
        switch (critereTri) {
            case "Par nom":
                comparator = Comparator.comparing(Rappel::getTitre);
                break;

            /* case "Par date":
                comparator = Comparator.comparing(Rappel::getDate);
                break; */

            default:
                comparator = Comparator.comparingInt(Rappel::getRang);
                break;
        }

        rappels.sort(comparator);
        for (Rappel r : rappels) {
            model.addElement(r);
        }
    }

    /**
     * Retourne le texte saisi dans la barre de recherche.
     *
     * @return le texte de recherche actuel
     */
    public String getTexteRecherche() {
        return barreRecherche.getText();
    }

    /**
     * Retourne le critère actuellement sélectionné dans le menu de tri.
     *
     * @return le critère de tri sélectionné
     */
    public String getCritereTri() {
        return (String) menuTri.getSelectedItem();
    }

    /**
     * Méthode non implémentée pour un éventuel futur filtrage automatique.
     * (À supprimer ou implémenter plus tard selon les besoins.)
     *
     * @throws UnsupportedOperationException si appelée
     */
    public void filtrerRappels() {
        throw new UnsupportedOperationException("Unimplemented method 'filtrerRappels'");
    }
}