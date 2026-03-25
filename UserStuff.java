import java.io.Serializable;

public class UserStuff  implements Serializable {

private static final long serialVersionUID = 1L;

    private final String username;
    private String password;

    public UserStuff(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public void updatePassword(String newPassword) { 
        password = newPassword;
    }

        public String getUsername() {
        return username;
    }
}