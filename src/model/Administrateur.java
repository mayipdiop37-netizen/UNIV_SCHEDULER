package model;

public class Administrateur extends Utilisateur {

    public Administrateur() {
        this.role = "ADMIN";
    }

    public Administrateur(int id, String nom, String email, String motDePasse) {
        super(id, nom, email, motDePasse, "ADMIN");
    }
}