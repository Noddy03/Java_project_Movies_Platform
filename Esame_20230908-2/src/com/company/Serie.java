package com.company;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class Serie extends Contenuto {

    int seasons;
    int selected = 0;
    private EventHandler<ActionEvent> seriesListener = new EventHandler<>() {
        @Override
        public void handle(ActionEvent actionEvent) {
            selected++;
            ((Button)actionEvent.getTarget()).setDisable(true);
            updateBtnAcquista();
        }
    };

    public Serie(String titolo, int anno, String lingua, int seasons, double prezzo_base) {
        super(titolo, anno, lingua, prezzo_base);
        this.seasons = seasons;
    }

    @Override
    public Color getBackground() {
        return Color.MAGENTA;
    }

    @Override
    public int getTypeOrder() {
        return 1;
    }

    @Override
    public VBox getDetails() {
        if(vb == null) {
            VBox vb = super.getDetails();
            HBox hb = new HBox();
            for (int i = 0; i < seasons; i++) {
                Button btn = new Button(String.format("S%d", i));
                btn.setOnAction(seriesListener);
                hb.getChildren().add(btn);
            }
            hb.setAlignment(Pos.CENTER);
            vb.getChildren().add(vb.getChildren().size() - 1, hb);
        }
        return vb;
    }

    @Override
    public double getPrezzoScontato() {
        double prezzo = super.getPrezzoScontato() * selected;
        if(selected == 0)
            return prezzo;
        else if(selected < seasons)
            return prezzo * 0.75;
        else
            return prezzo * 0.5;
    }
}
