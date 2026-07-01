package org.view;

import org.model.authentication.AuthenticatorProperties;
import org.controller.Controller;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JFrameLogin {

    private static Controller controller;

    public static JFrame createLoginFrame(JFramePatients mainWindow) {
        JFrame frame = new JFrame("Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 150);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        frame.add(panel);
        placeComponents(panel, frame, mainWindow);

        return frame;
    }

    private static void placeComponents(JPanel panel, JFrame loginFrame, JFrame mainWindow) {
        panel.setLayout(null);

        JLabel userLabel = new JLabel("Nom d'utilisateur");
        userLabel.setBounds(10, 20, 150, 25);
        panel.add(userLabel);

        JTextField userText = new JTextField(20);
        userText.setBounds(160, 20, 165, 25);
        panel.add(userText);

        JLabel passwordLabel = new JLabel("Mot de passe");
        passwordLabel.setBounds(10, 50, 150, 25);
        panel.add(passwordLabel);

        JPasswordField passwordText = new JPasswordField(20);
        passwordText.setBounds(160, 50, 165, 25);
        panel.add(passwordText);

        JButton loginButton = new JButton("Connexion");
        loginButton.setBounds(10, 80, 150, 25);
        panel.add(loginButton);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nom = userText.getText();
                String mdp = new String(passwordText.getPassword());

                // Utilisation de PropertiesAuthenticator au lieu de MapAuthenticator
                AuthenticatorProperties authenticator = new AuthenticatorProperties();
                boolean success = authenticator.authenticate(nom, mdp);

                if (success) {
                    loginFrame.dispose();
                    mainWindow.setVisible(true);
                    controller.run();
                } else {
                    JOptionPane.showMessageDialog(loginFrame, "Accès refusé.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
