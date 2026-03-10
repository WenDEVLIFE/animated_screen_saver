package com.example.animated_screen_saver;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.shape.Cylinder;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class KineticSculpture {

    private final Group root = new Group();
    private final List<Box> fragments = new ArrayList<>();
    private final List<Sphere> pulsators = new ArrayList<>();
    private final List<Cylinder> connectors = new ArrayList<>();

    private final Group sculptureGroup = new Group();
    private final Rotate rotateX = new Rotate(0, Rotate.X_AXIS);
    private final Rotate rotateY = new Rotate(0, Rotate.Y_AXIS);
    private final Rotate rotateZ = new Rotate(0, Rotate.Z_AXIS);

    public KineticSculpture() {
        root.getChildren().add(sculptureGroup);
        sculptureGroup.getTransforms().addAll(rotateX, rotateY, rotateZ);
        createAssets();
    }

    private void createAssets() {
        Random random = new Random();

        // 1. Central Core (Sphere)
        Sphere core = new Sphere(50);
        PhongMaterial coreMaterial = new PhongMaterial(Color.MIDNIGHTBLUE);
        coreMaterial.setSpecularColor(Color.CYAN);
        core.setMaterial(coreMaterial);
        sculptureGroup.getChildren().add(core);

        // 2. Fragmented Ring (Boxes) - At least 20 nodes total
        for (int i = 0; i < 24; i++) {
            double angle = Math.toRadians(i * (360.0 / 24));
            double radius = 150 + random.nextDouble() * 50;

            Box fragment = new Box(20, 20, 20);
            fragment.setTranslateX(Math.cos(angle) * radius);
            fragment.setTranslateY(Math.sin(angle) * radius);
            fragment.setTranslateZ((random.nextDouble() - 0.5) * 100);

            PhongMaterial material = new PhongMaterial(Color.hsb(random.nextDouble() * 360, 0.7, 0.9));
            fragment.setMaterial(material);

            fragments.add(fragment);
            sculptureGroup.getChildren().add(fragment);
        }

        // 3. Pulsating Orbits (Spheres)
        for (int i = 0; i < 8; i++) {
            Sphere pulsator = new Sphere(15);
            double radius = 300 + i * 40;
            double angle = i * (Math.PI / 4);

            pulsator.setTranslateX(Math.cos(angle) * radius);
            pulsator.setTranslateY(Math.sin(angle) * radius);

            PhongMaterial material = new PhongMaterial(Color.HOTPINK);
            material.setSelfIlluminationMap(null); // Just for color consistency
            pulsator.setMaterial(material);

            pulsators.add(pulsator);
            sculptureGroup.getChildren().add(pulsator);
        }

        // 4. Connectors (Cylinders)
        for (int i = 0; i < 6; i++) {
            Cylinder connector = new Cylinder(2, 600);
            connector.setRotate(i * 60);
            PhongMaterial material = new PhongMaterial(Color.WHITE);
            connector.setMaterial(material);
            connectors.add(connector);
            sculptureGroup.getChildren().add(connector);
        }
    }

    public Group getRoot() {
        return root;
    }

    public void update(long now) {
        double time = now / 1_000_000_000.0; // Seconds

        // Global rotations
        rotateX.setAngle(time * 10);
        rotateY.setAngle(time * 15);
        rotateZ.setAngle(time * 5);

        // Individual updates
        for (int i = 0; i < fragments.size(); i++) {
            Box box = fragments.get(i);
            box.setRotate(time * 50 + i * 10);

            // Subtle wave movement
            double offset = Math.sin(time + i * 0.5) * 20;
            box.setTranslateZ(offset);
        }

        for (int i = 0; i < pulsators.size(); i++) {
            Sphere sphere = pulsators.get(i);
            // Pulsating scale
            double scale = 1.0 + 0.5 * Math.sin(time * 2 + i);
            sphere.setScaleX(scale);
            sphere.setScaleY(scale);
            sphere.setScaleZ(scale);

            // Color shift logic (simplified)
            PhongMaterial mat = (PhongMaterial) sphere.getMaterial();
            mat.setDiffuseColor(Color.hsb((time * 30 + i * 40) % 360, 0.8, 1.0));
        }
    }
}
