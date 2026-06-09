package factory;

import decorator.BorderDecorator;
import decorator.StrikeoutDecorator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class FactoryExample extends JFrame {
    private LabelPanel labelPanel;

    private class FactorySetupPanel extends JPanel {
        Map<String, Color> colors = Map.ofEntries(
                Map.entry("Red", Color.RED),
                Map.entry("Blue", Color.BLUE),
                Map.entry("Black", Color.BLACK),
                Map.entry("Cyan", Color.CYAN)
        );
        private JComboBox<String> colorBox = new JComboBox<>(new String[] {"Red", "Blue", "Black", "Cyan"});
        private JComboBox<String> typeBox = new JComboBox<>(new String[] {DecoratorFactory.DecoratorType.BORDER.name(), DecoratorFactory.DecoratorType.STRIKEOUT.name()});

        public FactorySetupPanel() {
            setLayout(new GridLayout(0, 1));
            add(typeBox);
            add(colorBox);
            JButton updateButton = new JButton("Update decorator");
            updateButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Color newColor = colors.get((String)(colorBox.getSelectedItem()));
                    DecoratorFactory.DecoratorType newType = getType((String)(typeBox.getSelectedItem()));
                    labelPanel.setDecorator(new DecoratorFactory(newType, newColor));
                }
            });
            add(updateButton);
        }

        private DecoratorFactory.DecoratorType getType(String type) {
            for(DecoratorFactory.DecoratorType decType : DecoratorFactory.DecoratorType.values()) {
                if(decType.name().equals(type)) {
                    return decType;
                }
            }
            return null;
        }
    }

    public FactoryExample() {
        setLayout(new GridLayout(0, 1));
        labelPanel = new LabelPanel(new DecoratorFactory(DecoratorFactory.DecoratorType.BORDER, Color.BLUE));
        add(labelPanel);
        add(new FactorySetupPanel());
        pack();
    }

    static void main() {
        new FactoryExample().setVisible(true);
    }
}
