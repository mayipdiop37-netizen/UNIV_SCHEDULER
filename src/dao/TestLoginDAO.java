package dao;

import model.Utilisateur;

public class TestLoginDAO {

    public static void main(String[] args) {

        UtilisateurDAO dao = new UtilisateurDAO();

        Utilisateur u = dao.seConnecter("admin@test.com", "1234");

        if (u != null) {
            System.out.println("✅ Connexion réussie : " + u.getNom());
        } else {
            System.out.println("❌ Email ou mot de passe incorrect.");
        }
    }
}