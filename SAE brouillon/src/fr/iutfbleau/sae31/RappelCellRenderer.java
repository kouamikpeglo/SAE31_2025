package fr.iutfbleau.sae31;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RappelCellRenderer extends JPanel implements ListCellRenderer<Rappel> {
    private JLabel lblTitre = new JLabel();
    private JTextArea lblContenu = new JTextArea();

    public RappelCellRenderer() {
        setLayout(new BorderLayout(5, 5));
        setBorder(new EmptyBorder(5, 10, 5, 10)); // Marge extérieure

        // Configuration du label pour le titre
        lblTitre.setFont(lblTitre.getFont().deriveFont(Font.BOLD, 14f));
        lblTitre.setBorder(new EmptyBorder(0, 0, 5, 0)); // Marge inférieure pour le titre

        // Configuration de la zone de texte pour le contenu
        lblContenu.setLineWrap(true);
        lblContenu.setWrapStyleWord(true);
        lblContenu.setOpaque(false);
        lblContenu.setEditable(false);
        lblContenu.setFocusable(false);
        lblContenu.setFont(lblContenu.getFont().deriveFont(Font.PLAIN, 12f));
        lblContenu.setBorder(new EmptyBorder(0, 0, 0, 0));

        add(lblTitre, BorderLayout.NORTH);
        add(lblContenu, BorderLayout.CENTER);
    }

    @Override
    public Component getListCellRendererComponent(JList<? extends Rappel> list, Rappel value, int index,
            boolean isSelected, boolean cellHasFocus) {
        lblTitre.setText(value.getTitre());
        lblContenu.setText(value.getContenu());

        Color themeColor = Rappel.getColorForTheme(value.getTheme());

        if (isSelected) {
            setBackground(list.getSelectionBackground());
            lblTitre.setForeground(list.getSelectionForeground());
            lblContenu.setForeground(list.getSelectionForeground());
        } else {
            setBackground(themeColor);
            lblTitre.setForeground(Color.BLACK);
            lblContenu.setForeground(Color.DARK_GRAY);
        }

        setEnabled(list.isEnabled());
        setFont(list.getFont());
        setOpaque(true);

        return this;
    }
}
