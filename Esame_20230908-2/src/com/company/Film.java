package com.company;

import javafx.scene.paint.Color;

import java.util.List;

public class Film extends Contenuto {

    public Film(String titolo, int anno, String lingua, double prezzo_base) {
        super(titolo, anno, lingua, prezzo_base);
    }

    @Override
    public Color getBackground() {
        return Color.CYAN;
    }

    @Override
    public int getTypeOrder() {
        return 0;
    }
}
