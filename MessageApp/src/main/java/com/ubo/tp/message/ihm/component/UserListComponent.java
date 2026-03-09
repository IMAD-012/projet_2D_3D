package main.java.com.ubo.tp.message.ihm.component;

import main.java.com.ubo.tp.message.core.database.IDatabaseObserver;
import main.java.com.ubo.tp.message.core.database.IObjectObserver;
import main.java.com.ubo.tp.message.datamodel.Channel;
import main.java.com.ubo.tp.message.datamodel.Message;
import main.java.com.ubo.tp.message.datamodel.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class UserListComponent extends JPanel implements IDatabaseObserver {

    private JPanel usersContainer;
    private List<UserComponent> userComponents;
    private UserComponent selectedUser;

    // Callback pour notifier la vue principale
    public interface UserSelectionListener {
        void onUserSelected(User user);
    }
    private UserSelectionListener selectionListener;

    public UserListComponent() {
        this.userComponents = new ArrayList<>();
        this.setLayout(new BorderLayout());
        initUI();
    }

    private void initUI() {
        // Titre
        JLabel title = new JLabel("  👥 Utilisateurs");
        title.setFont(new Font("Arial", Font.BOLD, 13));
        title.setPreferredSize(new Dimension(0, 35));
        title.setBackground(new Color(240, 240, 240));
        title.setOpaque(true);

        usersContainer = new JPanel();
        usersContainer.setLayout(new BoxLayout(usersContainer, BoxLayout.Y_AXIS));
        usersContainer.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(usersContainer);
        scrollPane.setBorder(null);

        this.add(title, BorderLayout.NORTH);
        this.add(scrollPane, BorderLayout.CENTER);
    }

    private void addUserToUI(User user) {
        UserComponent comp = new UserComponent(user);
        comp.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));

        comp.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Désélectionner l'ancien
                if (selectedUser != null) selectedUser.setSelected(false);
                comp.setSelected(true);
                selectedUser = comp;
                if (selectionListener != null) selectionListener.onUserSelected(user);
            }
        });

        userComponents.add(comp);
        usersContainer.add(comp);
        usersContainer.revalidate();
    }

    public void setUserSelectionListener(UserSelectionListener listener) {
        this.selectionListener = listener;
    }

    // ---- IObjectObserver ----

    @Override
    public void notifyUserAdded(User addedUser) {
        addUserToUI(addedUser);
    }

    @Override
    public void notifyUserDeleted(User deletedUser) {
        userComponents.removeIf(c -> c.getUser().equals(deletedUser));
        usersContainer.removeAll();
        userComponents.forEach(c -> usersContainer.add(c));
        usersContainer.revalidate();
        usersContainer.repaint();
    }

    @Override public void notifyUserModified(User u) {
        notifyUserDeleted(u);
        notifyUserAdded(u);
    }

    @Override public void notifyMessageAdded(Message m) {}
    @Override public void notifyMessageDeleted(Message m) {}
    @Override public void notifyMessageModified(Message m) {}
    @Override public void notifyChannelAdded(Channel c) {}
    @Override public void notifyChannelDeleted(Channel c) {}
    @Override public void notifyChannelModified(Channel c) {}
}