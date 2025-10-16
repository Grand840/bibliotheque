package com.defitech.tp;

import java.time.LocalDate;

public class LivreNumerique extends Livre {
    private double tailleMo;
    private String format;

    public LivreNumerique(String titre, String ISBN, Auteur auteur, LocalDate anneePublication, double tailleMo, String format) {
        super(titre, ISBN, auteur, anneePublication);
        this.tailleMo = tailleMo;
        this.format = format;
    }

    public double getTailleMo() {
        return tailleMo;
    }
    public String getFormat() {
        return format;
    }

    public void setTailleMo(double tailleMo) {
        this.tailleMo = tailleMo;
    }

    public void setFormat(String format) {
        this.format = format;
    }
}
