import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.Timer;

public class Main {

    public static void main(String[] args) {
        

        Tree tree = new Tree();

        // level 0
        tree.add(50);

        // level 1
        tree.add(25);
        tree.add(75);

        // level 2
        tree.add(12);
        tree.add(37);
        tree.add(62);
        tree.add(87);

        // level 3
        tree.add(6);
        tree.add(18);
        tree.add(31);
        tree.add(43);
        tree.add(56);
        tree.add(68);
        tree.add(81);
        tree.add(93);

        // level 4
        tree.add(3);
        tree.add(9);
        tree.add(15);
        tree.add(21);
        tree.add(28);
        tree.add(34);
        tree.add(40);
        tree.add(46);
        tree.add(53);
        tree.add(59);
        tree.add(65);
        tree.add(71);
        tree.add(78);
        tree.add(84);
        tree.add(90);
        tree.add(96);
        // create Frame
        Frame frame = new Frame(tree);

        int delay = 1000 / 60;
        Timer timer;
        timer = new Timer(delay, new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                frame.panel.run();
            }
            
        });
        timer.start();
    }
}
