import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Node {
    int val, x, y;
    Rectangle rect;
    Node left, right;

    public Node(int val) {
        this.val = val;
    }

    public void setRect(int x, int y, int width, int height) {
        this.rect = new Rectangle(x, y, width, height);
    }

    public void draw(Graphics g, Color color, Boolean algo) {
        // check if rect is null
        if (rect == null) {
            return;
        }

        // draw node
        if (algo) {
            g.setColor(color);
        } else {
            g.setColor(Color.WHITE);
        }
        g.fillOval(rect.x, rect.y, rect.width, rect.height);
        g.setColor(Color.black);
        g.drawOval(rect.x, rect.y, rect.width, rect.height);
        
        
        // draw string
        String s = Integer.toString(val);
        FontMetrics fm = g.getFontMetrics();
        
        int textWidth = fm.stringWidth(s);
        int textHeight = fm.getHeight();

        int stringX = rect.x + (rect.width / 2) - (textWidth / 2);
        int stringY = rect.y + (rect.height / 2) + (textHeight / 4);
        g.setColor(Color.black);
        g.drawString(Integer.toString(val), stringX, stringY);
    }
}
