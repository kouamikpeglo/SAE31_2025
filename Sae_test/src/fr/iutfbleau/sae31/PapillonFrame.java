package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class PapillonFrame extends JFrame {
    private RappelDAO dao;
    private List<Rappel> rappels;
    private ListeRappelsPanel listeRappelsPanel;
    private JPanel mainPanel;

    public PapillonFrame() {
        setTitle("Papillon - Gestion des Rappels");
        setSize(325, 250);
        setLocationRelativeTo(null);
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

        addWindowListener(new FermetureListener(this));
    }

    private void initUI() {
        listeRappelsPanel = new ListeRappelsPanel(this);
        mainPanel.add(listeRappelsPanel, "LISTE_RAPPELS");
    }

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

    public void afficherDetailRappel(Rappel r) {
        showPanel("DETAIL_RAPPEL", new DetailRappelPanel(this, r));
    }

    public void showListe() {
        CardLayout cl = (CardLayout) mainPanel.getLayout();
        cl.show(mainPanel, "LISTE_RAPPELS");
    }

    public void showPanel(String name, JPanel panel) {
        if (!panelExiste(name)) {
            mainPanel.add(panel, name);
        }
        ((CardLayout) mainPanel.getLayout()).show(mainPanel, name);
    }

    private boolean panelExiste(String name) {
        for (Component c : mainPanel.getComponents()) {
            if (name.equals(c.getName())) {
                return true;
            }
        }
        return false;
    }

    protected void fermerApplication() {
        try {
            if (dao != null) dao.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dispose();
    }

    public List<Rappel> getRappels() {
        return rappels;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                PapillonFrame frame = new PapillonFrame();
                frame.setVisible(true);
            }
        });
    }
}