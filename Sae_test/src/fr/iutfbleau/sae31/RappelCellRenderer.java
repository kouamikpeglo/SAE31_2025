package fr.iutfbleau.sae31;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

/**
 * Renderer personnalisé pour afficher un objet {@link Rappel} dans une {@link JList}.
 * 
 * Chaque cellule affichera :
 * <ul>
 *     <li>Le titre du rappel en gras</li>
 *     <li>Un aperçu du contenu du rappel en texte normal</li>
 *     <li>La date de création en italique</li>
 * </ul>
 * La couleur de fond de la cellule est déterminée par le thème du rappel via {@link ThemePalette#getColorForTheme(int)}.
 * La sélection et le focus sont également gérés pour correspondre aux couleurs standards de la {@link JList}.
 * 
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 4.0
 */
public class RappelCellRenderer extends JPanel implements ListCellRenderer<Rappel> {

    private final JLabel lblTitre = new JLabel();
    private final JTextArea lblContenu = new JTextArea();
    private final JLabel lblDate = new JLabel();

    /**
     * Construit un renderer de rappel personnalisé.
     * <p>
     * Initialise les composants graphiques (titre, contenu et date) et configure
     * leur style (police, couleur, bordures, etc.).
     * </p>
     */
    public RappelCellRenderer() {
        setLayout(new BorderLayout(5, 3));
        setBorder(new CompoundBorder(
            new EmptyBorder(0, 0, 0, 0),
            new LineBorder(Color.WHITE, 3)
        ));

        lblTitre.setFont(lblTitre.getFont().deriveFont(Font.BOLD, 13f));
        lblContenu.setFont(lblContenu.getFont().deriveFont(Font.PLAIN, 11f));
        lblContenu.setLineWrap(true);
        lblContenu.setWrapStyleWord(true);
        lblContenu.setOpaque(false);
        lblContenu.setEditable(false);
        lblContenu.setFocusable(false);
        lblContenu.setBorder(null);
        lblDate.setFont(lblDate.getFont().deriveFont(Font.ITALIC, 10f));
        lblDate.setForeground(Color.DARK_GRAY);

        add(lblTitre, BorderLayout.NORTH);
        add(lblContenu, BorderLayout.CENTER);
        add(lblDate, BorderLayout.SOUTH);
    }

    /**
     * Configure la cellule pour afficher un {@link Rappel}.
     *
     * @param list         la JList qui appelle ce renderer
     * @param value        le rappel à afficher
     * @param index        l'indice de la cellule
     * @param isSelected   true si la cellule est sélectionnée
     * @param cellHasFocus true si la cellule a le focus
     * @return le composant configuré pour cette cellule
     */
    @Override
    public Component getListCellRendererComponent(JList<? extends Rappel> list, Rappel value, int index,
                                                  boolean isSelected, boolean cellHasFocus) {
        lblTitre.setText(value.getTitre());
        lblContenu.setText(value.getContenu());
        lblDate.setText("Créé le : " + value.getDate());

        Color themeColor = ThemePalette.getColorForTheme(value.getTheme());

        if (isSelected) {
            setBackground(list.getSelectionBackground());
            lblTitre.setForeground(list.getSelectionForeground());
            lblContenu.setForeground(list.getSelectionForeground());
        } else {
            setBackground(themeColor);
            lblTitre.setForeground(Color.BLACK);
            lblContenu.setForeground(Color.DARK_GRAY);
        }

        setOpaque(true);
        return this;
    }
}