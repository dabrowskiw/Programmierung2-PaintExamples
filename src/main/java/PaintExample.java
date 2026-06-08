import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;

public class PaintExample extends JFrame {
    private class PaintExamplePanel extends JPanel {
        BufferedImage lily;
        public PaintExamplePanel() throws IOException {
            lily = ImageIO.read(new File("lily.png"));
        }
        public void paintComponent(Graphics g)  {
            Graphics2D g2d = (Graphics2D) g;
            g2d.drawImage(lily,
                    new AffineTransform(0.014f,0.014f,-0.042f,0.042f,70,-20),
                    null);
            g2d.setColor(new Color(0, 0, 255));
            g2d.drawString("A Lily", 20, 100);
        }
        public void paintBorder(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            BasicStroke stroke = new BasicStroke(
                    5.0f, BasicStroke.CAP_BUTT,
                    BasicStroke.JOIN_MITER, 10.0f,
                    new float[] {10, 5, 3}, 0.0f);
            g2d.setColor(Color.RED);
            g2d.setStroke(stroke);
            g2d.drawRect(0, 0, getWidth(), getHeight());
        }
    }
    public PaintExample() {
        setSize(new Dimension(100, 200));
        addPropertyChangeListener(new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                repaint();
            }
        });
        try {
            add(new PaintExamplePanel());
        } catch (IOException e) {}
    }
    public static void main(String[] args) {
        new PaintExample().setVisible(true);
    }
}
