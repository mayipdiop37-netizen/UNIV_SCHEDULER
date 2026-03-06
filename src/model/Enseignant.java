package model;

public class Enseignant extends Utilisateur {

    public Enseignant() {
        this.role = "ENSEIGNANT";
    }

    public Enseignant(int id, String nom, String email, String motDePasse) {
        super(id, nom, email, motDePasse, "ENSEIGNANT");
    }
}