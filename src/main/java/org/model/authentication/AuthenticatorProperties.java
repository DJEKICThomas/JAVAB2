package org.model.authentication;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class AuthenticatorProperties extends Authenticator {

    private final Properties properties = new Properties();

    public AuthenticatorProperties() {
        // Charger les propriétés à partir du fichier
        try (var input = getClass().getClassLoader().getResourceAsStream("users.properties")) {
            if (input == null) {
                System.err.println("Fichier users.properties non trouvé !");
            } else {
                properties.load(input);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @Override
    protected boolean isLoginExists(String username) {
        return properties.containsKey(username);
    }

    @Override
    protected String getPassword(String username) {
        return properties.getProperty(username);
    }
}
