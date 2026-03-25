import java.awt.GridLayout;
import javax.swing.*;



public class LoginPanel extends JPanel {
    

    MainFrame frame;
    JTextField username = new JTextField();
    JPasswordField password = new JPasswordField();

    public LoginPanel(MainFrame frame){
        setLayout(new GridLayout(4, 2, 5, 5));

        this.frame = frame;

        add(new JLabel("Username:"));
        add(username);

        add(new JLabel("Password:"));
        add(password);

        JButton login = new JButton("Login");

        add(login);

        login.addActionListener(e -> login());
        
    }

    private void login(){
        String user = username.getText().trim();
        String pass = new String(password.getPassword());

        if(user.isEmpty() || pass.isEmpty()){
            JOptionPane.showMessageDialog(this, "Please enter both username and password", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        UserStuff loginUser = UserStorage.loadUser();
        if(loginUser.login(user, pass)){
            frame.currentUser = loginUser;
            frame.showPanel("menu");
        }else{
            JOptionPane.showMessageDialog(this, "Invalid credentials", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}