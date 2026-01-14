import javax.swing.*;

public class Frame extends JFrame{
    
    Panel panel;

    public Frame(Tree tree) {
        setTitle("Visualize Tree");
        panel = new Panel(this, tree);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }   

}
