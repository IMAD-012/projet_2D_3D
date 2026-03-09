package main.java.com.ubo.tp.message.ihm.interactor;

import main.java.com.ubo.tp.message.core.DataManager;
import main.java.com.ubo.tp.message.datamodel.Channel;
import main.java.com.ubo.tp.message.datamodel.User;

public class ChannelMemberInteractor {

    private DataManager dataManager;

    public ChannelMemberInteractor(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    /**
     * Ajouter un utilisateur à un canal
     */
    public void addMember(Channel channel, User user) {
        channel.addUser(user);
        dataManager.sendChannel(channel);
    }

    /**
     * Supprimer un utilisateur d'un canal
     */
    public void removeMember(Channel channel, User user) {
        channel.removeUser(user);
        dataManager.sendChannel(channel);
    }
}