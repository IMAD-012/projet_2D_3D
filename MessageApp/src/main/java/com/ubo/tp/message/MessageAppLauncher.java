package main.java.com.ubo.tp.message;

import main.java.com.ubo.tp.message.core.DataManager;
import main.java.com.ubo.tp.message.core.database.ConsoleObserver;
import main.java.com.ubo.tp.message.core.database.Database;
import main.java.com.ubo.tp.message.core.database.EntityManager;
import main.java.com.ubo.tp.message.ihm.login.LoginView;

import javax.swing.*;
import java.io.File;

public class MessageAppLauncher {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            // 1 — Créer la base de données
            Database database = new Database();

            // 2 — Créer l'EntityManager
            EntityManager entityManager = new EntityManager(database);

            // 3 — Créer le DataManager
            DataManager dataManager = new DataManager(database, entityManager);

            // 4 — Créer le répertoire d'échange s'il n'existe pas
            String exchangePath = "C:/tmp/MessageApp";
            File exchangeDir = new File(exchangePath);
            if (!exchangeDir.exists()) {
                exchangeDir.mkdirs();
                System.out.println("Répertoire créé : " + exchangePath);
            }

            // 5 — Configurer le répertoire d'échange
            dataManager.setExchangeDirectory(exchangePath);
            dataManager.addObserver(new ConsoleObserver());

            // 6 — Lancer le login
            LoginView loginView = new LoginView(dataManager);
            loginView.showLogin();
        });
    }
}