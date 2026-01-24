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
import org.example.demo.repository.*;

import java.io.IOException;

public class HelloApplication extends Application implements ScoreObserver{

    private TableView<Entree> table;


    @Override
    public void onScoresChanged() {
        table.getItems().setAll(
                ScoreManager.getInstance().getScores()
        );
    }


    @Override
    public void start(Stage stage) {

        table = new TableView<>();

        TextField nomJoueurField = new TextField();
        nomJoueurField.setPromptText("Nom du joueur");

        Button lancerPartieBtn = new Button("Lancer la partie");

        Label resultatLabel = new Label("Résultat : ");
        Label meilleurScoreLabel = new Label("Meilleur score : Aucun");

        TableColumn<Entree, String> nomCol = new TableColumn<>("Joueur");
        nomCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getNom()));

        TableColumn<Entree, Number> scoreCol = new TableColumn<>("Score");
        scoreCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getScore()));

        table.getColumns().addAll(nomCol, scoreCol);

        ScoreManager scoreManager = ScoreManager.getInstance();
        scoreManager.addObserver(this);

        onScoresChanged();

        lancerPartieBtn.setOnAction(event -> {

            String nom = nomJoueurField.getText();
            if (nom.isEmpty()) {
                resultatLabel.setText("Veuillez entrer un nom !");
                return;
            }

            Partie partie = new Partie(1);
            int score = partie.start();

            resultatLabel.setText("Résultat de " + nom + " : " + score);

            Entree entree = new Entree(nom, score);

            ScoreManager.getInstance().saveScore(entree);
        });


        ComboBox<DatabaseType> dbSelector = new ComboBox<>();
        dbSelector.getItems().addAll(DatabaseType.values());
        dbSelector.setValue(DatabaseType.POSTGRES);

        dbSelector.valueProperty().addListener((obs, oldVal, newVal) -> {
            DatabaseManager.getInstance().setDatabase(newVal);

            // recharge les scores depuis le nouveau SGBD
            ScoreManager.getInstance().reloadScores();
        });


        VBox root = new VBox(10,
                new Label("Base de données :"),
                dbSelector,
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
