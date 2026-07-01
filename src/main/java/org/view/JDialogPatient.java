package org.view;

import org.model.entity.Patient;
import org.model.entity.PatientException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class JDialogPatient extends JDialog {
    private JTextField txtNrSis, txtNom, txtPrenom, txtDateNaissance, txtSexe;
    private JButton btnAjouter, btnModifier, btnSupprimer;
    private Patient patient;

    public JDialogPatient(JFrame parent) {
        super(parent, "Ajouter Patient", true);
        setSize(300, 250);
        setLocationRelativeTo(parent);

        setLayout(new GridLayout(6, 2));

        // Nr SIS
        add(new JLabel("Nr SIS:"));
        txtNrSis = new JTextField();
        add(txtNrSis);

        // Nom et prénom
        add(new JLabel("Nom:"));
        txtNom = new JTextField();
        add(txtNom);

        add(new JLabel("Prénom:"));
        txtPrenom = new JTextField();
        add(txtPrenom);

        // Date de naissance (au format dd/MM/yyyy)
        add(new JLabel("Date de naissance (dd/MM/yyyy):"));
        txtDateNaissance = new JTextField();
        add(txtDateNaissance);

        // Sexe
        add(new JLabel("Sexe (M/F):"));
        txtSexe = new JTextField();
        add(txtSexe);

        // Bouton ajouter
        btnAjouter = new JButton("Ajouter");
        add(btnAjouter);

        // Action bouton Ajouter
        btnAjouter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ajouterPatient();
            }
        });

        //setVisible(true);
    }

    // Constructeur pour Modifier un Patient existant
    public JDialogPatient(JFrame parent, Patient patient) {
        super(parent, "Modifier Patient", true);
        this.patient = patient; // On garde la référence du patient à modifier
        setSize(300, 250);
        setLocationRelativeTo(parent);

        setLayout(new GridLayout(6, 2));

        // Nr SIS (lecture seule car non modifiable)
        add(new JLabel("Nr SIS:"));
        txtNrSis = new JTextField(patient.getNrSis());
        txtNrSis.setEditable(false);  // Le Nr SIS ne doit pas être modifié
        add(txtNrSis);

        // Nom et prénom
        add(new JLabel("Nom:"));
        txtNom = new JTextField(patient.getNom());
        add(txtNom);

        add(new JLabel("Prénom:"));
        txtPrenom = new JTextField(patient.getPrenom());
        add(txtPrenom);

        // Date de naissance (au format dd/MM/yyyy)
        add(new JLabel("Date de naissance (dd/MM/yyyy):"));
        txtDateNaissance = new JTextField(patient.getDateNaissanceString()); // Prendre la date au format string
        add(txtDateNaissance);

        // Sexe
        add(new JLabel("Sexe (M/F):"));
        txtSexe = new JTextField(String.valueOf(patient.getSexe()));
        add(txtSexe);

        // Bouton modifier
        btnModifier = new JButton("Modifier");
        add(btnModifier);

        // Action bouton Modifier
        btnModifier.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modifierPatient();
            }
        });

        //setVisible(true);
    }

    private void ajouterPatient() {
        try {
            String nrSis = txtNrSis.getText();
            String nom = txtNom.getText();
            String prenom = txtPrenom.getText();
            String dateStr = txtDateNaissance.getText();
            String sexeStr = txtSexe.getText().toUpperCase();

            // Validation de la date de naissance
            LocalDate dateDeNaissance = validerDate(dateStr);
            if (dateDeNaissance == null) {
                JOptionPane.showMessageDialog(this, "Format de date invalide. Veuillez entrer la date au format dd/MM/yyyy.");
                return;
            }

            // Validation du sexe
            char sexe = validerSexe(sexeStr);
            if (sexe == ' ') {
                JOptionPane.showMessageDialog(this, "Sexe invalide. Veuillez entrer M ou F.");
                return;
            }

            // Crée un patient avec les données saisies
            patient = new Patient(nrSis, nom, prenom, dateDeNaissance, sexe, "");

            // Ferme le dialogue
            dispose();
        } catch (PatientException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout du patient: " + e.getMessage());
        }
    }

    // Méthode pour modifier un patient existant
    private void modifierPatient() {
        try {
            String nom = txtNom.getText();
            String prenom = txtPrenom.getText();
            String dateStr = txtDateNaissance.getText();
            String sexeStr = txtSexe.getText().toUpperCase();

            // Validation de la date de naissance
            LocalDate dateDeNaissance = validerDate(dateStr);
            if (dateDeNaissance == null) {
                JOptionPane.showMessageDialog(this, "Format de date invalide. Veuillez entrer la date au format dd/MM/yyyy.");
                return;
            }

            // Validation du sexe
            char sexe = validerSexe(sexeStr);
            if (sexe == ' ') {
                JOptionPane.showMessageDialog(this, "Sexe invalide. Veuillez entrer M ou F.");
                return;
            }

            // Mettre à jour les informations du patient
            patient.setNom(nom);
            patient.setPrenom(prenom);
            patient.setDateDeNaissance(dateDeNaissance);
            patient.setSexe(sexe);

            // Ferme le dialogue
            dispose();
        } catch (Exception e) {
            // Pour toutes les autres exceptions non prévues
            JOptionPane.showMessageDialog(this, "Erreur inattendue lors de la modification: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Méthode pour valider et convertir la date au format dd/MM/yyyy
    private LocalDate validerDate(String dateStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return LocalDate.parse(dateStr, formatter);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    // Méthode pour valider le sexe (M ou F)
    private char validerSexe(String sexeStr) {
        if (sexeStr.equals("M")) return 'M';
        if (sexeStr.equals("F")) return 'F';
        return ' '; // Retourne un espace si le sexe est invalide
    }

    public Patient getPatient() {
        return patient;
    }
}
