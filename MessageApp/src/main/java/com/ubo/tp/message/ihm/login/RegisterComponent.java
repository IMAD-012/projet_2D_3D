package main.java.com.ubo.tp.message.ihm.login;

import main.java.com.ubo.tp.message.core.DataManager;
import main.java.com.ubo.tp.message.datamodel.User;

import javax.swing.*;
import java.awt.*;

public class RegisterComponent extends JPanel {

    private DataManager dataManager;
    private ILoginObserver loginObserver;

    private JTextField nameField;
    private JTextField tagField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JLabel errorLabel;

    public RegisterComponent(DataManager dataManager, ILoginObserver observer) {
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
        JLabel title = new JLabel("Créer un compte", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(0, 153, 102));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        this.add(title, gbc);

        // Nom
        gbc.gridy = 1; gbc.gridwidth = 1; gbc.gridx = 0;
        this.add(new JLabel("Nom :"), gbc);
        nameField = new JTextField(20);
        gbc.gridx = 1;
        this.add(nameField, gbc);

        // UserTag
        gbc.gridy = 2; gbc.gridx = 0;
        this.add(new JLabel("@UserTag :"), gbc);
        tagField = new JTextField(20);
        gbc.gridx = 1;
        this.add(tagField, gbc);

        // Mot de passe
        gbc.gridy = 3; gbc.gridx = 0;
        this.add(new JLabel("Mot de passe :"), gbc);
        passwordField = new JPasswordField(20);
        gbc.gridx = 1;
        this.add(passwordField, gbc);

        // Confirmation
        gbc.gridy = 4; gbc.gridx = 0;
        this.add(new JLabel("Confirmer :"), gbc);
        confirmPasswordField = new JPasswordField(20);
        gbc.gridx = 1;
        this.add(confirmPasswordField, gbc);

        // Message erreur/succès
        errorLabel = new JLabel("");
        errorLabel.setForeground(Color.RED);
        errorLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        gbc.gridy = 5; gbc.gridx = 0; gbc.gridwidth = 2;
        this.add(errorLabel, gbc);

        // Bouton créer
        JButton registerButton = new JButton("Créer le compte");
        registerButton.setBackground(new Color(0, 153, 102));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Arial", Font.BOLD, 13));
        registerButton.setFocusPainted(false);
        registerButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        registerButton.addActionListener(e -> handleRegister());
        gbc.gridy = 6;
        this.add(registerButton, gbc);
    }

    private void handleRegister() {
        String name = nameField.getText().trim();
        String tag = tagField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String confirm = new String(confirmPasswordField.getPassword()).trim();

        // Validations
        if (name.isEmpty() || tag.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Veuillez remplir tous les champs.");
            return;
        }
        if (!password.equals(confirm)) {
            errorLabel.setText("Les mots de passe ne correspondent pas.");
            return;
        }
        // Vérifier si le tag existe déjà
        for (User user : dataManager.getUsers()) {
            if (user.getUserTag().equals(tag)) {
                errorLabel.setText("Ce @tag est déjà utilisé.");
                return;
            }
        }

        // Créer et enregistrer l'utilisateur
        User newUser = new User(tag, password, name);
        newUser.setOnline(true);
        dataManager.sendUser(newUser);
        loginObserver.onRegisterSuccess(newUser);
    }
}