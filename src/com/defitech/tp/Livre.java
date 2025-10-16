package com.defitech.tp;

import java.time.LocalDate;
import java.time.Month;
import java.util.Objects;

public class Livre implements Empruntable{
    private String titre;
    private String ISBN;
    private Auteur auteur;
    private LocalDate anneePublication;
    private boolean estEmprunte;
    private LocalDate dateRetourPrevue;
    private String emprunteurActuel;

    public Livre() {
        System.out.println("Livre créer");
    }

    public Livre(String titre, String ISBN, Auteur auteur, LocalDate anneePublication) {
        this.titre = titre;
        this.ISBN = ISBN;
        this.auteur = auteur;
        this.auteur.ajouterLivre(this);
        this.anneePublication = anneePublication;
        this.estEmprunte = false;
        this.dateRetourPrevue = null;
        this.emprunteurActuel = "UnKnown";
    }


    public String getTitre(){
        return titre;
    }
    public String getISBN(){
        return ISBN;
    }
    public Auteur getAuteur() {
        return auteur;
    }
    public LocalDate getAnneePublication() {
        return anneePublication;
    }
    public boolean getEstEmprunte() {
        return estEmprunte;
    }


    public String getEmprunteurActuel() {
        return emprunteurActuel;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }
    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }
    public void setAuteur(Auteur auteur) {
        this.auteur = auteur;
    }
    public void setAnneePublication(LocalDate anneePublication) {
        this.anneePublication = anneePublication;
    }

    public void setDateRetourPrevue(LocalDate dateRetourPrevue) {
        this.dateRetourPrevue = dateRetourPrevue;
    }

    public void setEmprunteurActuel(String emprunteurActuel) {
        this.emprunteurActuel = emprunteurActuel;
    }

    public void setEstEmprunte(boolean estEmprunte) {
        this.estEmprunte = estEmprunte;
    }

    @Override
    public String toString() {
        return "Livre {" +
                "titre='" + titre + '\'' +
                ", ISBN='" + ISBN + '\'' +
                ", auteur=" + (auteur != null ? auteur.getFullName() : "N/A") +
                ", anneePublication=" + anneePublication +
                ", estEmprunte=" + estEmprunte +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;
        Livre livre = (Livre) o;
        return Objects.equals(ISBN, livre.getISBN());
    }

    @Override
    public int hashCode() {
        return Objects.hash(ISBN);
    }


    @Override
    public void emprunter(String emprunteur) {
        this.setEstEmprunte(true);
        this.setDateRetourPrevue(LocalDate.now().plusWeeks(2));
        this.setEmprunteurActuel(emprunteur);
    }

    @Override
    public void retourner() {
        this.setEstEmprunte(false);
        this.setDateRetourPrevue(null);
        this.setEmprunteurActuel(null);
    }

    @Override
    public boolean estDisponible() {
        return !estEmprunte;
    }

    @Override
    public LocalDate getDateRetourPrevue() {
        return dateRetourPrevue;
    }


}
