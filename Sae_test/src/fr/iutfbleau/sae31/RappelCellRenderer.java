package fr.iutfbleau.sae31;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

/**
 * Renderer personnalisé pour afficher un rappel dans une JList avec son titre,
 * un aperçu du contenu, et une couleur de fond correspondant au thème.
 */
public class RappelCellRenderer extends JPanel implements ListCellRenderer<Rappel> {
    private final JLabel lblTitre = new JLabel();
    private final JTextArea lblContenu = new JTextArea();
    private final JLabel lblDate = new JLabel();

    public RappelCellRenderer() {
        setLayout(new BorderLayout(5, 3));
        setBorder(new CompoundBorder(
        new EmptyBorder(0, 0, 0, 0),
        new LineBorder(Color.WHITE,3)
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