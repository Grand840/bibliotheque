package com.defitech.tp;

import java.time.LocalDate;

public class LivreAudio extends Livre{
    private int duree;
    private String narrateur;

    public LivreAudio(String titre, String ISBN, Auteur auteur, LocalDate anneePublication, int duree, String narrateur) {
        super(titre, ISBN, auteur, anneePublication);
        this.duree = duree;
        this.narrateur = narrateur;
    }

    public int getDuree() {
        return duree;
    }
    public String getNarrateur() {
        return narrateur;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public void setNarrateur(String narrateur) {
        this.narrateur = narrateur;
    }
}
