package com.example.lab_3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import java.io.File;

public class HelloController {

    @FXML
    private ImageView imageView;

    @FXML
    private Label positionLabel;

    private Iterator iterator;
    private ImageLoader imageLoader;

    @FXML
    public void initialize() {
        imageLoader = new ImageLoader();
        File imagesDir = new File("image");

        if (imagesDir.exists() && imagesDir.isDirectory()) {
            ImageCollection imageCollection = new ImageCollection(imagesDir);
            iterator = imageCollection.getIterator();

            if (iterator.totalCount() > 0) {
                showFirst();
            }
        } else {
            positionLabel.setText("Папка 'image' не найдена!");
        }
    }

    @FXML
    private void onFirstClick() {
        showFirst();
    }

    @FXML
    private void onLastClick() {
        File file = (File) iterator.last();
        showImage(file);
    }

    private void showFirst() {
        File file = (File) iterator.first();
        showImage(file);
    }

    private void showImage(File file) {
        if (file != null) {
            imageView.setImage(imageLoader.loadFromFile(file));
            positionLabel.setText(iterator.currentIndex() + " из " + iterator.totalCount());
        }
    }

    @FXML
    private void onNextClick() {
        if (iterator.hasNext()) {
            File file = (File) iterator.next();
            showImage(file);

        }
    }

    @FXML
    private void onPrevClick() {
        if (iterator.hasPreview()) {
            File file = (File) iterator.preview();
            showImage(file);
        } else {
            File file = (File) iterator.last();
            showImage(file);
        }
    }
}