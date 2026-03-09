package main.java.com.ubo.tp.message.ihm.login;

import main.java.com.ubo.tp.message.core.DataManager;
import main.java.com.ubo.tp.message.datamodel.User;

import javax.swing.*;
import java.awt.*;

public class LoginComponent extends JPanel {

    private DataManager dataManager;
    private ILoginObserver loginObserver;

    private JTextField tagField;
    private JPasswordField passwordField;
    private JLabel errorLabel;

    public LoginComponent(DataManager dataManager, ILoginObserver observer) {
        this.dataManager = dataManager;
        this.loginObserver = observer;
        this.setLayout(new GridBagLayout());
        this.setBackground(Color.WHITE);
        initUI();
    }

    private void initUI() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Titre
        JLabel title = new JLabel("Connexion", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(0, 102, 204));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        this.add(title, gbc);

        // UserTag
        gbc.gridy = 1; gbc.gridwidth = 1; gbc.gridx = 0;
        this.add(new JLabel("@UserTag :"), gbc);
        tagField = new JTextField(20);
        gbc.gridx = 1;
        this.add(tagField, gbc);

        // Mot de passe
        gbc.gridy = 2; gbc.gridx = 0;
        this.add(new JLabel("Mot de passe :"), gbc);
        passwordField = new JPasswordField(20);
        gbc.gridx = 1;
        this.add(passwordField, gbc);

        // Message d'erreur
        errorLabel = new JLabel("");
        errorLabel.setForeground(Color.RED);
        errorLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 2;
        this.add(errorLabel, gbc);

        // Bouton connexion
        JButton loginButton = new JButton("Se connecter");
        loginButton.setBackground(new Color(0, 102, 204));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 13));
        loginButton.setFocusPainted(false);
        loginButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginButton.addActionListener(e -> handleLogin());
        gbc.gridy = 4;
        this.add(loginButton, gbc);
    }

    private void handleLogin() {
        String tag = tagField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        // Validation champs vides
        if (tag.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Veuillez remplir tous les champs.");
            return;
        }

        // Recherche de l'utilisateur dans la base
        for (User user : dataManager.getUsers()) {
            if (user.getUserTag().equals(tag) 
                && user.getUserPassword().equals(password)) {
                // Connexion réussie
                user.setOnline(true);
                loginObserver.onLoginSuccess(user);
                return;
            }
        }

        errorLabel.setText("Tag ou mot de passe incorrect.");
    }
}