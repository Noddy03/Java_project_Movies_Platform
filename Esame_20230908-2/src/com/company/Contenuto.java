package com.company;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

import java.util.List;
import java.util.Stack;

public abstract class Contenuto implements Comparable<Contenuto> {

    public static final double SCONTATO_2015 = 0.90;
    String titolo;
    int anno;
    String lingua;
    double prezzo_base;

    Button btnAcquista = new Button();
    VBox vb;

    public Contenuto(String titolo, int anno, String lingua, double prezzo_base) {
        this.titolo = titolo;
        this.anno = anno;
        this.lingua = lingua;
        this.prezzo_base = prezzo_base;

        btnAcquista.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                Alert alert = new Alert(Alert.AlertType.ERROR,"ERRORE: Connessione non presente", ButtonType.OK);
                alert.showAndWait();
            }
        });

        updateBtnAcquista();
    }

    public String getShort() {
        return String.format("%s ('%d)", this.titolo, this.anno % 100);
    }

    public abstract Color getBackground();

    public abstract int getTypeOrder();

    public double getPrezzoScontato() {
        if(anno < 2015)
            return prezzo_base * SCONTATO_2015;
        else
            return prezzo_base;
    }

    @Override
    public int compareTo(Contenuto o) {
        return titolo.compareTo(o.titolo);
    }

    public VBox getDetails() {
        if(vb == null) {
            vb = new VBox(
                    new Text(String.format("Titolo: %s", titolo)),
                    new Text(String.format("Anno: %d", anno)),
                    new Text(String.format("Lingua: %s", lingua)),
                    new Text(String.format("Prezzo base: %.2f€", prezzo_base)),
                    btnAcquista
            );
            vb.setAlignment(Pos.CENTER);
        }
        return vb;
    }

    void updateBtnAcquista() {
        btnAcquista.setText(String.format("Acquista %.2f€", getPrezzoScontato()));
    }
}
