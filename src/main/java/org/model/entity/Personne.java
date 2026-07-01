package org.model.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class Personne implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nom;
    private String prenom;
    private LocalDate dateDeNaissance;
    private char sexe;

    // Constructeur principal
    public Personne(String nom, String prenom, LocalDate dateDeNaissance, char sexe) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateDeNaissance = dateDeNaissance;
        this.sexe = sexe;
    }

    // Constructeur par défaut
    public Personne() {
    }

    // Getters et setters
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public LocalDate getDateDeNaissance() {
        return dateDeNaissance;
    }

    public void setDateDeNaissance(LocalDate dateDeNaissance) {
        this.dateDeNaissance = dateDeNaissance;
    }

    public char getSexe() {
        return sexe;
    }

    public void setSexe(char sexe) {
        this.sexe = sexe;
    }

    // Méthode pour afficher la date de naissance sous forme de chaîne formatée
    public String getDateNaissanceString() {
        return dateDeNaissance.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    // Méthodes de redéfinition
    @Override
    public String toString() {
        return "Personne{" +
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", dateDeNaissance=" + dateDeNaissance +
                ", sexe=" + sexe +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Personne personne = (Personne) o;
        return sexe == personne.sexe &&
                Objects.equals(nom, personne.nom) &&
                Objects.equals(prenom, personne.prenom) &&
                Objects.equals(dateDeNaissance, personne.dateDeNaissance);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nom, prenom, dateDeNaissance, sexe);
    }
}
