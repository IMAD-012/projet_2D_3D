package main.java.com.ubo.tp.message.ihm.login;

import main.java.com.ubo.tp.message.core.DataManager;
import main.java.com.ubo.tp.message.datamodel.User;
import main.java.com.ubo.tp.message.ihm.MessageAppMainView;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame implements ILoginObserver {

    private DataManager dataManager;

    public LoginView(DataManager dataManager) {
        this.dataManager = dataManager;
        initUI();
    }

    private void initUI() {
        this.setTitle("MessageApp — Login");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(450, 400);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setLayout(new BorderLayout());

        // Logo / Header
        JLabel header = new JLabel("💬 MessageApp", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        header.setForeground(Color.WHITE);
        header.setBackground(new Color(0, 102, 204));
        header.setOpaque(true);
        header.setPreferredSize(new Dimension(0, 55));
        this.add(header, BorderLayout.NORTH);

        // Onglets Connexion / Inscription
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.PLAIN, 13));
        tabbedPane.addTab("🔑 Connexion", 
            new LoginComponent(dataManager, this));
        tabbedPane.addTab("📝 Créer un compte", 
            new RegisterComponent(dataManager, this));

        this.add(tabbedPane, BorderLayout.CENTER);
    }

    @Override
    public void onLoginSuccess(User connectedUser) {
        // Fermer le login et ouvrir la vue principale
        this.dispose();
        MessageAppMainView mainView = 
            new MessageAppMainView(dataManager, connectedUser);
        mainView.showView();
    }

    @Override
    public void onRegisterSuccess(User newUser) {
        // Compte créé → connexion automatique
        JOptionPane.showMessageDialog(this,
            "Compte créé avec succès ! Bienvenue @" + newUser.getUserTag(),
            "Succès", JOptionPane.INFORMATION_MESSAGE);
        this.dispose();
        MessageAppMainView mainView = 
            new MessageAppMainView(dataManager, newUser);
        mainView.showView();
    }

    public void showLogin() {
        this.setVisible(true);
    }
}