package org.model.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;

public class Patient extends Personne {
    private String nrSis;
    private String note;

    // Constructeur avec tous les paramètres
    public Patient(String nrSis, String nom, String prenom, LocalDate dateDeNaissance, char sexe, String note) throws PatientException {
        super(nom, prenom, dateDeNaissance, sexe);  // Appel du constructeur de la classe mère
        this.nrSis = nrSis;
        this.note = note;
    }

    // Constructeur avec jour, mois, année pour la date de naissance
    public Patient(String nrSis, String nom, String prenom, int jour, int mois, int annee, char sexe, String note) throws PatientException {
        super(nom, prenom, LocalDate.of(annee, mois, jour), sexe);  // Appel du constructeur de la classe mère avec la date
        this.nrSis = nrSis;
        this.note = note;
    }

    // Getters et setters
    public String getNrSis() {
        return nrSis;
    }

    public void setNrSis(String nrSis) {
        this.nrSis = nrSis;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    // Redéfinition de la méthode toString() pour inclure des informations spécifiques à Patient
    @Override
    public String toString() {
        return super.toString() + ", nrSis='" + nrSis + "', note='" + note + "'";
    }

    // Méthode pour convertir une ligne (String) en un objet Patient
    public static Patient fromString(String line) throws PatientException {
        try {
            String[] parts = line.split(";");
            if (parts.length < 6) {
                // Ajouter un champ 'note' vide si absent
                parts = Arrays.copyOf(parts, 6);
                parts[5] = ""; // Remplir la note vide si elle manque
            }

            String nrSis = parts[0];
            String nom = parts[1];
            String prenom = parts[2];
            String dateStr = parts[3];
            char sexe = parts[4].charAt(0);
            String note = parts[5];

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dateDeNaissance = LocalDate.parse(dateStr, formatter);

            return new Patient(nrSis, nom, prenom, dateDeNaissance, sexe, note);
        } catch (DateTimeParseException e) {
            throw new PatientException("Format de date invalide : " + e.getMessage());
        } catch (Exception e) {
            throw new PatientException("Erreur lors de la création du patient : " + e.getMessage());
        }
    }

    public String toDataString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return nrSis + ";" + getNom() + ";" + getPrenom() + ";" + getDateDeNaissance().format(formatter) + ";" + getSexe() + ";" + note;
    }
}
