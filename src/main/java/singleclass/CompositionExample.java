package singleclass;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class CompositionExample extends JFrame {
    private class LetterPanel extends JPanel {
        private String text;
        public LetterPanel(String text, int x, int y) {
            this.text = text;
            setBounds(x, y, 20, 20);
        }
        public void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D)g;
            g2d.setColor(Color.RED);
            g2d.drawRect(0, 0, getWidth()-1, getHeight()-1);
            g2d.drawString(text, 5, 15);
        }
    }
    private class OuterPanel extends JPanel {
        private Color c;
        public OuterPanel(int x, int y, int cld) {
            addMouseListener(new MouseListener() {
                public void mouseClicked(MouseEvent e) {
                    Rectangle bounds = getBounds();
                    setBounds(bounds.x-10, bounds.y-10, bounds.width, bounds.height);
                    repaint();
                }
                public void mousePressed(MouseEvent e) { }
                public void mouseReleased(MouseEvent e) { }
                public void mouseEntered(MouseEvent e) { }
                public void mouseExited(MouseEvent e) { }
            });
            c = new Color(100, 100, 50*cld);
            setLayout(null);
            setBounds(x, y, 100+30*cld, 100+100*cld);
            add(new LetterPanel("a", 10, 10));
            add(new LetterPanel("b", 40, 80));
            add(new LetterPanel("c", 60, 20));
            if(cld > 0) add(new OuterPanel(30, 100, --cld));
        }
        public void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D)g;
            g2d.setColor(c);
            g2d.fillRect(0, 0, getWidth()-1, getHeight()-1);
        }
    }
    public CompositionExample() {
        setLayout(null);
        int children = 3;
        add(new OuterPanel(0, 0, children));
        setPreferredSize(new Dimension(100+30*children, 100+100*children));
        pack();
    }

    public static void main(String[] args) {
        CompositionExample ce = new CompositionExample();
        ce.setDefaultCloseOperation(EXIT_ON_CLOSE);
        ce.setVisible(true);
    }
}
