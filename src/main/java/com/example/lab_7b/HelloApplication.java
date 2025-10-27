package com.example.lab_7b;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.Duration;


public class HelloApplication extends Application {
    private int index = 0;
    private double speed = 2.0;
    private Timeline timeline;
    private boolean isPlaying = false;

    @Override
    public void start(Stage stage)  {
        BorderPane root = new BorderPane();
        Label topLabel = new Label("Image Slideshow");
        BorderPane.setMargin(topLabel, new Insets(15, 15, 15, 15));
        root.setTop(topLabel);

        String imagePathPrefix = "file:src/images/";
        String imageExtension = ".jpg";


        Image[] images = new Image[20];
        for (int i = 0; i < images.length; i++) {
            int imageNumber = 101 + i;
            String filePath = imagePathPrefix + imageNumber + imageExtension;
            images[i] = new Image(filePath);
            if (images[i].isError()) {
                System.out.println("Could not load image: " + filePath);
            } else {
                System.out.println("Loaded: " + filePath);
            }
        }

        ImageView imageView = new ImageView(images[0]);
        imageView.setFitWidth(250);
        imageView.setFitHeight(200);
        imageView.setPreserveRatio(true);

        VBox centerBox = new VBox(imageView);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(10));
        root.setCenter(centerBox);

        Label bottomLabel = new Label("Press Play to start animation");
        BorderPane.setMargin(bottomLabel, new Insets(10));
        root.setBottom(bottomLabel);

        Button playPauseBtn = new Button("Play");
        Button speedUpBtn = new Button("Speed+");
        Button speedDownBtn = new Button("Speed-");

        HBox controls = new HBox(10, playPauseBtn, speedUpBtn, speedDownBtn);
        controls.setAlignment(Pos.CENTER);
        controls.setPadding(new Insets(10));
        root.setRight(controls);

        timeline = new Timeline(new KeyFrame(Duration.seconds(speed), e -> {
            index = (index + 1) % images.length;
            imageView.setImage(images[index]);
        }));
        timeline.setCycleCount(Animation.INDEFINITE);

        playPauseBtn.setOnAction(e -> {
            if (isPlaying) {
                timeline.pause();
                playPauseBtn.setText("Play");
                bottomLabel.setText("Animation paused");
            } else {
                timeline.play();
                playPauseBtn.setText("Pause");
                bottomLabel.setText("Animation playing...");
            }
            isPlaying = !isPlaying;
        });

        speedUpBtn.setOnAction(e -> {
            timeline.setRate(timeline.getRate() + 0.5);
            bottomLabel.setText("Speed increased (x" + String.format("%.1f", timeline.getRate()) + ")");
        });

        speedDownBtn.setOnAction(e -> {
            timeline.setRate(Math.max(0.5, timeline.getRate() - 0.5));
            bottomLabel.setText("Speed decreased (x" + String.format("%.1f", timeline.getRate()) + ")");
        });

        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("Lab 07 - Image Animation");
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}