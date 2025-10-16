package fr.iutfbleau.sae31;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RappelDAO {
    private Connection cnx;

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
        String sql = "INSERT INTO Rappel (titre, contenu, theme, rang) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pst = cnx.prepareStatement(sql)) {
            pst.setString(1, r.getTitre());
            pst.setString(2, r.getContenu());
            pst.setInt(3, r.getTheme());
            pst.setInt(4, r.getRang());
            pst.executeUpdate();
        }
    }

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
                    rs.getInt("rang")
                ));
            }
        }
        return rappels;
    }

    public void recalculerRangs() throws SQLException {
    String sql = "SET @rank = 0; UPDATE Rappel SET rang = (@rank := @rank + 1) ORDER BY id";
    try (Statement stmt = cnx.createStatement()) {
        stmt.executeUpdate(sql);
    }
}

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

    public void close() throws SQLException {
        if (cnx != null) cnx.close();
    }
}
