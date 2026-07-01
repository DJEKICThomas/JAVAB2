package org.view;

import org.model.dao.DAOPatients;
import org.model.entity.Patient;
import org.model.entity.PatientException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ViewPatientsGUI {
    private DAOPatients dao = new DAOPatients();

    public JFrame createMainWindow() throws PatientException {
        JFrame mainWindow = new JFrame("Gestion des Patients");
        mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainWindow.setSize(800, 500);
        mainWindow.setLocationRelativeTo(null);
        mainWindow.setLayout(new BorderLayout());

        // Table
        String[] columnNames = {"Nr SIS", "Nom", "Prénom", "Date de naissance", "Sexe", "Note"};
        List<Patient> patients = dao.getList();
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        for (Patient p : patients) {
            model.addRow(new Object[]{
                    p.getNrSis(), p.getNom(), p.getPrenom(), p.getDateDeNaissance(), p.getSexe(), p.getNote()
            });
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        mainWindow.add(scrollPane, BorderLayout.CENTER);

        // Menu en haut
        JMenuBar menuBar = new JMenuBar();
        JMenu menuModifier = new JMenu("Modifier");
        JMenuItem ajouter = new JMenuItem("Ajouter");
        menuModifier.add(ajouter);
        menuBar.add(menuModifier);
        mainWindow.setJMenuBar(menuBar);

        // Action ajouter
        ajouter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JDialogPatient dialog = new JDialogPatient(mainWindow);
                dialog.setVisible(true);

                Patient newPatient = dialog.getPatient();
                if (newPatient != null) {
                    int result = dao.addPatient(newPatient);
                    if (result == 1) {
                        JOptionPane.showMessageDialog(mainWindow, "Patient ajouté avec succès !");
                        model.addRow(new Object[]{
                                newPatient.getNrSis(),
                                newPatient.getNom(),
                                newPatient.getPrenom(),
                                newPatient.getDateDeNaissance(),
                                newPatient.getSexe(),
                                //newPatient.getNote()
                        });
                    } else {
                        JOptionPane.showMessageDialog(mainWindow, "Erreur lors de l'ajout du patient.");
                    }
                }
            }
        });

        return mainWindow;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    ViewPatientsGUI gui = new ViewPatientsGUI();
                    gui.createMainWindow().setVisible(true);
                } catch (PatientException e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
