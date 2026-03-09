package main.java.com.ubo.tp.message.ihm.dialog;

import main.java.com.ubo.tp.message.datamodel.Channel;
import main.java.com.ubo.tp.message.ihm.interactor.ChannelInteractor;

import javax.swing.*;
import java.awt.*;

public class CreateChannelDialog extends JDialog {

    private JTextField channelNameField;
    private ChannelInteractor channelInteractor;

    public CreateChannelDialog(JFrame parent, ChannelInteractor interactor) {
        super(parent, "Créer un canal", true);
        this.channelInteractor = interactor;
        initUI();
    }

    private void initUI() {
        this.setSize(350, 180);
        this.setLocationRelativeTo(getParent());
        this.setLayout(new BorderLayout(10, 10));
        this.setResizable(false);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Nom du canal :"), gbc);

        channelNameField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(channelNameField, gbc);

        // Boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelButton = new JButton("Annuler");
        cancelButton.addActionListener(e -> dispose());

        JButton createButton = new JButton("Créer");
        createButton.setBackground(new Color(0, 102, 204));
        createButton.setForeground(Color.WHITE);
        createButton.setFocusPainted(false);
        createButton.addActionListener(e -> {
            String name = channelNameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Veuillez entrer un nom de canal.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Channel channel = channelInteractor.createChannel(name);
            if (channel == null) {
                JOptionPane.showMessageDialog(this,
                    "Ce canal existe déjà.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Canal #" + name + " créé !",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            }
        });

        buttonPanel.add(cancelButton);
        buttonPanel.add(createButton);

        this.add(formPanel, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.SOUTH);
    }
}