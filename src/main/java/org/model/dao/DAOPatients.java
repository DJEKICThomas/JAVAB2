package org.model.dao;

import org.model.DataAccessLayer;
import org.model.entity.Patient;
import org.model.entity.PatientException;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

public class DAOPatients implements DataAccessLayer {
    private final ArrayList<Patient> patients;

    public DAOPatients() {
        patients = new ArrayList<>();
    }

    @Override
    public int addPatient(Patient patient) {
        if (patient == null) return -1;
        patients.add(patient);
        return 1;
    }

    @Override
    public boolean updatePatient(Patient p) {
        for (int i = 0; i < patients.size(); i++) {
            if (Objects.equals(patients.get(i).getNrSis(), p.getNrSis())) {
                patients.set(i, p);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean deletePatient(Patient p) {
        return patients.removeIf(patient -> patient.getNrSis().equals(p.getNrSis()));
    }

    @Override
    public ArrayList<Patient> getList() {
        return new ArrayList<>(patients);
    }

    @Override
    public Patient getPatientByNrSis(String nrSis) {
        for (Patient p : patients) {
            if (p.getNrSis().equals(nrSis)) {
                return p;
            }
        }
        return null;
    }

    public void save(String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(patients);
        } catch (IOException e) {
            System.err.println("Erreur de sauvegarde : " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void load(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            ArrayList<Patient> loaded = (ArrayList<Patient>) ois.readObject();
            patients.clear();
            patients.addAll(loaded);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur de chargement : " + e.getMessage());
        }
    }

    public void exportToCSV(String filePath) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            for (Patient p : patients) {
                pw.println(String.join(";", p.getNrSis(), p.getNom(), p.getPrenom(),
                        p.getDateDeNaissance().toString(), String.valueOf(p.getSexe()), p.getNote()));
            }
        } catch (IOException e) {
            System.err.println("Erreur export CSV : " + e.getMessage());
        }
    }

    public void importFromCSV(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            patients.clear();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 6) {
                    String nrSis = parts[0];
                    String nom = parts[1];
                    String prenom = parts[2];
                    LocalDate date = LocalDate.parse(parts[3]);
                    char sexe = parts[4].charAt(0);
                    String note = parts[5];
                    patients.add(new Patient(nrSis, nom, prenom, date, sexe, note));
                }
            }
        } catch (IOException | PatientException e) {
            System.err.println("Erreur import CSV : " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "DAOPatients{" + "patients=" + patients + '}';
    }
}
