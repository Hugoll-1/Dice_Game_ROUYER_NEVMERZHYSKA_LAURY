package org.example.demo;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.demo.models.Entree;
import org.example.demo.models.Partie;
import org.example.demo.models.PartieObserver;
import org.example.demo.repository.*;
import org.example.demo.score.ScoreManager;
import org.example.demo.score.ScoreObserver;

public class View extends Application implements ScoreObserver, PartieObserver {

    private TableView<Entree> table;
    private Label de1Label;
    private Label de2Label;
    private Label lancerLabel;
    private Label scoreProgressLabel;

    @Override
    public void onScoresChanged() {
        table.getItems().setAll(
                ScoreManager.getInstance().getScores()
        );
    }

    @Override
    public void onLancer(int de1, int de2, int scoreTotal, int lancerNum) {

        Platform.runLater(() -> {
            de1Label.setText("🎲 Dé 1 : " + de1);
            de2Label.setText("🎲 Dé 2 : " + de2);
            lancerLabel.setText("Lancer " + lancerNum + " / 10");
            scoreProgressLabel.setText("Score actuel : " + scoreTotal);

            if (de1 + de2 == 7) {
                scoreProgressLabel.setText(scoreProgressLabel.getText() + " ⭐ (+10 points!)");
            }
        });


        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void start(Stage stage) {

        table = new TableView<>();

        TextField nomJoueurField = new TextField();
        nomJoueurField.setPromptText("Nom du joueur");

        Button lancerPartieBtn = new Button("Lancer la partie");

        Label resultatLabel = new Label("Résultat : ");


        de1Label = new Label("🎲 Dé 1 : -");
        de2Label = new Label("🎲 Dé 2 : -");
        lancerLabel = new Label("Lancer 0 / 10");
        scoreProgressLabel = new Label("Score actuel : 0");


        de1Label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        de2Label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        lancerLabel.setStyle("-fx-font-size: 14px;");
        scoreProgressLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: green;");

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


            de1Label.setText("🎲 Dé 1 : -");
            de2Label.setText("🎲 Dé 2 : -");
            lancerLabel.setText("Lancer 0 / 10");
            scoreProgressLabel.setText("Score actuel : 0");

            lancerPartieBtn.setDisable(true);

            new Thread(() -> {
                Partie partie = new Partie(1);
                partie.addObserver(this);
                int score = partie.start();

                Platform.runLater(() -> {
                    resultatLabel.setText("Résultat de " + nom + " : " + score);
                    Entree entree = new Entree(nom, score);
                    ScoreManager.getInstance().saveScore(entree);
                    lancerPartieBtn.setDisable(false);
                });
            }).start();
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
                new Separator(),
                lancerLabel,
                de1Label,
                de2Label,
                scoreProgressLabel,
                new Separator(),
                resultatLabel,
                table
        );

        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 450, 550);
        stage.setTitle("Jeu de dés");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
