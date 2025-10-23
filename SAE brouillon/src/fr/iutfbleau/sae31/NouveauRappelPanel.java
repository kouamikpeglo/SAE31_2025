package fr.iutfbleau.sae31;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public class NouveauRappelPanel extends JPanel {
    private PapillonFrame parent;
    private JTextField txtTitre;
    private JTextArea txtContenu;
    private JComboBox<Integer> cbTheme;
    private JSpinner spRang;
    private JButton btnValider;

    public NouveauRappelPanel(PapillonFrame parent) {
        this.parent = parent;
        setLayout(new BorderLayout());

        // Panel principal pour les champs
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(5, 5, 5, 5)); // Marges réduites
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(2, 2, 2, 2); // Marges intérieures réduites
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Titre (champ obligatoire)
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Titre *:"), gbc);
        gbc.gridx = 1;
        txtTitre = new JTextField(15); // Taille réduite
        txtTitre.getDocument().addDocumentListener(new DocumentListener() {
            public void changedUpdate(DocumentEvent e) { validerFormulaire(); }
            public void removeUpdate(DocumentEvent e) { validerFormulaire(); }
            public void insertUpdate(DocumentEvent e) { validerFormulaire(); }
        });
        txtTitre.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) { /* Rien à faire */ }

            @Override
            public void focusLost(FocusEvent e) {
                validerChampTitre();
            }
        });
        formPanel.add(txtTitre, gbc);

        // Contenu
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Contenu:"), gbc);
        gbc.gridx = 1;
        txtContenu = new JTextArea(3, 15); // Taille réduite
        txtContenu.setLineWrap(true);
        txtContenu.setWrapStyleWord(true);
        formPanel.add(new JScrollPane(txtContenu), gbc);

        // Thème
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Thème:"), gbc);
        gbc.gridx = 1;
        cbTheme = new JComboBox<>(new Integer[]{0, 1, 2, 3, 4});
        cbTheme.setRenderer(new ColorComboBoxRenderer());
        formPanel.add(cbTheme, gbc);

        // Rang
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Rang:"), gbc);
        gbc.gridx = 1;
        spRang = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        formPanel.add(spRang, gbc);

        // Label d'information
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        JLabel lblInfo = new JLabel("* Champs obligatoires");
        lblInfo.setForeground(Color.GRAY);
        lblInfo.setFont(lblInfo.getFont().deriveFont(Font.ITALIC, 10f)); // Taille de police réduite
        formPanel.add(lblInfo, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Panel pour les boutons
        JPanel boutonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5)); // Espacement réduit
        btnValider = new JButton("Enregistrer");
        btnValider.addActionListener(e -> enregistrerRappel());
        btnValider.setEnabled(false);

        JButton btnAnnuler = new JButton("Annuler");
        btnAnnuler.addActionListener(e -> parent.showListe());

        boutonsPanel.add(btnValider);
        boutonsPanel.add(btnAnnuler);
        add(boutonsPanel, BorderLayout.SOUTH);

        // Validation initiale
        validerFormulaire();
    }

    private void validerFormulaire() {
        String titre = txtTitre.getText().trim();
        boolean titreValide = !titre.isEmpty();
        btnValider.setEnabled(titreValide);
        validerChampTitre();
    }

    private void validerChampTitre() {
        String titre = txtTitre.getText().trim();
        if (titre.isEmpty()) {
            txtTitre.setBorder(new LineBorder(Color.RED, 2));
            txtTitre.setToolTipText("Le titre est obligatoire");
        } else {
            txtTitre.setBorder(new LineBorder(Color.GRAY, 1));
            txtTitre.setToolTipText(null);
        }
    }

    private void enregistrerRappel() {
        String titre = txtTitre.getText().trim();
        String contenu = txtContenu.getText().trim();
        int theme = (int) cbTheme.getSelectedItem();
        int rang = (int) spRang.getValue();

        if (titre.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Le titre est obligatoire pour créer un rappel.",
                "Champ manquant",
                JOptionPane.WARNING_MESSAGE);
            txtTitre.requestFocusInWindow();
            return;
        }
        try {
            Rappel nouveau = new Rappel(0, titre, contenu, theme, rang);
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

    private void reinitialiserFormulaire() {
        txtTitre.setText("");
        txtContenu.setText("");
        cbTheme.setSelectedIndex(0);
        spRang.setValue(1);
        validerFormulaire();
    }
}
