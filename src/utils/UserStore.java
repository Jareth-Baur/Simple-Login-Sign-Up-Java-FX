// utils/UserStore.java
package utils;

import models.User;
import java.util.HashMap;

public class UserStore {
    private static final HashMap<String, User> users = new HashMap<>();

    public static boolean addUser(User user) {
        if (users.containsKey(user.getUsername())) return false;
        users.put(user.getUsername(), user);
        return true;
    }

    public static User getUser(String username) {
        return users.get(username);
    }
}
