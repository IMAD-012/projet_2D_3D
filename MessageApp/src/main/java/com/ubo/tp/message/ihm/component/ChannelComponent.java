package main.java.com.ubo.tp.message.ihm.component;

import main.java.com.ubo.tp.message.datamodel.Channel;
import javax.swing.*;
import java.awt.*;

public class ChannelComponent extends JPanel {

    private Channel channel;
    private boolean isSelected = false;

    public ChannelComponent(Channel channel) {
        this.channel = channel;
        this.setLayout(new FlowLayout(FlowLayout.LEFT));
        this.setBackground(Color.WHITE);
        this.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        this.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
        initUI();
    }

    private void initUI() {
        JLabel iconLabel = new JLabel("#");
        iconLabel.setFont(new Font("Arial", Font.BOLD, 18));
        iconLabel.setForeground(new Color(0, 153, 102));

        JLabel nameLabel = new JLabel(channel.getName());
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 13));

        this.add(iconLabel);
        this.add(nameLabel);
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
        this.setBackground(selected ? new Color(220, 255, 235) : Color.WHITE);
        this.repaint();
    }

    public Channel getChannel() { return channel; }
}