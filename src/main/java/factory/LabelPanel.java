package factory;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class LabelPanel extends JLabel {
    public LabelPanel(DecoratorFactory decoratorFactory) {
        setLayout(new GridLayout(0, 1, 0, 10));
        setDecorator(decoratorFactory);
    }

    public void setDecorator(DecoratorFactory decoratorFactory) {
        removeAll();
        add(decoratorFactory.createDecoratorFor(new JLabel("First decorated label")));
        add(new JLabel("Undecorated label"));
        add(decoratorFactory.createDecoratorFor(new JLabel("Second decorated label")));
        invalidate();
        validate();
    }
}
