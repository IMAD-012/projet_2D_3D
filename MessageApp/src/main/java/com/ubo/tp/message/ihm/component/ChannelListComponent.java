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

public class ChannelListComponent extends JPanel implements IDatabaseObserver {

    private JPanel channelsContainer;
    private List<ChannelComponent> channelComponents;
    private ChannelComponent selectedChannel;

    public interface ChannelSelectionListener {
        void onChannelSelected(Channel channel);
    }
    private ChannelSelectionListener selectionListener;

    public ChannelListComponent() {
        this.channelComponents = new ArrayList<>();
        this.setLayout(new BorderLayout());
        initUI();
    }

    private void initUI() {
        JLabel title = new JLabel("  📢 Canaux");
        title.setFont(new Font("Arial", Font.BOLD, 13));
        title.setPreferredSize(new Dimension(0, 35));
        title.setBackground(new Color(240, 240, 240));
        title.setOpaque(true);

        channelsContainer = new JPanel();
        channelsContainer.setLayout(new BoxLayout(channelsContainer, BoxLayout.Y_AXIS));
        channelsContainer.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(channelsContainer);
        scrollPane.setBorder(null);

        this.add(title, BorderLayout.NORTH);
        this.add(scrollPane, BorderLayout.CENTER);
    }

    private void addChannelToUI(Channel channel) {
        ChannelComponent comp = new ChannelComponent(channel);
        comp.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        comp.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (selectedChannel != null) selectedChannel.setSelected(false);
                comp.setSelected(true);
                selectedChannel = comp;
                if (selectionListener != null) selectionListener.onChannelSelected(channel);
            }
        });

        channelComponents.add(comp);
        channelsContainer.add(comp);
        channelsContainer.revalidate();
    }

    public void setChannelSelectionListener(ChannelSelectionListener listener) {
        this.selectionListener = listener;
    }

    // ---- IObjectObserver ----

    @Override public void notifyChannelAdded(Channel c) { addChannelToUI(c); }

    @Override
    public void notifyChannelDeleted(Channel c) {
        channelComponents.removeIf(comp -> comp.getChannel().equals(c));
        channelsContainer.removeAll();
        channelComponents.forEach(comp -> channelsContainer.add(comp));
        channelsContainer.revalidate();
        channelsContainer.repaint();
    }

    @Override public void notifyChannelModified(Channel c) {
        notifyChannelDeleted(c); notifyChannelAdded(c);
    }

    @Override public void notifyMessageAdded(Message m) {}
    @Override public void notifyMessageDeleted(Message m) {}
    @Override public void notifyMessageModified(Message m) {}
    @Override public void notifyUserAdded(User u) {}
    @Override public void notifyUserDeleted(User u) {}
    @Override public void notifyUserModified(User u) {}
}