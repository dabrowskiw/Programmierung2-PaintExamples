package factory;

import decorator.BorderDecorator;
import decorator.LabelDecorator;
import decorator.StrikeoutDecorator;

import javax.swing.*;
import java.awt.*;

public class DecoratorFactory extends JFrame {
    public enum DecoratorType {BORDER, STRIKEOUT};
    private DecoratorType type;
    private Color color;
    public DecoratorFactory(DecoratorType type, Color color) {
        this.type = type;
        this.color = color;
    }
    public void setColor(Color color) {
        this.color = color;
    }
    public LabelDecorator createDecoratorFor(JLabel component) {
        switch (type) {
            case DecoratorType.STRIKEOUT:
                return new StrikeoutDecorator(component, color);
            case DecoratorType.BORDER:
                return new BorderDecorator(component, color);
        }
        return null;
    }
}