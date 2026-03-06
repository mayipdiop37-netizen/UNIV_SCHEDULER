package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import model.Utilisateur;

public class DashboardController {

    @FXML
    private Label welcomeLabel;

    public void setUtilisateur(Utilisateur utilisateur) {
        welcomeLabel.setText("Bienvenue " + utilisateur.getNom());
    }

    @FXML
    private void handleLogout() {
        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/LoginView.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();
            stage.setTitle("Connexion");
            stage.setScene(scene);
            stage.show();

            // fermer le dashboard
            Stage currentStage = (Stage) welcomeLabel.getScene().getWindow();
            currentStage.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void openSalles() {
        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/SalleView.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();
            stage.setTitle("Gestion des Salles");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openEnseignants() {
        System.out.println("Gestion des enseignants ouverte");
    }

    @FXML
    private void openCours() {
        System.out.println("Gestion des cours ouverte");
    }

    @FXML
    private void openReservations() {
        System.out.println("Gestion des réservations ouverte");
    }
}