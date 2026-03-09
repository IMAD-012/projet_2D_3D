package main.java.com.ubo.tp.message.ihm.interactor;

import main.java.com.ubo.tp.message.core.DataManager;
import main.java.com.ubo.tp.message.datamodel.Message;
import main.java.com.ubo.tp.message.datamodel.User;
import main.java.com.ubo.tp.message.ihm.component.MessageInputComponent;

import java.util.UUID;

public class SendMessageInteractor implements MessageInputComponent.MessageSendListener {

    private DataManager dataManager;
    private User connectedUser;

    public SendMessageInteractor(DataManager dataManager, User connectedUser) {
        this.dataManager = dataManager;
        this.connectedUser = connectedUser;
    }

    @Override
    public void onMessageSend(String text) {
        // Constructeur correct : Message(User sender, UUID recipient, String text)
        // UUID.randomUUID() = message broadcast sans destinataire précis
        Message message = new Message(connectedUser, UUID.randomUUID(), text);

        // Méthode correcte dans DataManager
        this.dataManager.sendMessage(message);
    }
}