package com.hello;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private int nbrCopine = 3;
    final double ICON_SIZE = 20.0;

    @Override
    public void start(Stage stage) throws IOException {
        stage.setTitle("Ma superbe fenetre");
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);

        ImageView likeDownImg = new ImageView(getClass().getResource("/img/down_like.png").toExternalForm());
        ImageView likeDownHoverImg = new ImageView(getClass().getResource("/img/down_like_hover.png").toExternalForm());
        ImageView heartImg = new ImageView(getClass().getResource("/img/heart.png").toExternalForm());
        ImageView heartHoverImg = new ImageView(getClass().getResource("/img/heart_hover.png").toExternalForm());

        likeDownImg.setFitHeight(ICON_SIZE);
        likeDownImg.setFitWidth(ICON_SIZE);
        likeDownHoverImg.setFitHeight(ICON_SIZE);
        likeDownHoverImg.setFitWidth(ICON_SIZE);
        heartImg.setFitHeight(ICON_SIZE);
        heartImg.setFitWidth(ICON_SIZE);
        heartHoverImg.setFitHeight(ICON_SIZE);
        heartHoverImg.setFitWidth(ICON_SIZE);

        Label labelIntro = new Label("Actuellement vous avez "+nbrCopine+" copine(s)");

        Button addGirlFriend = new Button("J'ai une nouvelle copine");
        addGirlFriend.setGraphic(heartImg);
        addGirlFriend.setOnMouseEntered(e -> addGirlFriend.setGraphic(heartHoverImg));
        addGirlFriend.setOnMouseExited(e -> addGirlFriend.setGraphic(heartImg));
        // placer l'image au dessus du texte
        addGirlFriend.setContentDisplay(ContentDisplay.TOP);

        Button rmGirlFriend = new Button("J'ai perdu une copine");
        rmGirlFriend.setGraphic(likeDownImg);

        rmGirlFriend.setOnMouseEntered(e -> rmGirlFriend.setGraphic(likeDownHoverImg));
        rmGirlFriend.setOnMouseExited(e -> rmGirlFriend.setGraphic(likeDownImg));

        rmGirlFriend.setContentDisplay(ContentDisplay.TOP);

        addGirlFriend.setOnAction((e) -> {
            nbrCopine++;
            labelIntro.setText("Actuellement vous avez "+nbrCopine+" copine(s)");
        });

        rmGirlFriend.setOnAction((e) -> {
            if(nbrCopine > 0){
                nbrCopine--;
                labelIntro.setText("Actuellement vous avez "+nbrCopine+" copine(s)");
            }
        });

        root.getChildren().addAll(labelIntro, addGirlFriend, rmGirlFriend);

        scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("css/style.css").toExternalForm());
        
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }

}