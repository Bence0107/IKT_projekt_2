package com.example.konyvtar_2;

public class Konyv {
    String cim;
    String szerzo;
    String mufaj;
    int kiadas_eve;
    boolean kolcsonzheto;

    public Konyv(String cim, String szerzo, String mufaj, int kiadas_eve, boolean kolcsonzheto) {
        this.cim = cim;
        this.szerzo = szerzo;
        this.mufaj = mufaj;
        this.kiadas_eve = kiadas_eve;
        this.kolcsonzheto = kolcsonzheto;
    }

    @Override
    public String toString() {
        return String.format("%s: %s | %s | %d | %s", this.szerzo, this.cim, this.mufaj, this.kiadas_eve, this.kolcsonzheto ? "Kölcsönözhető" : "Nem kölcsönözhető");
    }
}