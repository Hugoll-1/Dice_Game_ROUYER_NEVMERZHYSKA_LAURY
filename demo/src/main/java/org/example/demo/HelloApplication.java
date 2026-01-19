package org.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.demo.models.Entree;
import org.example.demo.models.MeilleurScore;
import org.example.demo.models.Partie;
import org.example.demo.repository.EntreeRepository;
import org.example.demo.repository.EntreeRepositoryJdbc;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {

        TextField nomJoueurField = new TextField();
        nomJoueurField.setPromptText("Nom du joueur");

        Button lancerPartieBtn = new Button("Lancer la partie");

        Label resultatLabel = new Label("Résultat : ");
        Label meilleurScoreLabel = new Label("Meilleur score : Aucun");

        TableView<Entree> table = new TableView<>();

        TableColumn<Entree, String> nomCol = new TableColumn<>("Joueur");
        nomCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getNom()));

        TableColumn<Entree, Number> scoreCol = new TableColumn<>("Score");
        scoreCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getScore()));

        table.getColumns().addAll(nomCol, scoreCol);

        EntreeRepository repo = new EntreeRepositoryJdbc();
        table.getItems().setAll(repo.findAll());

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

            Entree entree = new Entree(nom, score);

            repo.save(entree);
            MeilleurScore.getInstance().ajouter(nom, score);

        });




        VBox root = new VBox(10,
                nomJoueurField,
                lancerPartieBtn,
                resultatLabel,
                meilleurScoreLabel,
                table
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
