import java.awt.*;
import javax.swing.*;

public class MainFrame extends JFrame {

    CardLayout layout = new CardLayout();
    JPanel container = new JPanel(layout);

    UserStuff currentUser;

    public MainFrame(){

    setTitle("Dispatch System");
    setSize(300,200);
    setDefaultCloseOperation(EXIT_ON_CLOSE); 

    container.add(new LoginPanel(this),"login");

    container.add(new MainMenuPanel(this),"menu");
    container.add(new DispatchPanel(this),"dispatch");

    add(container);

    layout.show(container,"login");

    setVisible(true);

    addWindowListener(new java.awt.event.WindowAdapter(){

});
}

    public void showPanel(String name){
        layout.show(container,name);
    }

    
}