package main.java.com.ubo.tp.message.ihm.login;

import main.java.com.ubo.tp.message.datamodel.User;

public interface ILoginObserver {
    // Appelé quand connexion réussie
    void onLoginSuccess(User connectedUser);
    
    // Appelé quand création de compte réussie
    void onRegisterSuccess(User newUser);
}