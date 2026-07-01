package org.view;

import org.controller.Controller;
import org.controller.ControllerActions;
import org.model.entity.Patient;
import org.model.entity.PatientException;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.io.*;

public class JFramePatients extends JFrame implements ViewPatients {
    private JTable table;
    private JMenuItem menuItemAddPatient, menuItemDeletePatient, menuItemUpdatePatient;
    private JMenuItem menuItemExport, menuItemImport, menuItemExportBin, menuItemImportBin;

    public JFramePatients() {
        super("Fenêtre principale");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Menu
        JMenuBar menuBar = new JMenuBar();

        JMenu menuPatients = new JMenu("Patients");
        menuItemAddPatient = new JMenuItem(ControllerActions.ADD);
        menuItemUpdatePatient = new JMenuItem(ControllerActions.UPDATE);
        menuItemDeletePatient = new JMenuItem(ControllerActions.DELETE);
        JMenuItem menuItemQuit = new JMenuItem("Quitter");
        menuItemQuit.addActionListener(e -> System.exit(0));
        menuPatients.add(menuItemAddPatient);
        menuPatients.add(menuItemUpdatePatient);
        menuPatients.add(menuItemDeletePatient);
        menuPatients.addSeparator();
        menuPatients.add(menuItemQuit);

        JMenu menuFichier = new JMenu("Fichier");
        menuItemExport = new JMenuItem("Exporter");
        menuItemImport = new JMenuItem("Importer");
        menuItemExportBin = new JMenuItem("Exporter Binaire");
        menuItemImportBin = new JMenuItem("Importer Binaire");
        menuItemExport.setActionCommand(ControllerActions.EXPORT);
        menuItemImport.setActionCommand(ControllerActions.IMPORT);
        menuItemExportBin.setActionCommand(ControllerActions.EXPORT_BIN);
        menuItemImportBin.setActionCommand(ControllerActions.IMPORT_BIN);
        menuFichier.add(menuItemExport);
        menuFichier.add(menuItemImport);
        menuFichier.add(menuItemExportBin);
        menuFichier.add(menuItemImportBin);

        menuBar.add(menuPatients);
        menuBar.add(menuFichier);
        setJMenuBar(menuBar);

        // Table
        table = new JTable(new PatientTableModel(new ArrayList<>())); // initialisation directe avec PatientTableModel
        table.setColumnModel(new PatientTableColumnModel());
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }

    @Override
    public Patient promptForAddPatient() {
        JDialogPatient dialog = new JDialogPatient(this);
        dialog.setVisible(true);
        Patient patient = dialog.getPatient();
        dialog.dispose();
        return patient;
    }

    @Override
    public Patient promptForPatient() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) return null;

        PatientTableModel model = (PatientTableModel) table.getModel();
        return model.getPatientAt(selectedRow);
    }

    @Override
    public Patient promptForUpdatePatient(Patient p) {
        JDialogPatient dialog = new JDialogPatient(this, p);
        dialog.setVisible(true);
        Patient patient = dialog.getPatient();
        dialog.dispose();
        return patient;
    }

    @Override
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    @Override
    public void displayPatients(ArrayList<Patient> patients) {
        PatientTableModel model = new PatientTableModel(patients);
        table.setModel(model);
        table.setColumnModel(new PatientTableColumnModel());
    }

    @Override
    public void run() {
        setVisible(true);
    }

    @Override
    public void setController(Controller c) {
        menuItemAddPatient.addActionListener(c);
        menuItemUpdatePatient.addActionListener(c);
        menuItemDeletePatient.addActionListener(c);
        menuItemImport.addActionListener(c);
        menuItemExport.addActionListener(c);
        menuItemImportBin.addActionListener(c);
        menuItemExportBin.addActionListener(c);
    }
}
