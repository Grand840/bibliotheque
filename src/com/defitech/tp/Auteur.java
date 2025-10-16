package com.defitech.tp;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Auteur {
    public String nom;
    public String prenom;
    public String nationalite;
    public List livreEcris;

    public Auteur() {
        System.out.println("l'auteur est créé");
    }

    public Auteur(String nom,String prenom,String nationalite) {
        this.nom = nom;
        this.prenom = prenom;
        this.nationalite = nationalite;
        this.livreEcris = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public String getNationalite() {
        return nationalite;
    }
    public List getLivre() {
        return livreEcris;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setLivreEcris(List livreEcris) {
        this.livreEcris = livreEcris;
    }

    public String getFullName() {
        return this.nom + " " + this.prenom;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Auteur auteur = (Auteur) o;
        return Objects.equals(nom, auteur.getNom());
    }

    @Override
    public int hashCode() {
        return Objects.hash(nom);
    }

    public void ajouterLivre(Livre livre) {
        this.livreEcris.add(livre);
    }
}
