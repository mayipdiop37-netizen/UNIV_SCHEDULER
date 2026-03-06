package model;

import java.time.LocalTime;

public class Creneau {

    private int id;
    private String jour; // LUNDI, MARDI...
    private LocalTime heureDebut;
    private int duree; // en minutes

    public Creneau() {
    }

    public Creneau(int id, String jour, LocalTime heureDebut, int duree) {
        this.id = id;
        this.jour = jour;
        this.heureDebut = heureDebut;
        this.duree = duree;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getJour() {
        return jour;
    }

    public void setJour(String jour) {
        this.jour = jour;
    }

    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }
}