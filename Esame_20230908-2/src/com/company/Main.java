package com.company;


import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


public class Main extends Application {

    public static final int NBOXES = 3;
    public static final int WIDTH = 450;
    public static final int HEIGHT = 200;
    public static final double SPACING = 10;
    ContentTab boxes[] = new ContentTab[NBOXES];

    List<Contenuto> catalogue = new ArrayList<>();
    Contenuto selected;

    Button btnPrev = new Button("<");
    Button btnNext = new Button(">");



    int currentFirst = 0;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primarystage) throws Exception {
        BorderPane root = new BorderPane();

        Button btnClear = new Button("Clear");
        VBox vbLeft = new VBox(btnClear);
        root.setLeft(vbLeft);

        Label lblSort = new Label("Ordina per:");
        Button btnName = new Button("Nome");
        Button btnYear = new Button("Anno");
        Button btnType = new Button("Tipo");

        VBox vbRight = new VBox(lblSort, btnName, btnYear, btnType);
        vbRight.setSpacing(SPACING);
        root.setRight(vbRight);

        HBox hbTop = new HBox(btnPrev);

        for (int i = 0; i < NBOXES; i++) {
            ContentTab ct = new ContentTab();
            boxes[i] = ct;
            boxes[i].setOnMouseClicked(new EventHandler<MouseEvent>() {
                @Override
                public void handle(MouseEvent mouseEvent) {

                    selected = ct.contenuto;
                    root.setCenter(new StackPane(selected.getDetails()));
                }
            });
            hbTop.getChildren().add(boxes[i]);
        }

        hbTop.getChildren().add(btnNext);
        root.setTop(hbTop);

        btnPrev.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                if(currentFirst > 0) {
                    currentFirst--;
                    updateList();
                } else {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION, "Nessun elemento precendente", ButtonType.OK);
                    alert.showAndWait();
                }
            }
        });

        btnNext.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                if(currentFirst < catalogue.size()-NBOXES) {
                    currentFirst++;
                    updateList();
                } else {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION, "Nessun elemento successivo", ButtonType.OK);
                    alert.showAndWait();
                }
            }
        });

        btnName.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                Collections.sort(catalogue);
                updateList();
            }
        });

        btnYear.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                catalogue.sort(new Comparator<Contenuto>() {
                    @Override
                    public int compare(Contenuto o1, Contenuto o2) {
                        int order = o1.anno - o2.anno;
                        if (order != 0)
                            return order;
                        else
                            return o1.titolo.compareTo(o2.titolo);
                    }
                });
                updateList();
            }
        });

        btnType.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                catalogue.sort(new Comparator<Contenuto>() {
                    @Override
                    public int compare(Contenuto o1, Contenuto o2) {
                        int order = o1.getTypeOrder() - o2.getTypeOrder();
                        if (order != 0)
                            return order;
                        else
                            return o1.titolo.compareTo(o2.titolo);
                    }
                });
                updateList();
            }
        });

        btnClear.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.setCenter(null);
            }
        });

        updateList();

        primarystage.setTitle("StreamThis!");
        primarystage.setScene(new Scene(root, WIDTH, HEIGHT));
        primarystage.show();
    }

    private void updateList() {
        for (int i = 0; i < NBOXES; i++) {
            boxes[i].change(catalogue.get(currentFirst + i));
        }
    }

    public Main() {
        catalogue.add(new Serie("Boris", 2010, "Italiano", 4, 10));
        catalogue.add(new Anime("Attack on Titan", 2013, "Giapponese", "Inglese", 10));
        catalogue.add(new Film("Parasite", 2019, "Inglese", 20));
        catalogue.add(new Anime("Pokemon", 2010, "Inglese", null, 10));
        catalogue.add(new Film("The Irishman", 2019, "Inglese", 5));
        catalogue.add(new Serie("1994", 2019, "Italiano", 3, 10));
        catalogue.add(new Film("Her", 2013, "Inglese", 20));

        Collections.sort(catalogue);
    }
}
