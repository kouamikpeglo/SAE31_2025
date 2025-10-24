package fr.iutfbleau.sae31;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Comparator;

public class ListeRappelsPanel extends JPanel {
    private PapillonFrame parent;
    private JList<Rappel> listeRappels;
    private DefaultListModel<Rappel> model;
    private JTextField barreRecherche;
    private JComboBox<String> menuTri;

    public ListeRappelsPanel(PapillonFrame parent) {
        this.parent = parent;
        setLayout(new BorderLayout());

        // Panneau de recherche et tri
        JPanel panneauRechercheEtTri = new JPanel(new BorderLayout());
        barreRecherche = new JTextField(20);
        menuTri = new JComboBox<>(new String[]{"Par rang", "Par nom", "Par date"});

        panneauRechercheEtTri.add(new JLabel("Rechercher : "), BorderLayout.WEST);
        panneauRechercheEtTri.add(barreRecherche, BorderLayout.CENTER);
        panneauRechercheEtTri.add(menuTri, BorderLayout.EAST);

        // Écouteurs pour la recherche et le tri
        barreRecherche.getDocument().addDocumentListener(new RechercheDocumentListener());
        menuTri.addActionListener(new TriActionListener());

        // Liste des rappels
        model = new DefaultListModel<>();
        listeRappels = new JList<>(model);
        listeRappels.setCellRenderer(new RappelCellRenderer());

        // Boutons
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

        // Ajout des composants
        add(panneauRechercheEtTri, BorderLayout.NORTH);
        add(new JScrollPane(listeRappels), BorderLayout.CENTER);
        add(boutonsPanel, BorderLayout.SOUTH);

        // Écouteurs existants
        listeRappels.addMouseListener(new DoubleClicRappelListener(this, parent));
    }

    // Méthode publique pour obtenir le rappel sélectionné
    public Rappel getSelectedRappel() {
        return listeRappels.getSelectedValue();
    }

    // Méthode publique pour vérifier si un élément est sélectionné
    public boolean hasSelectedRappel() {
        return !listeRappels.isSelectionEmpty();
    }

    // Méthode pour mettre à jour la liste
    public void mettreAJourListe(List<Rappel> rappels) {
        model.clear();
        rappels.sort(Comparator.comparingInt(Rappel::getRang));
        for (Rappel r : rappels) {
            model.addElement(r);
        }
    }

    // Méthode pour filtrer les rappels
    public void filtrerRappels(String texteRecherche) {
        List<Rappel> rappels = parent.getRappels();
        model.clear();
        for (Rappel r : rappels) {
            if (r.getTitre().toLowerCase().contains(texteRecherche.toLowerCase())) {
                model.addElement(r);
            }
        }
    }

    // Méthode pour trier les rappels
    public void trierRappels(String critereTri) {
        List<Rappel> rappels = parent.getRappels();
        model.clear();
        Comparator<Rappel> comparator;
        switch (critereTri) {
            case "Par nom":
                comparator = Comparator.comparing(Rappel::getTitre);
                break;
        /*  case "Par date":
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

    // Méthode pour obtenir le texte de recherche
    public String getTexteRecherche() {
        return barreRecherche.getText();
    }

    // Méthode pour obtenir le critère de tri
    public String getCritereTri() {
        return (String) menuTri.getSelectedItem();
    }

    // Classes d'écouteurs pour la recherche et le tri
    class RechercheDocumentListener implements DocumentListener {
        @Override
        public void changedUpdate(DocumentEvent e) {
            filtrerRappels(getTexteRecherche());
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            filtrerRappels(getTexteRecherche());
        }

        @Override
        public void insertUpdate(DocumentEvent e) {
            filtrerRappels(getTexteRecherche());
        }
    }

    class TriActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            trierRappels(getCritereTri());
        }
    }

    public void filtrerRappels() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'filtrerRappels'");
    }
}