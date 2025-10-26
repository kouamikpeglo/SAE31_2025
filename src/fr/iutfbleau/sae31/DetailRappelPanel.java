package fr.iutfbleau.sae31;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

/**
 * <b>DetailRappelPanel</b> — Panneau graphique permettant d’afficher et de modifier
 * les informations d’un rappel existant.
 * <p>
 * Ce composant présente plusieurs champs éditables : titre, contenu, thème et rang.
 * Les modifications sont validées via le bouton <i>Enregistrer</i> ou annulées via
 * le bouton <i>Annuler</i>.
 * </p>
 * <p>
 * Toutes les interactions utilisateur (écouteurs de texte, focus et actions)
 * sont déléguées à des classes externes dédiées afin d’éviter l’utilisation
 * de classes anonymes.
 * </p>
 * @see Rappel
 * @see PapillonFrame
 * @see EnregistrerRappelListener
 * @see AnnulerRappelListener
 * @see TitreDocumentListener
 * @see TitreFocusListener
 * @see ThemeRenderer
 * 
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 6.0
 */
public class DetailRappelPanel extends JPanel {

    /** Fenêtre principale (permet de revenir à la liste ou d’enregistrer). */
    private PapillonFrame parent;

    /** Rappel actuellement affiché/modifié. */
    private Rappel rappel;

    /** Champ texte pour le titre du rappel. */
    JTextField champTitre;

    /** Zone de texte pour le contenu du rappel. */
    JTextArea champContenu;

    /** Menu déroulant pour la sélection du thème. */
    JComboBox<Integer> comboTheme;

    /** Sélecteur numérique pour le rang du rappel. */
    JSpinner spinnerRang;

    /** Bouton pour enregistrer les modifications du rappel. */
    JButton boutonEnregistrer;

    /**
     * Construit le panneau de détail pour un rappel donné.
     *
     * @param parent la fenêtre principale {@link PapillonFrame} contenant ce panneau
     * @param r      le rappel {@link Rappel} à afficher et modifier
     */
    public DetailRappelPanel(PapillonFrame parent, Rappel r) {
        this.parent = parent;
        this.rappel = r;

        setLayout(new BorderLayout());

        // ----- Partie formulaire -----
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(2, 2, 2, 2);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // --- Champ titre ---
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Titre *:"), gbc);

        gbc.gridx = 1;
        champTitre = new JTextField(rappel.getTitre(), 15);
        champTitre.getDocument().addDocumentListener(new TitreDocumentListener(this));
        champTitre.addFocusListener(new TitreFocusListener(this));
        formPanel.add(champTitre, gbc);

        // --- Champ contenu ---
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Contenu:"), gbc);

        gbc.gridx = 1;
        champContenu = new JTextArea(rappel.getContenu(), 3, 15);
        champContenu.setLineWrap(true);
        champContenu.setWrapStyleWord(true);
        formPanel.add(new JScrollPane(champContenu), gbc);

        // --- Sélecteur de thème ---
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Thème:"), gbc);

        gbc.gridx = 1;
        comboTheme = new JComboBox<>();
        for (int i = 0; i < ThemePalette.getNombreThemes(); i++) {
            comboTheme.addItem(i);
        }
        comboTheme.setRenderer(new ThemeRenderer());
        comboTheme.setSelectedIndex(rappel.getTheme());
        formPanel.add(comboTheme, gbc);

        // --- Sélecteur de rang ---
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Rang:"), gbc);

        gbc.gridx = 1;
        spinnerRang = new JSpinner(new SpinnerNumberModel(rappel.getRang(), 1, 100, 1));
        formPanel.add(spinnerRang, gbc);

        // --- Label d’information ---
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        JLabel lblInfo = new JLabel("* Champs obligatoires");
        lblInfo.setForeground(Color.GRAY);
        lblInfo.setFont(lblInfo.getFont().deriveFont(Font.ITALIC, 10f));
        formPanel.add(lblInfo, gbc);

        add(formPanel, BorderLayout.CENTER);

        // ----- Partie boutons -----
        JPanel boutonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        boutonEnregistrer = new JButton("Enregistrer");
        boutonEnregistrer.addActionListener(new EnregistrerRappelListener(
                this, rappel, parent, champTitre, champContenu, comboTheme, spinnerRang
        ));

        JButton boutonAnnuler = new JButton("Annuler");
        boutonAnnuler.addActionListener(new AnnulerRappelListener(this));

        boutonsPanel.add(boutonEnregistrer);
        boutonsPanel.add(boutonAnnuler);
        add(boutonsPanel, BorderLayout.SOUTH);

        validerFormulaire();
    }

    /**
     * Vérifie la validité du champ titre et met à jour l’état
     * du bouton « Enregistrer ».
     * <p>
     * Si le titre est vide, le bouton est désactivé et le champ
     * est mis en évidence visuellement.
     * </p>
     */
    public void validerFormulaire() {
        String titre = champTitre.getText().trim();
        boolean valide = !titre.isEmpty();
        boutonEnregistrer.setEnabled(valide);
        validerChampTitre();
    }

    /**
     * Met en évidence le champ du titre s’il est vide.
     * <p>
     * Un encadré rouge est affiché et une info-bulle précise
     * que le titre est obligatoire.
     * </p>
     */
    public void validerChampTitre() {
        String titre = champTitre.getText().trim();
        if (titre.isEmpty()) {
            champTitre.setBorder(new LineBorder(Color.RED, 2));
            champTitre.setToolTipText("Le titre est obligatoire");
        } else {
            champTitre.setBorder(new LineBorder(Color.GRAY, 1));
            champTitre.setToolTipText(null);
        }
    }
}