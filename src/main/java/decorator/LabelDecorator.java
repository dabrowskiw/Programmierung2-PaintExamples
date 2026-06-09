package decorator;

import javax.swing.*;
import java.awt.*;

public abstract class LabelDecorator extends JLabel {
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
