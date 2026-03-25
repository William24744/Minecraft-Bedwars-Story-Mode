
import java.util.concurrent.ExecutionException;
import javax.swing.*;

public class DispatchPanel extends JPanel {

    MainFrame frame;
    public DispatchPanel(MainFrame frame) {

        this.frame = frame;

        JButton dispatch = new JButton("Start Dispatch");

        add(dispatch);

        dispatch.addActionListener(e -> dispatch());

        JButton back = new JButton("Back");
        add(back); 
        back.addActionListener(e -> frame.showPanel("menu")); 
    }

    private void dispatch() {
        
    }
}
