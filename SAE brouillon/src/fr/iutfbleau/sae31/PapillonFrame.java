package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;

public class PapillonFrame extends JFrame {
    private RappelDAO dao;
    private List<Rappel> rappels;
    private ListeRappelsPanel listeRappelsPanel;
    private JPanel mainPanel;

    public PapillonFrame() {
        setTitle("Papillon - Gestion des Rappels");
        setSize(400, 400);
        setLocationRelativeTo(null); // Centrer la fenêtre
        setAlwaysOnTop(true);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        mainPanel = new JPanel(new CardLayout());
        add(mainPanel, BorderLayout.CENTER);

        try {
            dao = new RappelDAO();
            rappels = dao.getAllRappels();
            initUI();
            afficherRappels();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Erreur de connexion à la base de données : " + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
        }

        // Écouteur de fermeture propre (classe interne nommée)
        addWindowListener(new FermetureListener());
    }

    /** Initialiser l'interface */
    private void initUI() {
        listeRappelsPanel = new ListeRappelsPanel(this);
        mainPanel.add(listeRappelsPanel, "LISTE_RAPPELS");
    }

    /** Afficher ou mettre à jour la liste des rappels */
    public void afficherRappels() {
        try {
            rappels = dao.getAllRappels();
            listeRappelsPanel.mettreAJourListe(rappels);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Erreur lors du chargement des rappels : " + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Ajouter un nouveau rappel */
    public void ajouterNouveauRappel(Rappel r) {
        try {
            dao.ajouterRappel(r);
            afficherRappels();
            showListe();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Erreur lors de l'ajout du rappel : " + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Supprimer un rappel */
    public void supprimerRappel(int id) {
        try {
            dao.deleteRappel(id);
            afficherRappels();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Erreur lors de la suppression : " + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Modifier un rappel */
    public void modifierRappel(Rappel r) {
        try {
            dao.updateRappel(r);
            afficherRappels();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Erreur lors de la modification : " + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Afficher le détail d’un rappel */
    public void afficherDetailRappel(Rappel r) {
        showPanel("DETAIL_RAPPEL", new DetailRappelPanel(this, r));
    }

    /** Afficher la liste principale */
    public void showListe() {
        CardLayout cl = (CardLayout) mainPanel.getLayout();
        cl.show(mainPanel, "LISTE_RAPPELS");
    }

    /** Afficher un panneau dans le CardLayout sans doublon */
    public void showPanel(String name, JPanel panel) {
        if (!panelExiste(name)) {
            mainPanel.add(panel, name);
        }
        ((CardLayout) mainPanel.getLayout()).show(mainPanel, name);
    }

    /** Vérifie si un panneau est déjà enregistré dans le CardLayout */
    private boolean panelExiste(String name) {
        for (Component c : mainPanel.getComponents()) {
            if (name.equals(mainPanel.getLayout().toString())) {
                return true;
            }
        }
        return false;
    }

    /** Fermer proprement l’application */
    private void fermerApplication() {
        try {
            if (dao != null) dao.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dispose();
    }

    /** Getter pour la liste de rappels */
    public List<Rappel> getRappels() {
        return rappels;
    }

    /** Classe interne : écouteur pour la fermeture de la fenêtre */
    private class FermetureListener extends WindowAdapter {
        @Override
        public void windowClosing(WindowEvent e) {
            fermerApplication();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PapillonFrame frame = new PapillonFrame();
            frame.setVisible(true);
        });
    }
}
