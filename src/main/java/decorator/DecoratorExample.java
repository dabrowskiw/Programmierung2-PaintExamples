package decorator;

import factory.DecoratorFactory;

import javax.swing.*;
import java.awt.*;

public class DecoratorExample extends JFrame {
    private abstract class LabelDecorator extends JLabel {
        private JLabel component;
        protected Color color;
        public LabelDecorator(JLabel component, Color c) {
            setPreferredSize(component.getPreferredSize());
            this.component = component;
            this.color = c;
        }
        public void paintComponent(Graphics g) {
            component.setSize(getSize());
            component.paint(g);
            Graphics2D g2d = (Graphics2D) g;
            decorate(g2d);
        }
        protected abstract void decorate(Graphics2D g2d);
    }
    private class StrikeoutDecorator extends LabelDecorator {
        public StrikeoutDecorator(JLabel component, Color c) {
            super(component, c);
        }
        protected void decorate(Graphics2D g2d) {
            g2d.setColor(color);
            g2d.drawLine(0, 0, getWidth(), getHeight());
            g2d.drawLine(0, getHeight(), getWidth(), 0);
        }
    }
    private class BorderDecorator extends LabelDecorator {
        public BorderDecorator(JLabel component, Color c) {
            super(component, c);
        }
        protected void decorate(Graphics2D g2d) {
            g2d.setColor(color);
            g2d.drawRect(0, 0, getWidth()-1, getHeight()-1);
        }
    }
    public DecoratorExample() {
        setLayout(new GridLayout(0, 1, 0, 50));
        add(new BorderDecorator(new JLabel("Hello!"), Color.RED));
        add(new StrikeoutDecorator(new JLabel("Huhu!"), Color.BLUE));
        add(new BorderDecorator(
                new StrikeoutDecorator(new JLabel("Huhu!"), Color.RED),
                Color.BLUE));
        add(new JLabel("Keine Farbe"));
        pack();
    }

    public static void main(String[] args) {
        new DecoratorExample().setVisible(true);
    }
}
