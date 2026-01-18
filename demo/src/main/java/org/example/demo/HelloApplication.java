package org.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.demo.models.MeilleurScore;
import org.example.demo.models.Partie;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {

        TextField nomJoueurField = new TextField();
        nomJoueurField.setPromptText("Nom du joueur");

        Button lancerPartieBtn = new Button("Lancer la partie");

        Label resultatLabel = new Label("Résultat : ");
        Label meilleurScoreLabel = new Label("Meilleur score : Aucun");

        lancerPartieBtn.setOnAction(event -> {
            String nom = nomJoueurField.getText();

            if (nom.isEmpty()) {
                resultatLabel.setText("Veuillez entrer un nom de joueur !");
                return;
            }

            // Simulation de la partie
            Partie partie = new Partie(1);
            int score = partie.start();

            resultatLabel.setText("Résultat de " + nom + " : " + score);

            // Singleton
            MeilleurScore.getInstance().ajouter(nom, score);

            // Mise à jour affichage
            meilleurScoreLabel.setText(
                    "Meilleur score : " +
                            MeilleurScore.getInstance().afficher()
            );
        });

        VBox root = new VBox(10,
                nomJoueurField,
                lancerPartieBtn,
                resultatLabel,
                meilleurScoreLabel
        );

        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 400, 250);
        stage.setTitle("Jeu de dés");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
