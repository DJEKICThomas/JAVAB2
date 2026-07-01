package org.view;

import org.model.entity.Patient;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;

public class PatientTableModel extends AbstractTableModel {

    private ArrayList<Patient> patients;

    public PatientTableModel(ArrayList<Patient> data) {
        this.patients = data;
    }

    @Override
    public int getRowCount() {
        return patients.size();
    }

    @Override
    public int getColumnCount() {
        return 6;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Patient patient = patients.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> patient.getNrSis();
            case 1 -> patient.getNom();
            case 2 -> patient.getPrenom();
            case 3 -> patient.getDateDeNaissance().toString();
            case 4 -> patient.getSexe();
            case 5 -> patient.getNote();
            default -> null;
        };
    }

    @Override
    public String getColumnName(int columnIndex) {
        return switch (columnIndex) {
            case 0 -> "Nr SIS";
            case 1 -> "Nom";
            case 2 -> "Prénom";
            case 3 -> "Date Naissance";
            case 4 -> "Sexe";
            case 5 -> "Note";
            default -> "";
        };
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 0 -> String.class;
            case 1 -> String.class;
            case 2 -> String.class;
            case 3 -> String.class;
            case 4 -> Character.class;
            case 5 -> String.class;
            default -> Object.class;
        };
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    public Patient getPatientAt(int index) {
        if (index >= 0 && index < patients.size()) {
            return patients.get(index);
        } else {
            return null; // ou throw IllegalArgumentException si tu préfères
        }
    }

    public void setPatients(ArrayList<Patient> newPatients) {
        this.patients = newPatients;
        fireTableDataChanged();
    }
}
