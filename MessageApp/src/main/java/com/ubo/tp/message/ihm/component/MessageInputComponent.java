package main.java.com.ubo.tp.message.ihm.component;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class MessageInputComponent extends JPanel {

    private JTextArea inputField;
    private JButton sendButton;

    public interface MessageSendListener {
        void onMessageSend(String text);
    }
    private MessageSendListener sendListener;

    public MessageInputComponent() {
        this.setLayout(new BorderLayout(5, 5));
        this.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        this.setBackground(Color.WHITE);
        initUI();
    }

    private void initUI() {
        inputField = new JTextArea(3, 40);
        inputField.setLineWrap(true);
        inputField.setWrapStyleWord(true);
        inputField.setFont(new Font("Arial", Font.PLAIN, 13));
        inputField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180)),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        // Envoi avec Ctrl+Entrée
        inputField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER && e.isControlDown()) {
                    sendMessage();
                }
            }
        });

        sendButton = new JButton("Envoyer ➤");
        sendButton.setBackground(new Color(0, 102, 204));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFont(new Font("Arial", Font.BOLD, 12));
        sendButton.setFocusPainted(false);
        sendButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        sendButton.addActionListener(e -> sendMessage());

        JLabel hint = new JLabel("Ctrl+Entrée pour envoyer");
        hint.setFont(new Font("Arial", Font.ITALIC, 10));
        hint.setForeground(Color.GRAY);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.setBackground(Color.WHITE);
        southPanel.add(hint, BorderLayout.WEST);
        southPanel.add(sendButton, BorderLayout.EAST);

        this.add(new JScrollPane(inputField), BorderLayout.CENTER);
        this.add(southPanel, BorderLayout.SOUTH);
    }

    private void sendMessage() {
        String text = inputField.getText().trim();
        if (!text.isEmpty() && sendListener != null) {
            sendListener.onMessageSend(text);
            inputField.setText("");
        }
    }

    public void setMessageSendListener(MessageSendListener listener) {
        this.sendListener = listener;
    }
}