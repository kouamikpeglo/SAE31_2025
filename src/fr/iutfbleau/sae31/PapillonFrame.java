package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
/**
 * Fenêtre principale de l'application Papillon.
 * 
 * Cette JFrame gère l'affichage des rappels et les différentes vues via un {@link CardLayout} :
 * <ul>
 *     <li>Liste des rappels</li>
 *     <li>Détail d'un rappel</li>
 *     <li>Lecture d'un rappel</li>
 *     <li>Création ou modification d'un rappel</li>
 * </ul>
 * Elle interagit avec la base de données via {@link RappelDAO} pour effectuer les opérations CRUD.
 * 
 * 
 * La fermeture de la fenêtre est gérée par {@link FermetureListener} afin de libérer correctement les ressources.
 * 
 * 
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 8.0
 * @see RappelDAO
 * @see ListeRappelsPanel
 * @see DetailRappelPanel
 * @see LectureRappelPanel
 */

public class PapillonFrame extends JFrame {
    private RappelDAO dao;
    private List<Rappel> rappels;
    private ListeRappelsPanel listeRappelsPanel;
    private JPanel mainPanel;
    private CardLayout cardLayout;

    /**
     * Constructeur.
     * <p>
     * Initialise la fenêtre principale, la connexion à la base de données et la liste des rappels.
     * Configure le layout et les listeners pour la fermeture de la fenêtre.
     * </p>
     */        

    public PapillonFrame() {
        setTitle("Papillon");
        setSize(325, 250);
        setLocationRelativeTo(null);
        setAlwaysOnTop(true);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        cardLayout = new CardLayout(); // Initialisation de cardLayout
        mainPanel = new JPanel(cardLayout);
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

    /**
     * Initialise l'interface utilisateur.
     * <p>
     * Crée et ajoute le panel de liste des rappels à la fenêtre principale.
     * </p>
     */

    private void initUI() {
        listeRappelsPanel = new ListeRappelsPanel(this);
        mainPanel.add(listeRappelsPanel, "LISTE_RAPPELS");
    }

    /**
     * Charge et affiche tous les rappels depuis la base de données.
     * <p>
     * Met à jour le panel {@link ListeRappelsPanel} avec les rappels récupérés.
     * En cas d'erreur, affiche un message.
     * </p>
     */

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

    /**
     * Ajoute un nouveau rappel à la base de données et met à jour l'affichage.
     *
     * @param r le rappel à ajouter
     */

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

    /**
     * Supprime un rappel de la base de données et met à jour l'affichage.
     *
     * @param id l'identifiant du rappel à supprimer
     */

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

    /**
     * Modifie un rappel existant dans la base de données et met à jour l'affichage.
     *
     * @param r le rappel modifié
     */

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

    /**
     * Affiche le détail d'un rappel spécifique.
     *
     * @param r le rappel à afficher
     */

    public void afficherDetailRappel(Rappel r) {
        showPanel("DETAIL_RAPPEL", new DetailRappelPanel(this, r));
    }

    /**
     * Affiche le panel de la liste des rappels.
     */  

    public void showListe() {
        cardLayout.show(mainPanel, "LISTE_RAPPELS");
    }

    /**
     * Affiche un panel spécifique dans le {@link CardLayout}.
     * <p>
     * Si le panel n'existe pas encore, il est ajouté.
     * </p>
     *
     * @param name  nom du panel
     * @param panel instance du panel à afficher
     */

    public void showPanel(String name, JPanel panel) {
        if (!panelExiste(name)) {
            mainPanel.add(panel, name);
        }
        cardLayout.show(mainPanel, name);
    }

    /**
     * Vérifie si un panel identifié par son nom existe déjà.
     *
     * @param name nom du panel
     * @return true si le panel existe, false sinon
     */

    private boolean panelExiste(String name) {
        for (Component c : mainPanel.getComponents()) {
            if (name.equals(c.getName())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Ferme l'application en libérant les ressources.
     * <p>
     * Ferme la connexion à la base de données et ferme la fenêtre principale.
     * </p>
     */

    protected void fermerApplication() {
        try {
            if (dao != null) dao.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dispose();
    }

    /**
     * Retourne la liste actuelle des rappels.
     *
     * @return liste des rappels
     */

    public List<Rappel> getRappels() {
        return rappels;
    }
    
    /**
     * Affiche un rappel en mode lecture seule.
     *
     * @param rappel le rappel à afficher
     */

    public void showLecture(Rappel rappel) {
        LectureRappelPanel lecturePanel = new LectureRappelPanel(this, rappel);
        mainPanel.add(lecturePanel, "LECTURE_RAPPEL");
        cardLayout.show(mainPanel, "LECTURE_RAPPEL");
    }
}