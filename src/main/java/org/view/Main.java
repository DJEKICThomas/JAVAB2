package org.view;

import org.controller.Controller;
import org.model.dao.DAOPatients;
import org.model.entity.PatientException;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;

public class Main {
    public static void main(String[] args) throws PatientException {
        // Crée la fenêtre principale

        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }

        JFramePatients mainWindow = new JFramePatients();

        // Injecte le contrôleur (il appellera setController lui-même)
        new Controller(new DAOPatients(), mainWindow);

        // Lance la fenêtre de login
        JFrame loginFrame = JFrameLogin.createLoginFrame(mainWindow);
        loginFrame.setVisible(true);
    }
}
