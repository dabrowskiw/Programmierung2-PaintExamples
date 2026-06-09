package decorator;

import javax.swing.*;
import java.awt.*;

public class StrikeoutDecorator extends LabelDecorator {
    public StrikeoutDecorator(JLabel component, Color c) {
        super(component, c);
    }
    protected void decorate(Graphics2D g2d) {
        g2d.setColor(color);
        g2d.drawLine(0, 0, getWidth(), getHeight());
        g2d.drawLine(0, getHeight(), getWidth(), 0);
    }
}