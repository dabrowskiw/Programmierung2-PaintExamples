package decorator;

import javax.swing.*;
import java.awt.*;

public class BorderDecorator extends LabelDecorator {
    public BorderDecorator(JLabel component, Color c) {
        super(component, c);
    }
    protected void decorate(Graphics2D g2d) {
        g2d.setColor(color);
        g2d.drawRect(0, 0, getWidth()-1, getHeight()-1);
    }
}
