package main.java.com.ubo.tp.message.ihm.interactor;

import main.java.com.ubo.tp.message.core.DataManager;
import main.java.com.ubo.tp.message.datamodel.Channel;
import main.java.com.ubo.tp.message.datamodel.User;

public class ChannelInteractor {

    private DataManager dataManager;
    private User connectedUser;

    public ChannelInteractor(DataManager dataManager, User connectedUser) {
        this.dataManager = dataManager;
        this.connectedUser = connectedUser;
    }

    /**
     * Créer un canal
     */
    public Channel createChannel(String channelName) {
        // Vérifier si le canal existe déjà
        for (Channel c : dataManager.getChannels()) {
            if (c.getName().equalsIgnoreCase(channelName)) {
                return null; // Canal déjà existant
            }
        }
        Channel newChannel = new Channel(connectedUser, channelName);        dataManager.sendChannel(newChannel);
        return newChannel;
    }

    /**
     * Supprimer un canal
     */
    public boolean deleteChannel(Channel channel) {
        // Seul le créateur peut supprimer
        if (channel.getCreator().equals(connectedUser)) {
            // ⚠️ Adaptez selon votre DataManager
            // dataManager.deleteChannel(channel);
            return true;
        }
        return false;
    }
}