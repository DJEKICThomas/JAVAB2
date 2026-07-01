package org.model.authentication;

public abstract class Authenticator {

    public final boolean authenticate(String username, String password) {
        if (!isLoginExists(username)) {
            System.out.println("Nom d'utilisateur inconnu.");
            return false;
        }

        String storedPassword = getPassword(username);
        if (storedPassword == null) {
            System.out.println("Mot de passe introuvable.");
            return false;
        }

        boolean result = storedPassword.equals(password);
        if (result) {
            System.out.println("Authentification réussie !");
        } else {
            System.out.println("Mot de passe incorrect.");
        }
        return result;
    }

    protected abstract boolean isLoginExists(String username);
    protected abstract String getPassword(String username);
}

