package org.hlanz.repository;

import org.hlanz.entity.Pastel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PastelRepository {
    private static PastelRepository instance;

    private static final String URL = "jdbc:postgresql://localhost:5432/piononos";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Rosaprofe.11";

    private PastelRepository() {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver PostgreSQL no encontrado", e);
        }
    }

    public static PastelRepository getInstance() {
        if (instance == null) {
            instance = new PastelRepository();
        }
        return instance;
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public List<Pastel> obtenerTodos() {
        List<Pastel> pasteles = new ArrayList<>();
        String sql = "SELECT id, nombre, sabor, precio, porciones FROM pasteles";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Pastel pastel = new Pastel(
                        rs.getLong("id"),
                        rs.getString("nombre"),
                        rs.getString("sabor"),
                        rs.getDouble("precio"),
                        rs.getInt("porciones")
                );
                pasteles.add(pastel);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pasteles;
    }

    public Pastel obtenerPorId(Long id) {
        String sql = "SELECT id, nombre, sabor, precio, porciones FROM pasteles WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Pastel(
                        rs.getLong("id"),
                        rs.getString("nombre"),
                        rs.getString("sabor"),
                        rs.getDouble("precio"),
                        rs.getInt("porciones")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Pastel crear(Pastel pastel) {
        String sql = "INSERT INTO pasteles (nombre, sabor, precio, porciones) VALUES (?, ?, ?, ?) RETURNING id";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, pastel.getNombre());
            pstmt.setString(2, pastel.getSabor());
            pstmt.setDouble(3, pastel.getPrecio());
            pstmt.setInt(4, pastel.getPorciones());

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                pastel.setId(rs.getLong("id"));
            }
            return pastel;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Pastel actualizar(Long id, Pastel pastel) {
        String sql = "UPDATE pasteles SET nombre = ?, sabor = ?, precio = ?, porciones = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, pastel.getNombre());
            pstmt.setString(2, pastel.getSabor());
            pstmt.setDouble(3, pastel.getPrecio());
            pstmt.setInt(4, pastel.getPorciones());
            pstmt.setLong(5, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                pastel.setId(id);
                return pastel;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean eliminar(Long id) {
        String sql = "DELETE FROM pasteles WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, id);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
