package org.model.entity;

import java.time.LocalDate;
import java.util.Objects;

public class Medecin extends Personne {

    private String nrInami;
    private String specialite;
    private String notes;

    public Medecin(String nom, String prenom, LocalDate dateDeNaissance, char sexe, String nrInami, String specialite, String notes) {
        super(nom, prenom, dateDeNaissance, sexe);
        this.nrInami = nrInami;
        this.specialite = specialite;
        this.notes = notes;
    }

    public String getNrInami() {
        return nrInami;
    }

    public void setNrInami(String nrInami) {
        this.nrInami = nrInami;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "Medecin{" +
                "nrInami='" + nrInami + '\'' +
                ", specialite='" + specialite + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Medecin medecin = (Medecin) o;
        return Objects.equals(nrInami, medecin.nrInami) && Objects.equals(specialite, medecin.specialite) && Objects.equals(notes, medecin.notes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nrInami, specialite, notes);
    }
}
