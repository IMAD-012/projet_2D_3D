package main.java.com.ubo.tp.message.core.database;

import main.java.com.ubo.tp.message.datamodel.Channel;
import main.java.com.ubo.tp.message.datamodel.Message;
import main.java.com.ubo.tp.message.datamodel.User;

/**
 * Observateur qui affiche les modifications de la base de données dans la console.
 */
public class ConsoleObserver implements IDatabaseObserver {
    
    @Override
    public void notifyMessageAdded(Message message) {
        System.out.println("[MESSAGE AJOUTÉ] " + message);
    }
    
    @Override
    public void notifyMessageDeleted(Message message) {
        System.out.println("[MESSAGE SUPPRIMÉ] " + message);
    }
    
    @Override
    public void notifyMessageModified(Message message) {
        System.out.println("[MESSAGE MODIFIÉ] " + message);
    }
    
    @Override
    public void notifyUserAdded(User user) {
        System.out.println("[UTILISATEUR AJOUTÉ] " + user);
    }
    
    @Override
    public void notifyUserDeleted(User user) {
        System.out.println("[UTILISATEUR SUPPRIMÉ] " + user);
    }
    
    @Override
    public void notifyUserModified(User user) {
        System.out.println("[UTILISATEUR MODIFIÉ] " + user);
    }
    
    @Override
    public void notifyChannelAdded(Channel channel) {
        System.out.println("[CANAL AJOUTÉ] " + channel);
    }
    
    @Override
    public void notifyChannelDeleted(Channel channel) {
        System.out.println("[CANAL SUPPRIMÉ] " + channel);
    }
    
    @Override
    public void notifyChannelModified(Channel channel) {
        System.out.println("[CANAL MODIFIÉ] " + channel);
    }
}