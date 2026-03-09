package main.java.com.ubo.tp.message.ihm.component;

import main.java.com.ubo.tp.message.datamodel.Message;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;

public class MessageComponent extends JPanel {

    private Message message;

    public MessageComponent(Message message) {
        this.message = message;
        this.setLayout(new BorderLayout());
        this.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        this.setBackground(Color.WHITE);
        initUI();
    }

    private void initUI() {
        // En-tête : avatar + nom + date
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(Color.WHITE);

        JLabel senderLabel = new JLabel("@" + message.getSender().getUserTag());
        senderLabel.setFont(new Font("Arial", Font.BOLD, 13));
        senderLabel.setForeground(new Color(0, 102, 204));

        String dateStr = new SimpleDateFormat("dd/MM/yyyy HH:mm")
            .format(message.getEmissionDate());
        JLabel dateLabel = new JLabel("  " + dateStr);
        dateLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        dateLabel.setForeground(Color.GRAY);

        headerPanel.add(senderLabel);
        headerPanel.add(dateLabel);

        // Corps : texte du message
        JTextArea textArea = new JTextArea(message.getText());
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBackground(new Color(245, 245, 245));
        textArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        textArea.setFont(new Font("Arial", Font.PLAIN, 13));

        this.add(headerPanel, BorderLayout.NORTH);
        this.add(textArea, BorderLayout.CENTER);
        this.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
    }
}