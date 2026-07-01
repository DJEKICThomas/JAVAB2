package org.controller;

import org.model.dao.DAOPatients;

import java.util.ArrayList;
import java.util.Objects;

import org.model.entity.Patient;
import org.view.ViewPatients;
import org.model.DataAccessLayer;

import java.io.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public final class Controller implements ActionListener {

    private DataAccessLayer model;
    private ViewPatients view;

    public Controller(DataAccessLayer model, ViewPatients view) {
        this.model = model;
        this.view = view;
        this.view.setController(this);
    }

    public void run() {
        view.displayPatients(model.getList());
        view.run();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();

        switch (action) {
            case ControllerActions.ADD -> {
                Patient p = view.promptForAddPatient();
                if (p != null) {
                    model.addPatient(p);
                    view.displayPatients(model.getList());
                    view.showMessage("Ajout effectué avec succès !");
                }
            }

            case ControllerActions.DELETE -> {
                Patient p = view.promptForPatient();
                if (p == null) {
                    view.showErrorMessage("Vous devez sélectionner un patient !");
                    return;
                }
                if (model.deletePatient(p)) {
                    view.displayPatients(model.getList());
                    view.showMessage("Suppression effectuée avec succès !");
                } else {
                    view.showErrorMessage("Erreur de suppression...");
                }
            }

            case ControllerActions.IMPORT -> {
                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showOpenDialog(null);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();
                    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                        ArrayList<Patient> imported = new ArrayList<>();
                        String line;
                        while ((line = reader.readLine()) != null) {
                            imported.add(Patient.fromString(line));
                        }

                        // On vide l'ancien contenu du modèle et on met les nouveaux patients
                        for (Patient p : imported) {
                            model.addPatient(p);
                        }

                        view.displayPatients(model.getList());
                        view.showMessage("Importation réussie !");
                    } catch (Exception ex) {
                        view.showErrorMessage("Erreur lors de l'importation : " + ex.getMessage());
                    }
                }
            }

            case ControllerActions.EXPORT -> {
                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showSaveDialog(null);

                if (result == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();

                    if (!file.getName().endsWith(".txt")) {
                        file = new File(file.getAbsolutePath() + ".txt");
                    }

                    try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                        ArrayList<Patient> patients = model.getList();
                        for (Patient p : patients) {
                            writer.write(p.toDataString());
                            writer.newLine();
                        }
                        view.showMessage("Patients exportés avec succès.");
                    } catch (IOException ex) {
                        view.showErrorMessage("Erreur lors de l'exportation : " + ex.getMessage());
                    }
                }
            }

            case ControllerActions.IMPORT_BIN -> {
                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showOpenDialog(null);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();
                    model.load(file.getAbsolutePath());
                    view.displayPatients(model.getList());
                    view.showMessage("Importation binaire réussie !");
                }
            }

            case ControllerActions.EXPORT_BIN -> {
                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showSaveDialog(null);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();
                    model.save(file.getAbsolutePath());
                    view.showMessage("Exportation binaire réussie !");
                }
            }

            case ControllerActions.UPDATE -> {
                Patient toUpdate = view.promptForPatient();
                if (toUpdate == null) {
                    view.showErrorMessage("Aucun patient sélectionné pour la modification.");
                    return;
                }

                Patient updatedPatient = view.promptForUpdatePatient(toUpdate);
                if (updatedPatient != null) {
                    // Si le numéro SIS est le même (non modifiable), on peut juste mettre à jour les champs
                    if (model.updatePatient(updatedPatient)) {
                        view.displayPatients(model.getList());
                        view.showMessage("Modification effectuée avec succès !");
                    } else {
                        view.showErrorMessage("Échec de la modification.");
                    }
                }
            }

            default -> {
                view.showErrorMessage("Action non reconnue : " + action);
            }
        }
    }
}
