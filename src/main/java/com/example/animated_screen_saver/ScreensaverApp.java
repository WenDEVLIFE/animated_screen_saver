package com.example.animated_screen_saver;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class ScreensaverApp extends Application {

    private static final int WIDTH = 1280;
    private static final int HEIGHT = 720;

    private KineticSculpture sculpture;

    @Override
    public void start(Stage stage) {
        Group root = new Group();
        sculpture = new KineticSculpture();
        root.getChildren().add(sculpture.getRoot());

        // Setup 3D Scene
        Scene scene = new Scene(root, WIDTH, HEIGHT, true, SceneAntialiasing.BALANCED);
        scene.setFill(Color.BLACK);

        // Setup Camera
        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-1000);
        camera.setNearClip(0.1);
        camera.setFarClip(5000.0);
        camera.setFieldOfView(45);
        scene.setCamera(camera);

        // Setup Lighting (Add some depth)
        PointLight light = new PointLight(Color.WHITE);
        light.setTranslateZ(-1500);
        light.setTranslateX(500);
        light.setTranslateY(-500);
        root.getChildren().add(light);

        AmbientLight ambient = new AmbientLight(Color.rgb(40, 40, 40));
        root.getChildren().add(ambient);

        stage.setTitle("Cosmic Kinetic Sculpture Screensaver");
        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.show();

        // Animation Loop
        new AnimationTimer() {
            @Override
            public void handle(long now) {
                sculpture.update(now);
            }
        }.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
