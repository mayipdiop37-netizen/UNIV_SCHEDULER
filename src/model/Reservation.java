package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reservation {

    private int id;
    private Salle salle;
    private Utilisateur utilisateur;
    private LocalDate date;
    private LocalTime heureDebut;
    private int duree;

    public Reservation() {
    }

    public Reservation(int id, Salle salle, Utilisateur utilisateur,
                       LocalDate date, LocalTime heureDebut, int duree) {
        this.id = id;
        this.salle = salle;
        this.utilisateur = utilisateur;
        this.date = date;
        this.heureDebut = heureDebut;
        this.duree = duree;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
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