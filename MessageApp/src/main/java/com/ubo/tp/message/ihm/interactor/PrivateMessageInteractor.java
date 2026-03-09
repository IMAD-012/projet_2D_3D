package main.java.com.ubo.tp.message.ihm.interactor;

import main.java.com.ubo.tp.message.core.DataManager;
import main.java.com.ubo.tp.message.datamodel.Message;
import main.java.com.ubo.tp.message.datamodel.User;

public class PrivateMessageInteractor {

    private DataManager dataManager;
    private User connectedUser;

    public PrivateMessageInteractor(DataManager dataManager, User connectedUser) {
        this.dataManager = dataManager;
        this.connectedUser = connectedUser;
    }

    /**
     * Envoyer un message privé à un utilisateur
     */
    public void sendPrivateMessage(String text, User recipient) {
        // UUID du destinataire comme recipient
        Message message = new Message(connectedUser, recipient.getUuid(), text);
        dataManager.sendMessage(message);
    }
}