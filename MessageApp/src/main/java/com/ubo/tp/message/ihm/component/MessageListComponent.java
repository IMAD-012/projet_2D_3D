package main.java.com.ubo.tp.message.ihm.component;

import main.java.com.ubo.tp.message.core.database.IDatabaseObserver;
import main.java.com.ubo.tp.message.core.database.IObjectObserver;
import main.java.com.ubo.tp.message.datamodel.Channel;
import main.java.com.ubo.tp.message.datamodel.Message;
import main.java.com.ubo.tp.message.datamodel.User;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MessageListComponent extends JPanel implements IDatabaseObserver  {

    private JPanel messagesContainer;
    private JScrollPane scrollPane;
    private List<Message> messages;

    public MessageListComponent() {
        this.messages = new ArrayList<>();
        this.setLayout(new BorderLayout());
        initUI();
    }

    private void initUI() {
        messagesContainer = new JPanel();
        messagesContainer.setLayout(new BoxLayout(messagesContainer, BoxLayout.Y_AXIS));
        messagesContainer.setBackground(Color.WHITE);

        scrollPane = new JScrollPane(messagesContainer);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(null);

        this.add(scrollPane, BorderLayout.CENTER);
    }

    private void addMessageToUI(Message message) {
        MessageComponent comp = new MessageComponent(message);
        comp.setMaximumSize(new Dimension(Integer.MAX_VALUE, comp.getPreferredSize().height));
        messagesContainer.add(comp);
        messagesContainer.revalidate();
        // Auto-scroll vers le bas
        SwingUtilities.invokeLater(() -> {
            JScrollBar bar = scrollPane.getVerticalScrollBar();
            bar.setValue(bar.getMaximum());
        });
    }

    public void clearMessages() {
        messages.clear();
        messagesContainer.removeAll();
        messagesContainer.revalidate();
        messagesContainer.repaint();
    }

    // ---- IObjectObserver ----

    @Override
    public void notifyMessageAdded(Message addedMessage) {
        messages.add(addedMessage);
        addMessageToUI(addedMessage);
    }

    @Override
    public void notifyMessageDeleted(Message deletedMessage) {
        messages.remove(deletedMessage);
        // Reconstruire la liste
        messagesContainer.removeAll();
        for (Message m : messages) addMessageToUI(m);
        messagesContainer.repaint();
    }

    @Override
    public void notifyMessageModified(Message modifiedMessage) {
        notifyMessageDeleted(modifiedMessage);
        notifyMessageAdded(modifiedMessage);
    }

    // Méthodes non utilisées ici → implémentation vide
    @Override public void notifyUserAdded(User u) {}
    @Override public void notifyUserDeleted(User u) {}
    @Override public void notifyUserModified(User u) {}
    @Override public void notifyChannelAdded(Channel c) {}
    @Override public void notifyChannelDeleted(Channel c) {}
    @Override public void notifyChannelModified(Channel c) {}
}