package model;

public class Gestionnaire extends Utilisateur {

    public Gestionnaire() {
        this.role = "GESTIONNAIRE";
    }

    public Gestionnaire(int id, String nom, String email, String motDePasse) {
        super(id, nom, email, motDePasse, "GESTIONNAIRE");
    }
}