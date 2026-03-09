package main.java.com.ubo.tp.message.datamodel;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class Channel extends AbstractMessageAppObject implements IMessageRecipient {

    protected final User mCreator;
    protected final String mName;
    protected boolean mPrivate;
    protected final Set<User> mUsers = new HashSet<User>();

    // ---- Constructeurs inchangés ----

    public Channel(User creator, String name) {
        this(UUID.randomUUID(), creator, name);
    }

    public Channel(UUID channelUuid, User creator, String name) {
        super(channelUuid);
        mCreator = creator;
        mName = name;
    }

    public Channel(User creator, String name, List<User> users) {
        this(UUID.randomUUID(), creator, name, users);
    }

    public Channel(UUID messageUuid, User creator, String name, List<User> users) {
        this(messageUuid, creator, name);
        if (!users.isEmpty()) {
            mPrivate = true;
            mUsers.addAll(users);
        }
    }

    // ---- Getters inchangés ----

    public User getCreator() {
        return mCreator;
    }

    public String getName() {
        return mName;
    }

    public List<User> getUsers() {
        return new ArrayList<User>(mUsers);
    }

    public boolean isPrivate() {
        return mPrivate;
    }

    // ---- Méthodes ajoutées ----

    /**
     * Ajouter un utilisateur au canal.
     */
    public boolean addUser(User user) {
        if (user == null) return false;
        return mUsers.add(user);
    }

    /**
     * Supprimer un utilisateur du canal.
     */
    public boolean removeUser(User user) {
        if (user == null) return false;
        // Le créateur ne peut pas être supprimé
        if (user.equals(mCreator)) return false;
        return mUsers.remove(user);
    }

    /**
     * Vérifier si un utilisateur est membre du canal.
     */
    public boolean hasMember(User user) {
        return mUsers.contains(user);
    }

    /**
     * Vérifier si un utilisateur est le créateur du canal.
     */
    public boolean isCreator(User user) {
        return mCreator.equals(user);
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("[");
        sb.append(this.getClass().getName());
        sb.append("] : ");
        sb.append(this.getUuid());
        sb.append(" {");
        sb.append(this.getName());
        sb.append("}");
        return sb.toString();
    }
}