package main.java.com.ubo.tp.message.ihm;

import main.java.com.ubo.tp.message.core.DataManager;
import main.java.com.ubo.tp.message.datamodel.User;
import main.java.com.ubo.tp.message.ihm.component.*;
import main.java.com.ubo.tp.message.ihm.interactor.SearchInteractor;
import main.java.com.ubo.tp.message.ihm.interactor.SendMessageInteractor;

import javax.swing.*;
import javax.swing.filechooser.FileSystemView;
import java.awt.*;
import java.io.File;

public class MessageAppMainView extends JFrame {

    private MessageListComponent messageListComponent;
    private UserListComponent userListComponent;
    private ChannelListComponent channelListComponent;
    private MessageInputComponent messageInputComponent;

    private DataManager dataManager;
    private User connectedUser;

    public MessageAppMainView(DataManager dataManager, User connectedUser) {
        this.dataManager = dataManager;
        this.connectedUser = connectedUser;
        applyLookAndFeel();
        initUI();
        registerObservers();
        registerInteractors();
    }

    /**
     * 7 — Look & Feel
     */
    private void applyLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Erreur Look&Feel : " + e.getMessage());
        }
    }

    private void initUI() {
        this.setTitle("MessageApp");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1000, 700);
        this.setMinimumSize(new Dimension(800, 500));
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());

        // 2 — Logo + Titre
        setAppIcon();

        // 3 — Barre de menu
        this.setJMenuBar(createMenuBar());

        // Barre de titre
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.setBackground(new Color(0, 102, 204));
        topBar.setPreferredSize(new Dimension(0, 45));
        JLabel appTitle = new JLabel("  💬 MessageApp  —  connecté en tant que @"
                + connectedUser.getUserTag());
        appTitle.setFont(new Font("Arial", Font.BOLD, 14));
        appTitle.setForeground(Color.WHITE);
        topBar.add(appTitle);
        this.add(topBar, BorderLayout.NORTH);

        
     // Barre de recherche
        JPanel searchPanel = new JPanel(new BorderLayout(5, 0));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        searchPanel.setBackground(new Color(240, 240, 240));

        JTextField searchField = new JTextField();
        searchField.setFont(new Font("Arial", Font.PLAIN, 13));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180)),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));

        JButton searchButton = new JButton("🔍 Rechercher");
        searchButton.setFocusPainted(false);
        searchButton.addActionListener(e -> {
            String keyword = searchField.getText().trim();
            if (!keyword.isEmpty()) {
                SearchInteractor searchInteractor = 
                    new SearchInteractor(dataManager);
                // Afficher les résultats dans la liste
                messageListComponent.clearMessages();
                searchInteractor.searchMessages(keyword)
                    .forEach(m -> messageListComponent.notifyMessageAdded(m));
            }
        });

        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);

        // Ajouter au topBar ou sous le topBar
        this.add(searchPanel, BorderLayout.AFTER_LAST_LINE); 
        // ou topBar.add(searchPanel)
        
        // Panneau gauche
        JPanel leftPanel = new JPanel(new GridLayout(2, 1));
        leftPanel.setPreferredSize(new Dimension(220, 0));
        leftPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.LIGHT_GRAY));
        channelListComponent = new ChannelListComponent();
        userListComponent = new UserListComponent();
        leftPanel.add(channelListComponent);
        leftPanel.add(userListComponent);
        this.add(leftPanel, BorderLayout.WEST);

        // Panneau central
        JPanel centerPanel = new JPanel(new BorderLayout());
        messageListComponent = new MessageListComponent();
        messageInputComponent = new MessageInputComponent();
        centerPanel.add(messageListComponent, BorderLayout.CENTER);
        centerPanel.add(messageInputComponent, BorderLayout.SOUTH);
        this.add(centerPanel, BorderLayout.CENTER);
    }

    /**
     * 2 — Icône de l'application
     */
    private void setAppIcon() {
        try {
            ImageIcon icon = new ImageIcon(
                getClass().getResource("/main/resources/images/logo.png"));
            this.setIconImage(icon.getImage());
        } catch (Exception e) {
            System.err.println("Logo non trouvé : " + e.getMessage());
        }
    }

    /**
     * 3 — Barre de menu avec icônes
     */
    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // Menu Application
        JMenu appMenu = new JMenu("Application");
        appMenu.setFont(new Font("Arial", Font.PLAIN, 13));

        // 6 — Entrée : Choisir répertoire d'échange
        JMenuItem dirItem = new JMenuItem("📁 Répertoire d'échange");
        dirItem.setFont(new Font("Arial", Font.PLAIN, 12));
        dirItem.addActionListener(e -> chooseExchangeDirectory());
        appMenu.add(dirItem);

        appMenu.addSeparator();

        // Entrée : Quitter
        JMenuItem quitItem = new JMenuItem("🚪 Quitter");
        quitItem.setFont(new Font("Arial", Font.PLAIN, 12));
        quitItem.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Voulez-vous vraiment quitter ?",
                "Quitter",
                JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        appMenu.add(quitItem);

        // Menu Aide
        JMenu helpMenu = new JMenu("Aide");
        helpMenu.setFont(new Font("Arial", Font.PLAIN, 13));

        // Entrée : A propos
        JMenuItem aboutItem = new JMenuItem("ℹ️ A propos");
        aboutItem.setFont(new Font("Arial", Font.PLAIN, 12));
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);

        menuBar.add(appMenu);
        menuBar.add(helpMenu);

        return menuBar;
    }

    /**
     * 5 — Boite de dialogue A propos
     */
    private void showAboutDialog() {
        JDialog aboutDialog = new JDialog(this, "A propos", true);
        aboutDialog.setSize(350, 300);
        aboutDialog.setLocationRelativeTo(this);
        aboutDialog.setLayout(new BorderLayout());
        aboutDialog.setResizable(false);

        // Logo
        JLabel logoLabel = new JLabel();
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        try {
            ImageIcon icon = new ImageIcon(
                getClass().getResource("/main/resources/images/logo.png"));
            Image scaled = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
            logoLabel.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            logoLabel.setText("💬");
            logoLabel.setFont(new Font("Arial", Font.PLAIN, 50));
        }

        // Texte infos
        JPanel infoPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        infoPanel.setBackground(Color.WHITE);

        JLabel nameLabel = new JLabel("MessageApp", SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        nameLabel.setForeground(new Color(0, 102, 204));

        JLabel versionLabel = new JLabel("Version 1.0", SwingConstants.CENTER);
        versionLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel authorLabel = new JLabel("Développé par : Votre Nom", SwingConstants.CENTER);
        authorLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel descLabel = new JLabel("Application de messagerie en temps réel",
            SwingConstants.CENTER);
        descLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        descLabel.setForeground(Color.GRAY);

        infoPanel.add(nameLabel);
        infoPanel.add(versionLabel);
        infoPanel.add(authorLabel);
        infoPanel.add(descLabel);

        // Bouton fermer
        JButton closeButton = new JButton("Fermer");
        closeButton.setBackground(new Color(0, 102, 204));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);
        closeButton.addActionListener(e -> aboutDialog.dispose());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(closeButton);

        aboutDialog.add(logoLabel, BorderLayout.NORTH);
        aboutDialog.add(infoPanel, BorderLayout.CENTER);
        aboutDialog.add(buttonPanel, BorderLayout.SOUTH);
        aboutDialog.getContentPane().setBackground(Color.WHITE);

        aboutDialog.setVisible(true);
    }

    /**
     * 6 — Sélecteur de répertoire d'échange
     */
    private void chooseExchangeDirectory() {
        JFileChooser fileChooser = new JFileChooser(
            FileSystemView.getFileSystemView().getHomeDirectory());
        fileChooser.setDialogTitle("Choisir le répertoire d'échange");
        fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        fileChooser.setAcceptAllFileFilterUsed(false);

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedDir = fileChooser.getSelectedFile();
            dataManager.setExchangeDirectory(selectedDir.getAbsolutePath());
            JOptionPane.showMessageDialog(
                this,
                "Répertoire configuré :\n" + selectedDir.getAbsolutePath(),
                "Répertoire d'échange",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void registerObservers() {
        dataManager.addObserver(messageListComponent);
        dataManager.addObserver(userListComponent);
        dataManager.addObserver(channelListComponent);
    }

    private void registerInteractors() {
        SendMessageInteractor sendInteractor =
            new SendMessageInteractor(dataManager, connectedUser);
        messageInputComponent.setMessageSendListener(sendInteractor);

        channelListComponent.setChannelSelectionListener(channel -> {
            messageListComponent.clearMessages();
            dataManager.getMessages().stream()
                .filter(m -> m.getRecipient().equals(channel.getUuid()))
                .forEach(m -> messageListComponent.notifyMessageAdded(m));
        });

        userListComponent.setUserSelectionListener(user -> {
            messageListComponent.clearMessages();
            dataManager.getMessagesFrom(user)
                .forEach(m -> messageListComponent.notifyMessageAdded(m));
        });
    }

    public void showView() {
        this.setVisible(true);
    }
}