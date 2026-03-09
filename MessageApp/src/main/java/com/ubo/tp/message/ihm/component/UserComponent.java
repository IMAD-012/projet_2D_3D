package main.java.com.ubo.tp.message.ihm.component;

import main.java.com.ubo.tp.message.datamodel.User;
import javax.swing.*;
import java.awt.*;

public class UserComponent extends JPanel {

    private User user;
    private boolean isSelected = false;

    public UserComponent(User user) {
        this.user = user;
        this.setLayout(new FlowLayout(FlowLayout.LEFT));
        this.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        this.setBackground(Color.WHITE);
        this.setBorder(BorderFactory.createEmptyBorder(3, 5, 3, 5));
        initUI();
    }

    private void initUI() {
        // Avatar (cercle coloré avec initiale si pas d'image)
        JLabel avatarLabel = new JLabel();
        
        
        avatarLabel.setPreferredSize(new Dimension(36, 36));
        avatarLabel.setHorizontalAlignment(SwingConstants.CENTER);
        avatarLabel.setOpaque(true);
        avatarLabel.setBackground(new Color(0, 102, 204));
        avatarLabel.setForeground(Color.WHITE);
        avatarLabel.setFont(new Font("Arial", Font.BOLD, 16));
        String initiale = user.getName() != null && !user.getName().isEmpty()
            ? String.valueOf(user.getName().charAt(0)).toUpperCase() : "?";
        avatarLabel.setText(initiale);

     // Ajouter dans initUI() après avatarLabel
        JLabel onlineIndicator = new JLabel();
        onlineIndicator.setPreferredSize(new Dimension(10, 10));
        onlineIndicator.setOpaque(true);
        // Vert si connecté, gris sinon
        onlineIndicator.setBackground(user.isOnline() 
            ? new Color(0, 200, 0)   // 🟢 En ligne
            : new Color(180, 180, 180) // ⚫ Hors ligne
        );
        // Cercle arrondi
        onlineIndicator.setBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1));

        this.add(onlineIndicator);
        
        // Infos texte
        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        infoPanel.setBackground(Color.WHITE);

        JLabel nameLabel = new JLabel(user.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 12));

        JLabel tagLabel = new JLabel("@" + user.getUserTag());
        tagLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        tagLabel.setForeground(Color.GRAY);

        infoPanel.add(nameLabel);
        infoPanel.add(tagLabel);

        this.add(avatarLabel);
        this.add(infoPanel);
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
        this.setBackground(selected ? new Color(220, 235, 255) : Color.WHITE);
        this.repaint();
    }

    public User getUser() { return user; }
}