package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class PapillonFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel cards;

    public PapillonFrame() {
        setTitle("Papillon");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setAlwaysOnTop(true);
        setLocationRelativeTo(null);

        // Gestion de la fermeture
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int confirm = JOptionPane.showConfirmDialog(
                    PapillonFrame.this,
                    "Voulez-vous vraiment quitter ?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

        // Initialisation des écrans
        initUI();
    }

    private void initUI() {
        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);

        // Ajout des écrans
        cards.add(new ListeRappelsPanel(this), "liste");
        cards.add(new DetailRappelPanel(this), "detail");
        cards.add(new NouveauRappelPanel(this), "nouveau");

        add(cards);
        cardLayout.show(cards, "liste");  // Écran par défaut
    }

    // Méthodes pour changer d'écran
    public void showListe() {
        cardLayout.show(cards, "liste");
    }

    public void showDetail(Rappel rappel) {
        DetailRappelPanel detailPanel = (DetailRappelPanel) ((JPanel) cards).getComponent(1);
        detailPanel.afficherRappel(rappel);
        cardLayout.show(cards, "detail");
    }

    public void showNouveau() {
        cardLayout.show(cards, "nouveau");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PapillonFrame frame = new PapillonFrame();
            frame.setVisible(true);
        });
    }
}
