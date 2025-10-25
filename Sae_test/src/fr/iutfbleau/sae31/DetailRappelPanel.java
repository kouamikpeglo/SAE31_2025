package fr.iutfbleau.sae31;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

/**
 * Panneau de détail d’un rappel, permettant la modification des champs.
 * Tout est fait avec des classes externes pour éviter les classes anonymes.
 */
public class DetailRappelPanel extends JPanel {

    private PapillonFrame parent;
    private Rappel rappel;

    JTextField champTitre;
    JTextArea champContenu;
    JComboBox<Integer> comboTheme;
    JSpinner spinnerRang;
    JButton boutonEnregistrer;

    public DetailRappelPanel(PapillonFrame parent, Rappel r) {
        this.parent = parent;
        this.rappel = r;

        setLayout(new BorderLayout());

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

        // --- Boutons ---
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

    /** Met à jour l’état du bouton Enregistrer. */
    public void validerFormulaire() {
        String titre = champTitre.getText().trim();
        boolean valide = !titre.isEmpty();
        boutonEnregistrer.setEnabled(valide);
        validerChampTitre();
    }

    /** Met en évidence le champ Titre si vide. */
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