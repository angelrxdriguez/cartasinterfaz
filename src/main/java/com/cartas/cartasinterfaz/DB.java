package com.cartas.cartasinterfaz;

import java.sql.*;

public final class DB {

    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DB   = "cartas";
    private static final String USER = "root";
    private static final String PASS = "";
    // ===========================================

    private static final String URL =
            "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB +
                    "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&useUnicode=true&characterEncoding=utf8";

    private DB() {}

    static {
        try (Connection c = get();
             Statement st = c.createStatement()) {
            st.execute("""
                CREATE TABLE IF NOT EXISTS cartas (
                  id     INT AUTO_INCREMENT PRIMARY KEY,
                  nombre VARCHAR(100) NOT NULL,
                  vida   INT NOT NULL,
                  ataque   INT NOT NULL,
                  imagen VARCHAR(255) NULL
                ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4
            """);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static long insertarCarta(String nombre, int vida, int ataque, String imagen) throws SQLException {
        final String sql = "INSERT INTO cartas (nombre, vida, ataque, imagen) VALUES (?,?,?,?)";
        try (Connection c = get();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, nombre);
            ps.setInt(2, vida);
            ps.setInt(3, ataque);
            if (imagen == null || imagen.isBlank()) {
                ps.setNull(4, Types.VARCHAR);
            } else {
                ps.setString(4, imagen.trim());
            }

            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        }
    }
}
