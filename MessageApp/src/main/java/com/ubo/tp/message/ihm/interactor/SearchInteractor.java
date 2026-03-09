package main.java.com.ubo.tp.message.ihm.interactor;

import main.java.com.ubo.tp.message.core.DataManager;
import main.java.com.ubo.tp.message.datamodel.Channel;
import main.java.com.ubo.tp.message.datamodel.Message;
import main.java.com.ubo.tp.message.datamodel.User;

import java.util.HashSet;
import java.util.Set;

public class SearchInteractor {

    private DataManager dataManager;

    public SearchInteractor(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    /**
     * Rechercher des messages par mot clé
     */
    public Set<Message> searchMessages(String keyword) {
        Set<Message> results = new HashSet<>();
        for (Message m : dataManager.getMessages()) {
            if (m.getText().toLowerCase()
                    .contains(keyword.toLowerCase())) {
                results.add(m);
            }
        }
        return results;
    }

    /**
     * Rechercher des utilisateurs par tag ou nom
     */
    public Set<User> searchUsers(String keyword) {
        Set<User> results = new HashSet<>();
        for (User u : dataManager.getUsers()) {
            if (u.getUserTag().toLowerCase().contains(keyword.toLowerCase())
                || u.getName().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(u);
            }
        }
        return results;
    }

    /**
     * Rechercher des canaux par nom
     */
    public Set<Channel> searchChannels(String keyword) {
        Set<Channel> results = new HashSet<>();
        for (Channel c : dataManager.getChannels()) {
            if (c.getName().toLowerCase()
                    .contains(keyword.toLowerCase())) {
                results.add(c);
            }
        }
        return results;
    }
}