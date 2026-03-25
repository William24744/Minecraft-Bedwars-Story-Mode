
import javax.swing.*;

public class MainMenuPanel extends JPanel {

    MainFrame frame;

    public MainMenuPanel(MainFrame frame){
        this.frame = frame;

        JButton dispatch = new JButton("Play");
        JButton changePassword = new JButton("Change Password");
        JButton logout = new JButton("Logout");

        add(dispatch);
        add(changePassword);
        add(logout);

        dispatch.addActionListener(e -> frame.showPanel("dispatch"));
        changePassword.addActionListener(e -> changePassword());
        logout.addActionListener(e -> logout());

    }

    private void changePassword() {
        String currentPass = JOptionPane.showInputDialog(this, "Enter current password:", "Change Password", JOptionPane.QUESTION_MESSAGE);
        if (currentPass == null) return;
        
        if (!frame.currentUser.login(frame.currentUser.getUsername(), currentPass)) {
            JOptionPane.showMessageDialog(this, "Incorrect password", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String newPass = JOptionPane.showInputDialog(this, "Enter new password:", "Change Password", JOptionPane.QUESTION_MESSAGE);
        if (newPass == null || newPass.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Password cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        frame.currentUser.updatePassword(newPass);
        UserStorage.saveUser(frame.currentUser);
        JOptionPane.showMessageDialog(this, "Password changed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void logout() {
        frame.showPanel("login");
    }
}