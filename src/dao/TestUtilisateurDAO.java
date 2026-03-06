package dao;

import model.Administrateur;
import model.Utilisateur;

public class TestUtilisateurDAO {

    public static void main(String[] args) {

        UtilisateurDAO dao = new UtilisateurDAO();

       
        Utilisateur u = new Administrateur(
        	    0,
        	    "Admin Test 7",
        	    "admin8@test.com",
        	    "123454567"
        	);

        boolean resultat = dao.ajouterUtilisateur(u);

        if (resultat) {
            System.out.println("✅ Utilisateur ajouté avec succès !");
        } else {
            System.out.println("❌ Échec de l'ajout utilisateur.");
        }
    }
}