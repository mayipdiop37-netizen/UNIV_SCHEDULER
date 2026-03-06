package model;

public class Etudiant extends Utilisateur {

    public Etudiant() {
        this.role = "ETUDIANT";
    }

    public Etudiant(int id, String nom, String email, String motDePasse) {
        super(id, nom, email, motDePasse, "ETUDIANT");
    }
}