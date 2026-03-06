package model;

import java.util.List;

public class Salle {

    private int id;
    private String numero;
    private int capacite;
    private String type; // TD, TP, AMPHI
    private Batiment batiment;
    private List<Equipement> equipements;

    public Salle() {
    }

    public Salle(int id, String numero, int capacite, String type, Batiment batiment) {
        this.id = id;
        this.numero = numero;
        this.capacite = capacite;
        this.type = type;
        this.batiment = batiment;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Batiment getBatiment() {
        return batiment;
    }

    public void setBatiment(Batiment batiment) {
        this.batiment = batiment;
    }

    public List<Equipement> getEquipements() {
        return equipements;
    }

    public void setEquipements(List<Equipement> equipements) {
        this.equipements = equipements;
    }
}