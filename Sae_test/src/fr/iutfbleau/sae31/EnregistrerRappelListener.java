package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * <b>EnregistrerRappelListener</b> — Écouteur du bouton "Enregistrer"
 * du panneau {@link DetailRappelPanel}.
 * <p>
 * Cette classe permet de sauvegarder les modifications apportées à un
 * {@link Rappel} existant. Lorsque l’utilisateur clique sur le bouton,
 * les nouvelles valeurs des champs (titre, contenu, thème, rang) sont
 * récupérées, appliquées à l’objet {@code Rappel}, et la liste des rappels
 * est réaffichée via la {@link PapillonFrame}.
 * </p>
 * 
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 2.0
 * 
 * @see DetailRappelPanel
 * @see PapillonFrame
 * @see Rappel
 */
public class EnregistrerRappelListener implements ActionListener {

    /** Panneau de détail contenant les champs du rappel. */
    private DetailRappelPanel panel;

    /** L’objet Rappel actuellement modifié. */
    private Rappel rappel;

    /** Référence vers la fenêtre principale pour actualisation. */
    private PapillonFrame parent;

    /** Champ texte pour le titre du rappel. */
    private JTextField champTitre;

    /** Zone de texte pour le contenu du rappel. */
    private JTextArea champContenu;

    /** Liste déroulante pour la sélection du thème. */
    private JComboBox<Integer> comboTheme;

    /** Sélecteur numérique pour le rang du rappel. */
    private JSpinner spinnerRang;

    /**
     * Constructeur de l'écouteur.
     *
     * @param panel        panneau de détail du rappel
     * @param rappel       instance du rappel à modifier
     * @param parent       fenêtre principale {@link PapillonFrame}
     * @param champTitre   champ texte du titre
     * @param champContenu champ texte du contenu
     * @param comboTheme   liste déroulante des thèmes
     * @param spinnerRang  spinner pour le rang du rappel
     */
    public EnregistrerRappelListener(
            DetailRappelPanel panel, Rappel rappel, PapillonFrame parent,
            JTextField champTitre, JTextArea champContenu,
            JComboBox<Integer> comboTheme, JSpinner spinnerRang) {

        this.panel = panel;
        this.rappel = rappel;
        this.parent = parent;
        this.champTitre = champTitre;
        this.champContenu = champContenu;
        this.comboTheme = comboTheme;
        this.spinnerRang = spinnerRang;
    }

    /**
     * Action exécutée lors du clic sur le bouton "Enregistrer".
     * <p>
     * Met à jour l’objet {@link Rappel} avec les nouvelles valeurs des
     * champs, enregistre les modifications via la {@link PapillonFrame},
     * puis retourne à la vue "LISTE_RAPPELS".
     * </p>
     *
     * @param e l’événement déclenché par le clic sur le bouton
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        rappel.setTitre(champTitre.getText());
        rappel.setContenu(champContenu.getText());
        rappel.setTheme(comboTheme.getSelectedIndex() + 1);
        rappel.setRang((int) spinnerRang.getValue());
        parent.modifierRappel(rappel);

        CardLayout cl = (CardLayout) panel.getParent().getLayout();
        cl.show(panel.getParent(), "LISTE_RAPPELS");
    }
}