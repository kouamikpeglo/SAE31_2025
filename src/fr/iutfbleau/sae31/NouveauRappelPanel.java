package fr.iutfbleau.sae31;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.time.LocalDateTime;

/**
 * Panneau pour créer un nouveau rappel.
 * 
 * Ce panel permet à l’utilisateur de saisir les informations d’un nouveau rappel :
 * <ul>
 *     <li>Titre (champ obligatoire)</li>
 *     <li>Contenu</li>
 *     <li>Thème (sélection parmi plusieurs couleurs)</li>
 *     <li>Rang (valeur numérique de 1 à 100)</li>
 * </ul>
 * Le bouton "Enregistrer" n’est activé que si le titre est renseigné. Un bouton "Annuler" permet
 * de revenir à la liste des rappels.
 * 
 * 
 * L’enregistrement crée un objet {@link Rappel} avec la date de création actuelle et l’ajoute
 * à la fenêtre principale {@link PapillonFrame}.
 * 
 * 
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 7.0
 * @see PapillonFrame
 * @see Rappel
 * @see ThemeRenderer
 */

public class NouveauRappelPanel extends JPanel {

    private final PapillonFrame parent;
    private final JTextField txtTitre;
    private final JTextArea txtContenu;
    private final JComboBox<Integer> cbTheme;
    private final JSpinner spRang;
    private final JButton btnValider;

     /**
     * Constructeur.
     * <p>
     * Initialise le formulaire et configure les écouteurs pour validation en temps réel et
     * actions des boutons.
     * </p>
     *
     * @param parent la fenêtre principale gérant les panneaux et la liste des rappels
     */

    public NouveauRappelPanel(PapillonFrame parent) {
        this.parent = parent;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Titre (champ obligatoire)
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Titre * :"), gbc);

        gbc.gridx = 1;
        txtTitre = new JTextField(20);
        txtTitre.getDocument().addDocumentListener(new TitreDocumentListener(this));
        txtTitre.addFocusListener(new TitreFocusListener(this));
        add(txtTitre, gbc);

        // Contenu
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Contenu :"), gbc);

        gbc.gridx = 1;
        txtContenu = new JTextArea(5, 20);
        txtContenu.setLineWrap(true);
        txtContenu.setWrapStyleWord(true);
        add(new JScrollPane(txtContenu), gbc);

        // Thème
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Thème :"), gbc);

        gbc.gridx = 1;
        cbTheme = new JComboBox<>(new Integer[]{0, 1, 2, 3, 4});
        cbTheme.setRenderer(new ThemeRenderer());
        add(cbTheme, gbc);

        // Rang
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("Rang :"), gbc);

        gbc.gridx = 1;
        spRang = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        add(spRang, gbc);

        // Label d'information
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        JLabel lblInfo = new JLabel("* Champs obligatoires");
        lblInfo.setForeground(Color.GRAY);
        lblInfo.setFont(lblInfo.getFont().deriveFont(Font.ITALIC, 11f));
        add(lblInfo, gbc);

        // Boutons
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel boutons = new JPanel(new FlowLayout());

        btnValider = new JButton("Enregistrer");
        btnValider.addActionListener(e -> enregistrerRappel());
        btnValider.setEnabled(false); // Désactivé au départ

        JButton btnAnnuler = new JButton("Annuler");
        btnAnnuler.addActionListener(e -> parent.showListe());

        boutons.add(btnValider);
        boutons.add(btnAnnuler);
        add(boutons, gbc);

        // Validation initiale
        validerFormulaire();
    }

    /**
     * Valide le formulaire en temps réel.
     * <p>
     * Active ou désactive le bouton "Enregistrer" selon que le champ titre est renseigné ou non.
     * </p>
     */
        void validerFormulaire() {
        String titre = txtTitre.getText().trim();
        boolean titreValide = !titre.isEmpty();

        btnValider.setEnabled(titreValide);

        validerChampTitre();
    }

    /**
     * Valide visuellement le champ titre.
     * <p>
     * Si le champ titre est vide, un contour rouge est appliqué et un tooltip d’avertissement est affiché.
     * Sinon, le contour redevient gris et le tooltip est supprimé.
     * </p>
     */

    void validerChampTitre() {
        String titre = txtTitre.getText().trim();

        if (titre.isEmpty()) {
            txtTitre.setBorder(new LineBorder(Color.RED, 2));
            txtTitre.setToolTipText("Le titre est obligatoire");
        } else {
            txtTitre.setBorder(new LineBorder(Color.GRAY, 1));
            txtTitre.setToolTipText(null);
        }
    }

    /**
     * Crée et enregistre un nouveau rappel.
     * <p>
     * Vérifie que le titre est renseigné, crée un {@link Rappel}, l’ajoute via
     * {@link PapillonFrame#ajouterNouveauRappel(Rappel)} et réinitialise le formulaire.
     * En cas d’erreur, affiche un message d’erreur.
     * </p>
     */

        private void enregistrerRappel() {
        String titre = txtTitre.getText().trim();
        String contenu = txtContenu.getText().trim();
        int theme = (int) cbTheme.getSelectedItem();
        int rang = (int) spRang.getValue();
        String dateCreation = LocalDateTime.now().toString();

        if (titre.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Le titre est obligatoire pour créer un rappel.",
                    "Champ manquant",
                    JOptionPane.WARNING_MESSAGE);
            txtTitre.requestFocusInWindow();
            return;
        }

        Rappel nouveau = new Rappel(0, titre, contenu, theme, rang, dateCreation);

        try {
            parent.ajouterNouveauRappel(nouveau);
            reinitialiserFormulaire();
            parent.showListe();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Erreur lors de la création du rappel : " + ex.getMessage(),
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Réinitialise le formulaire.
     * <p>
     * Vide le champ titre et contenu, remet le thème et le rang à leurs valeurs par défaut,
     * et valide le formulaire pour désactiver le bouton si nécessaire.
     * </p>
     */
    
     protected void reinitialiserFormulaire() {
        txtTitre.setText("");
        txtContenu.setText("");
        cbTheme.setSelectedIndex(0);
        spRang.setValue(1);
        validerFormulaire();
    }
}