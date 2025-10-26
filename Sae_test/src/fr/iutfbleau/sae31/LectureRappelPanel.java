package fr.iutfbleau.sae31;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

/**
 * <b>LectureRappelPanel</b> — Panneau d’affichage en lecture seule d’un rappel.
 * <p>
 * Ce panneau affiche les détails d’un {@link Rappel} (titre, contenu, thème et rang)
 * sans permettre leur modification.  
 * Il est utilisé lorsque l’utilisateur double-clique sur un rappel pour le consulter.
 * </p>
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 1.0
 * @see Rappel
 * @see PapillonFrame
 */
public class LectureRappelPanel extends JPanel {

    /** Référence à la fenêtre principale pour la navigation. */
    private PapillonFrame parent;

    /** Champ de texte affichant le titre du rappel. */
    private JTextField txtTitre;

    /** Zone de texte affichant le contenu du rappel. */
    private JTextArea txtContenu;

    /** Liste déroulante affichant le thème du rappel (désactivée). */
    private JComboBox<Integer> cbTheme;

    /** Sélecteur de rang (désactivé). */
    private JSpinner spRang;

    /** Bouton permettant de revenir à la liste des rappels. */
    private JButton btnRetour;

    /**
     * Constructeur du panneau de lecture.
     *
     * @param parent la fenêtre principale {@link PapillonFrame}
     * @param rappel le rappel à afficher
     */
    public LectureRappelPanel(PapillonFrame parent, Rappel rappel) {
        this.parent = parent;
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- Titre (non modifiable) ---
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Titre :"), gbc);

        gbc.gridx = 1;
        txtTitre = new JTextField(rappel.getTitre(), 20);
        txtTitre.setEditable(false);
        txtTitre.setBorder(new LineBorder(Color.GRAY, 1));
        add(txtTitre, gbc);

        // --- Contenu (non modifiable) ---
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Contenu :"), gbc);

        gbc.gridx = 1;
        txtContenu = new JTextArea(rappel.getContenu(), 5, 20);
        txtContenu.setEditable(false);
        txtContenu.setLineWrap(true);
        txtContenu.setWrapStyleWord(true);
        txtContenu.setBorder(new LineBorder(Color.GRAY, 1));
        add(new JScrollPane(txtContenu), gbc);

        // --- Thème (non modifiable) ---
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Thème :"), gbc);

        gbc.gridx = 1;
        cbTheme = new JComboBox<>(new Integer[]{0, 1, 2, 3, 4});
        cbTheme.setSelectedItem(rappel.getTheme());
        cbTheme.setEnabled(false);
        add(cbTheme, gbc);

        // --- Rang (non modifiable) ---
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("Rang :"), gbc);

        gbc.gridx = 1;
        spRang = new JSpinner(new SpinnerNumberModel(rappel.getRang(), 1, 100, 1));
        spRang.setEnabled(false);
        add(spRang, gbc);

        // --- Bouton Retour ---
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel boutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnRetour = new JButton("Retour");
        btnRetour.addActionListener(e -> parent.showListe());
        boutons.add(btnRetour);
        add(boutons, gbc);
    }
}