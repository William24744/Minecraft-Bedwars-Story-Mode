import java.io.*;

public class UserStorage {

private static final String FILE_NAME = "user.dat";

public static void saveUser(UserStuff user) {

    try {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(user);
        }
    } catch (IOException e) {
        System.out.println("Error: Couldn't save user."); 
    }
}

    public static UserStuff loadUser() {

        try {
            UserStuff user;
            try (ObjectInputStream in = new ObjectInputStream( new FileInputStream(FILE_NAME))) {
                user = (UserStuff) in.readObject();
            }

                    return user;
        } catch (IOException | ClassNotFoundException e) {
            UserStuff defaultUser = new UserStuff("ADMIN", "abc123");
                saveUser(defaultUser);
                return defaultUser;

// Creates a default user if loading a previously saved user fails.
// FILE_NAME reads file.
// Loads user and returns it, this is the function of UserStorage.
// Beautiful persistant storage.

        }
    }
}