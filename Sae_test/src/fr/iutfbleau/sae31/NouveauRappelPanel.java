package fr.iutfbleau.sae31;

import javax.swing.*;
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
        // Écouteur pour la validation en temps réel
        txtTitre.getDocument().addDocumentListener(new DocumentListener() {
            public void changedUpdate(DocumentEvent e) { validerFormulaire(); }
            public void removeUpdate(DocumentEvent e) { validerFormulaire(); }
            public void insertUpdate(DocumentEvent e) { validerFormulaire(); }
        });
        // Écouteur pour le focus pour améliorer l'UX
        txtTitre.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                // Rien à faire
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                validerChampTitre();
            }
        });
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
        // Désactiver initialement le bouton
        btnValider.setEnabled(false);

        JButton btnAnnuler = new JButton("Annuler");
        btnAnnuler.addActionListener(e -> parent.showListe());
                
        boutons.add(btnValider);
        boutons.add(btnAnnuler);
        add(boutons, gbc);
        
        // Validation initiale
        validerFormulaire();
    }

    /** Valider le formulaire en temps réel */
    void validerFormulaire() {
        String titre = txtTitre.getText().trim();
        boolean titreValide = !titre.isEmpty();
        
        // Activer/désactiver le bouton selon la validité
        btnValider.setEnabled(titreValide);
        
        // Mettre à jour l'apparence du champ titre
        validerChampTitre();
    }

    /** Valider visuellement le champ titre */
    private void validerChampTitre() {
        String titre = txtTitre.getText().trim();
        
        if (titre.isEmpty()) {
            // Champ invalide - bordure rouge
            txtTitre.setBorder(new LineBorder(Color.RED, 2));
            txtTitre.setToolTipText("Le titre est obligatoire");
        } else {
            // Champ valide - bordure normale
            txtTitre.setBorder(new LineBorder(Color.GRAY, 1));
            txtTitre.setToolTipText(null);
        }
    }

    /** Enregistrer le rappel avec validation finale */
    private void enregistrerRappel() {
        String titre = txtTitre.getText().trim();
        String contenu = txtContenu.getText().trim();
        int theme = (int) cbTheme.getSelectedItem();
        int rang = (int) spRang.getValue();

        // Validation finale (au cas où)
        if (titre.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Le titre est obligatoire pour créer un rappel.",
                "Champ manquant",
                JOptionPane.WARNING_MESSAGE);
            txtTitre.requestFocusInWindow();
            return;
        }

        try {
            String date = java.time.LocalDateTime.now().toString();
            Rappel nouveau = new Rappel(0, titre, contenu, theme, rang, date);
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

    /** Réinitialiser le formulaire */
    protected void reinitialiserFormulaire() {
        txtTitre.setText("");
        txtContenu.setText("");
        cbTheme.setSelectedIndex(0);
        spRang.setValue(1);
        validerFormulaire();
    }
}