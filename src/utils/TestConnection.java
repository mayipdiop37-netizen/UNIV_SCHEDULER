package utils;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {
        Connection conn = DatabaseConnection.getConnection();

        if (conn != null) {
            System.out.println("🎉 TEST RÉUSSI : connecté à la base !");
        } else {
            System.out.println("❌ TEST ÉCHOUÉ : pas de connexion.");
        }
    }
}