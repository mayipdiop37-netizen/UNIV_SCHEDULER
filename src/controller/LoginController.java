package controller;

import dao.UtilisateurDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import model.Utilisateur;

public class LoginController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    private UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    @FXML
    private void handleLogin() {

        String email = emailField.getText();
        String password = passwordField.getText();

        Utilisateur u = utilisateurDAO.seConnecter(email, password);

        if (u != null) {
            try {

                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/view/DashboardView.fxml")
                );

                Scene scene = new Scene(loader.load());

                // récupérer le controller du Dashboard
                DashboardController dashboardController = loader.getController();
                dashboardController.setUtilisateur(u);

                Stage stage = new Stage();
                stage.setTitle("Dashboard");
                stage.setScene(scene);
                stage.show();

                // fermer la fenêtre login
                Stage currentStage = (Stage) emailField.getScene().getWindow();
                currentStage.close();

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            messageLabel.setText("❌ Email ou mot de passe incorrect");
        }
    }
}