package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.util.List;

public class PapillonFrame extends JFrame {
    private RappelDAO dao;
    private List<Rappel> rappels;
    private ListeRappelsPanel listeRappelsPanel; // Panneau pour lister les rappels
    private JPanel mainPanel;

    public PapillonFrame() {
        setTitle("Papillon - Gestion des Rappels");
        setSize(400, 600);
        mainPanel = new JPanel(new CardLayout()); // Initialise mainPanel ici
        add(mainPanel, BorderLayout.CENTER); // Ajoute mainPanel à la fenêtre
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // Désactiver la fermeture par défaut

        try {
            dao = new RappelDAO();
            rappels = dao.getAllRappels();
            initUI(); // Initialiser l'interface
            afficherRappels();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Erreur de connexion à la base de données : " + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
        }

        // Écouteur pour fermer proprement la connexion à la base
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                fermerApplication();
            }
        });
    }

    // Initialiser l'interface
    private void initUI() {
        // Créer le panneau principal avec CardLayout pour les transitions
        //mainPanel = new JPanel(new CardLayout());
        listeRappelsPanel = new ListeRappelsPanel(this); // Passer "this" pour accéder aux méthodes de PapillonFrame
        mainPanel.add(listeRappelsPanel, "LISTE_RAPPELS");

        // Ajouter un bouton pour ajouter un rappel
        JButton boutonAjouter = new JButton("Nouveau Rappel");
        boutonAjouter.addActionListener(e -> {
            NouveauRappelPanel nouveauPanel = new NouveauRappelPanel(this);
            mainPanel.add(nouveauPanel, "NOUVEAU_RAPPEL");
            CardLayout cl = (CardLayout) mainPanel.getLayout();
            cl.show(mainPanel, "NOUVEAU_RAPPEL");
        });

        // Ajouter les composants à la fenêtre
        add(boutonAjouter, BorderLayout.NORTH);
        //add(mainPanel, BorderLayout.CENTER);
    }

    // Afficher les rappels (appelé après chaque modification)
    public void afficherRappels() {
        try {
            rappels = dao.getAllRappels();
            listeRappelsPanel.mettreAJourListe(rappels); // Mettre à jour le panneau de liste
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Erreur lors du chargement des rappels : " + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // Ajouter un nouveau rappel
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

    // Supprimer un rappel
    public void supprimerRappel(int id) {
        try {
            dao.deleteRappel(id);
            afficherRappels(); // Rafraîchir la liste
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Erreur lors de la suppression : " + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // Modifier un rappel
    public void modifierRappel(Rappel r) {
        try {
            dao.updateRappel(r);
            afficherRappels(); // Rafraîchir la liste
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Erreur lors de la modification : " + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // Fermer l'application proprement
    private void fermerApplication() {
        try {
            if (dao != null) {
                dao.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dispose(); // Fermer la fenêtre
        System.exit(0);
    }

    public static void main(String[] args) {
        PapillonFrame frame = new PapillonFrame();
        frame.setVisible(true);
        
    }
    public void afficherDetailRappel(Rappel r) {
        DetailRappelPanel detailPanel = new DetailRappelPanel(this, r);
        mainPanel.add(detailPanel, "DETAIL_RAPPEL");
        CardLayout cl = (CardLayout) mainPanel.getLayout();
        cl.show(mainPanel, "DETAIL_RAPPEL");
    }
    public void showListe() {
    CardLayout cl = (CardLayout) mainPanel.getLayout();
    cl.show(mainPanel, "LISTE_RAPPELS");
}

    public List<Rappel> getRappels() {
        return rappels;
    }
}
