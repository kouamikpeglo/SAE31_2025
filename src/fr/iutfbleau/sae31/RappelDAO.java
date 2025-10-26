package fr.iutfbleau.sae31;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 * Data Access Object (DAO) pour la gestion des rappels dans une base de données MariaDB.
 * <p>
 * Cette classe permet de :
 * <ul>
 *     <li>Ajouter un rappel</li>
 *     <li>Récupérer tous les rappels</li>
 *     <li>Mettre à jour un rappel</li>
 *     <li>Supprimer un rappel</li>
 *     <li>Recalculer les rangs des rappels</li>
 * </ul>
 * <p>
 * La connexion à la base de données est établie lors de la création de l'objet {@code RappelDAO}.
 * </p>
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 4.0
 */

public class RappelDAO {
    private Connection cnx;

    /**
     * Crée un DAO pour les rappels et initialise la connexion à la base MariaDB.
     *
     * @throws SQLException si le driver MariaDB est introuvable ou si la connexion échoue
     */

    public RappelDAO() throws SQLException {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new SQLException("Driver MariaDB introuvable.", e);
        }
        
        cnx = DriverManager.getConnection(
            "jdbc:mariadb://dwarves.iut-fbleau.fr/kpeglo",
            "kpeglo",
            "kpeglo"
        );
    }

    /**
     * Ajoute un nouveau rappel à la base.
     * <p>
     * Si le rang du rappel est déjà utilisé, il assigne automatiquement le prochain rang disponible.
     * En cas de dépassement de longueur pour le titre ou le contenu, une exception est levée avec un message détaillé.
     * </p>
     *
     * @param r le rappel à ajouter
     * @throws SQLException si une erreur SQL survient lors de l'insertion
     */

    public void ajouterRappel(Rappel r) throws SQLException {
        // Vérifier si le rang est déjà utilisé
    String checkSql = "SELECT COUNT(*) FROM Rappel WHERE rang = ?";
    try (PreparedStatement checkPst = cnx.prepareStatement(checkSql)) {
        checkPst.setInt(1, r.getRang());
        ResultSet rs = checkPst.executeQuery();
        if (rs.next() && rs.getInt(1) > 0) {
            // Si le rang est déjà utilisé, trouver le prochain rang disponible
            String maxRangSql = "SELECT MAX(rang) FROM Rappel";
            try (Statement stmt = cnx.createStatement();
                 ResultSet maxRs = stmt.executeQuery(maxRangSql)) {
                if (maxRs.next()) {
                    int maxRang = maxRs.getInt(1);
                    r.setRang(maxRang + 1); // Assigner le prochain rang disponible
                }
            }
        }
    }
        String sql = "INSERT INTO Rappel (titre, contenu, theme, rang, date) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pst = cnx.prepareStatement(sql)) {
            pst.setString(1, r.getTitre());
            pst.setString(2, r.getContenu());
            pst.setInt(3, r.getTheme());
            pst.setInt(4, r.getRang());
            pst.executeUpdate();            
        }catch (SQLException e) {
        // Personnalisation du message d'erreur
        String message = "Erreur lors de l'ajout du rappel : ";
        if (e.getMessage().toLowerCase().contains("data too long")) {
            message += "Le champ 'titre' dépasse la longueur maximale autorisée ("
                       + r.getTitre().length() + " caractères). Veuillez raccourcir le titre.";
        } else {
            message += e.getMessage();
        }

        // Affichage/log
        System.err.println(message);
        System.err.println("Détails du rappel :");
        System.err.println(" - Titre (longueur " + r.getTitre().length() + ") : " + r.getTitre());
        System.err.println(" - Contenu (longueur " + r.getContenu().length() + ") : " + r.getContenu());
        System.err.println(" - Theme : " + r.getTheme());
        System.err.println(" - Rang : " + r.getRang());

        // Relancer une exception avec ce message personnalisé
        throw new SQLException(message, e);
    }
    }

    /**
     * Retourne tous les rappels présents dans la base, triés par rang croissant.
     *
     * @return une liste de rappels
     * @throws SQLException si une erreur SQL survient lors de la lecture
     */

    public List<Rappel> getAllRappels() throws SQLException {
        List<Rappel> rappels = new ArrayList<>();
        String sql = "SELECT * FROM Rappel ORDER BY rang";
        try (Statement st = cnx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                rappels.add(new Rappel(
                    rs.getInt("id"),
                    rs.getString("titre"),
                    rs.getString("contenu"),
                    rs.getInt("theme"),
                    rs.getInt("rang"),
                    rs.getString("date") 
                ));
            }
        }
        return rappels;
    }

    /**
     * Recalcule les rangs de tous les rappels en les réindexant de 1 à n selon l'ordre des identifiants.
     *
     * @throws SQLException si une erreur SQL survient lors de la mise à jour
     */

    public void recalculerRangs() throws SQLException {
        try (Statement stmt = cnx.createStatement()) {
            // Initialiser la variable utilisateur @rank à 0
            stmt.execute("SET @rank = 0");
            // Mettre à jour les rangs en utilisant la variable
            stmt.executeUpdate("UPDATE Rappel SET rang = (@rank := @rank + 1) ORDER BY id");
        }
    }

    /**
     * Met à jour les informations d'un rappel existant dans la base.
     *
     * @param r le rappel avec ses nouvelles informations
     * @throws SQLException si une erreur SQL survient lors de la mise à jour
     */

    public void updateRappel(Rappel r) throws SQLException {
        String sql = "UPDATE Rappel SET titre=?, contenu=?, theme=?, rang=? WHERE id=?";
        try (PreparedStatement pst = cnx.prepareStatement(sql)) {
            pst.setString(1, r.getTitre());
            pst.setString(2, r.getContenu());
            pst.setInt(3, r.getTheme());
            pst.setInt(4, r.getRang());
            pst.setInt(5, r.getId());
            pst.executeUpdate();
        }
    }

    /**
     * Supprime un rappel de la base à partir de son identifiant.
     * <p>
     * Après suppression, les rangs de tous les rappels restants sont recalculés.
     * </p>
     *
     * @param id l'identifiant du rappel à supprimer
     * @throws SQLException si l'ID n'existe pas ou si une erreur SQL survient
     */

    public void deleteRappel(int id) throws SQLException {
        String sql = "DELETE FROM Rappel WHERE id=?";
        try (PreparedStatement pst = cnx.prepareStatement(sql)) {
            pst.setInt(1, id);
            int rowsAffected = pst.executeUpdate();
            if (rowsAffected == 0) {
            throw new SQLException("Aucun rappel supprimé. L'ID " + id + " n'existe pas.");
            }
            recalculerRangs(); 
        }
    }
    
    /**
     * Ferme la connexion à la base de données.
     *
     * @throws SQLException si une erreur survient lors de la fermeture
     */

    public void close() throws SQLException {
        if (cnx != null) cnx.close();
    }
}