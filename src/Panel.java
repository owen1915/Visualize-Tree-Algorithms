import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import javax.swing.*;

public class Panel extends JPanel{
    
    Frame frame;
    Tree tree;
    boolean debug = false;
    int count = 0;
    ArrayList<Node> arr = new ArrayList<>();
    int index = 0;
    int drawn = 0;
    BufferedImage canvas;
    Graphics2D cg;
    Boolean found = true;
    int visited = 0;
    Set<Node> seen = new HashSet<>();
    JLabel nodesSeen;
    JSlider slider;
    JButton reset;
    JTextField tar;
    int target = 10000;
    JButton algo;
    JLabel currAlgo;
    int choose = 0;

    public Panel(Frame frame, Tree tree) {
        this.tree = tree;
        setPreferredSize(new Dimension(800, 350));
        this.frame = frame;
        frame.add(this);
        arr = tree.dfs();
        canvas = new BufferedImage(800, 800, BufferedImage.TYPE_INT_ARGB);
        Graphics c = canvas.createGraphics();
        cg = (Graphics2D) c;
        cg.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Font font = new Font("help", Font.BOLD, 12);
        cg.setFont(font);

        nodesSeen = new JLabel();
        add(nodesSeen);

        slider = new JSlider(1, 20, 5);
        add(slider);

        tar = new JTextField();
        tar.setPreferredSize(new Dimension(100, 20));
        add(tar);

        reset = new JButton("Start");
        reset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    reset(Integer.parseInt(tar.getText()));
                } catch (NumberFormatException b) {
                    System.out.println("NO NUMBER IN TEXTFIELD");
                }
                tar.setText("");    
            }
        });

        add(reset);

        algo = new JButton("Change Algo");
        algo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (choose == 0) {
                    choose = 1;
                } else if (choose == 1) {
                    choose = 2;
                } else {
                    choose = 0;
                }
                found = true;
                reset(target);
            }
        });
        add(algo);

        currAlgo = new JLabel("Current Algorithm: DFS");
        add(currAlgo);
    }

    private void reset(int new_target) {
        found = false;
        index = 0;
        seen = new HashSet<Node>();
        visited = 0;
        drawn = 0;
        target = new_target;

        if (choose == 0) {
            currAlgo.setText("Current Algorithm: BFS");
            arr = tree.bfsHelper();
        } else if (choose == 1) {
            currAlgo.setText("Current Algorithm: DFS");
            arr = tree.dfs();
        } else {
            currAlgo.setText("Current Algorithm: Binary Search");
            arr = tree.binarySearch(target);
        }

        cg.setBackground(new Color(0, 0, 0,0));
        cg.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    public void run() {
        repaint();
        count++;
        if (count >= 60 / slider.getValue()) {
            if (!found && index < arr.size()) {
                drawAlgoNextDFS(index, cg, target);
                index++; 
                nodesSeen.setText("Nodes Visited: " + visited);
            }
            count = 0;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(canvas, 0, 0, null);
        
        // draw nodes
        if (drawn == 0) {
            drawNodes(cg);
            drawn = 1;
        }
    }

    public void drawNodes(Graphics2D g) {
        int w = 37;
        int h = 37;
        int startX = (getWidth() / 2) - (w / 2);
        int startY = 50;
        drawNodesHelper(tree.root, g, startX, startY, w, h, tree.getHeight(tree.root, 0));
    }

    private void drawNodesHelper(Node root, Graphics2D g, int x, int y, int w, int h, int d) {
        if (root == null) {
            return;
        }

        root.setRect(x, y, w, h);
        int centerX = x + (w / 2);
        int nextY = y + h + (h / 2);
        root.draw(g, Color.black, false);

        int offset = w * (1 << d) / (tree.getHeight(tree.root, 0) + 1);
        if (root.left != null) {
            int childX = x - offset;
            g.setStroke(new BasicStroke(2));
            g.drawLine(centerX - w/4, y + h - 1, childX + w / 2, nextY);
            g.setStroke(new BasicStroke(1));
            drawNodesHelper(root.left, g, childX, nextY, w, h, d - 1);
        }

        

        if (root.right != null) {
            int childX = x + offset;
            g.setStroke(new BasicStroke(2));
            g.drawLine(centerX + w/4, y + h - 1, childX + w / 2, nextY);
            g.setStroke(new BasicStroke(1));
            drawNodesHelper(root.right, g, childX, nextY, w, h, d - 1);
        }
    }

    public void drawAlgoNextDFS(int i, Graphics g, int target) {
        Node curr = arr.get(i);
        if (!seen.contains(curr)) {
            seen.add(curr);
            visited++;
        }
        if (i - 1 >= 0) {
                arr.get(i - 1).draw(g, new Color(0, 155, 255), true);
        }
        if (curr.val == target) {
            curr.draw(g, new Color(0, 255, 30), true);
            found = true;
        } else {
            curr.draw(g, new Color(255, 0, 30), true);
        }
        
    }
}
