package model;

public class Cours {

    private int id;
    private String matiere;
    private Enseignant enseignant;
    private Salle salle;
    private Creneau creneau;
    private String classe;
    private String groupe;

    public Cours() {
    }

    public Cours(int id, String matiere, Enseignant enseignant,
                 Salle salle, Creneau creneau,
                 String classe, String groupe) {
        this.id = id;
        this.matiere = matiere;
        this.enseignant = enseignant;
        this.salle = salle;
        this.creneau = creneau;
        this.classe = classe;
        this.groupe = groupe;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMatiere() {
        return matiere;
    }

    public void setMatiere(String matiere) {
        this.matiere = matiere;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(Enseignant enseignant) {
        this.enseignant = enseignant;
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }

    public Creneau getCreneau() {
        return creneau;
    }

    public void setCreneau(Creneau creneau) {
        this.creneau = creneau;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public String getGroupe() {
        return groupe;
    }

    public void setGroupe(String groupe) {
        this.groupe = groupe;
    }
}