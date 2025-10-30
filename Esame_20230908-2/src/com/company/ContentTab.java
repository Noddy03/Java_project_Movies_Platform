package com.company;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;


public class ContentTab extends StackPane {
    public static final int WIDTH = 130;
    public static final int HEIGTH = 40;
    Rectangle bg = new Rectangle(WIDTH, HEIGTH);
    Label lbl = new Label("prova");

    Contenuto contenuto;

    public ContentTab() {
        getChildren().addAll(bg, lbl);
        bg.setFill(Color.WHITE);
    }

    public void change(Contenuto contenuto) {
        this.contenuto = contenuto;
        bg.setFill(contenuto.getBackground());
        lbl.setText(contenuto.getShort());
    }

    public VBox getDetails() {
        return contenuto.getDetails();
    }
}
