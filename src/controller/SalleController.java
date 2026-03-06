package controller;

import dao.SalleDAO;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import model.Salle;

public class SalleController {

    @FXML
    private TextField nomSalleField;

    @FXML
    private TextField capaciteField;

    @FXML
    private TableView<Salle> tableSalle;

    @FXML
    private TableColumn<Salle, Integer> colId;

    @FXML
    private TableColumn<Salle, String> colNom;

    @FXML
    private TableColumn<Salle, Integer> colCapacite;

    @FXML
    private void ajouterSalle() {

        String nom = nomSalleField.getText();
        int capacite = Integer.parseInt(capaciteField.getText());

        Salle salle = new Salle();
        salle.setNom(nom);
        salle.setCapacite(capacite);

        SalleDAO salleDAO = new SalleDAO();

        boolean success = salleDAO.ajouterSalle(salle);

        if(success){
            System.out.println("Salle ajoutée avec succès !");
        }else{
            System.out.println("Erreur lors de l'ajout");
        }
    }
}