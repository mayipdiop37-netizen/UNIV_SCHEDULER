package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.Salle;
import utils.DatabaseConnection;

public class SalleDAO {

    public boolean ajouterSalle(Salle salle) {

        String sql = "INSERT INTO salle(nom, capacite) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, salle.getNom());
            ps.setInt(2, salle.getCapacite());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}