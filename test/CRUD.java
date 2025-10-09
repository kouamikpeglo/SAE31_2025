


public class CRUD {
    static {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private Connection getConn() throws SQLException {
        return DriverManager.getConnection(DBConfig.URL, DBConfig.USER, DBConfig.PASS);
        // return DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/benfraj", "benfraj", "554689");
    }


    public Rappel insert(Rappel r) throws SQLException {
        String sql = "INSERT INTO rappel (title, contenu, theme, rang) VALUES (?, ?, ?, ?)";
        try (Connection c = getConn();
             PreparedStatement pst = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pst.setString(1, r.getTitle());
            pst.setString(2, r.getContenu());
            pst.setInt(3, r.getTheme());
            pst.setInt(4, r.getRang());
            pst.executeUpdate();
            try (ResultSet rs = pst.getGeneratedKeys()) {
                if (rs.next()) {
                    r.setId(rs.getInt(1));
                }
            }
        }
        return r;
    }

    public void update(Rappel r) throws SQLException {
        String sql = "UPDATE rappel SET titre=? contenu=? theme=? rang=? WHERE id=?"
        try (Connection c = getConn(); PreparedStatement pst = c.prepareStatement(sql)) {
            pst.setString(1, r.getTitre());
            pst.setString(2, r.getContenu());
            pst.setInt(3, r.getTheme());
            pst.setInt(4, r.getRang());
            pst.setInt(5, r.getId());
            pst.executeUpdate();
        }
    
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM rappel WHERE id=?";
        try (Connection c = getConn(); PreparedStatement pst = c.prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.executeUpdate();
        }
    }

    public List<Rappel> findAll() throws SQLException {
        String sql = "SELECT id, titre, contenu, theme, rang FROM rappel";
        List<Rappel> res = new ArrayList<>();
        try (Connection c = getConn(); PreparedStatement pst = c.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                res.add(new Rappel(
                    rs.getInt("id"),
                    rs.getString("titre"),
                    rs.getString("contenu"),
                    rs.getInt("theme"),
                    rs.getInt("rang")
                ));
            }
        }
        return res;
    }
}