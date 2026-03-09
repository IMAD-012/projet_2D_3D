package main.java.com.ubo.tp.message.ihm.component;

import javax.swing.*;
import java.awt.*;

public class NotificationComponent extends JLabel {

    private int count = 0;

    public NotificationComponent() {
        this.setOpaque(true);
        this.setBackground(Color.RED);
        this.setForeground(Color.WHITE);
        this.setFont(new Font("Arial", Font.BOLD, 10));
        this.setHorizontalAlignment(SwingConstants.CENTER);
        this.setPreferredSize(new Dimension(18, 18));
        this.setVisible(false);
    }

    /**
     * Incrémenter le compteur de notifications
     */
    public void increment() {
        count++;
        this.setText(String.valueOf(count));
        this.setVisible(true);
    }

    /**
     * Réinitialiser les notifications
     */
    public void reset() {
        count = 0;
        this.setVisible(false);
    }

    public int getCount() { return count; }
}