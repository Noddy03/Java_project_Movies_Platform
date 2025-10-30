package com.company;

import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Anime extends Contenuto {
    String subtitles;


    public Anime(String titolo, int anno, String lingua, String subtitles, double prezzo_base) {
        super(titolo, anno, lingua, prezzo_base);
        this.subtitles = subtitles;
    }

    @Override
    public Color getBackground() {
        return Color.SALMON;
    }

    @Override
    public int getTypeOrder() {
        return 2;
    }

    @Override
    public VBox getDetails() {
        if(vb==null) {
            VBox vb = super.getDetails();
            String str = "Sottotitoli: ";
           if(subtitles != null)
                str += subtitles;
            else
                str += '-';
            vb.getChildren().add(vb.getChildren().size()-1, new Text(str));
        }
        return vb;
    }
}
