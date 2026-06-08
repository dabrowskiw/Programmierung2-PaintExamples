import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.util.Random;

public class BufferedImageExample extends JFrame {
    private class MyButton extends JButton {
        public MyButton(String text) {
            super(text);
        }
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setColor(Color.RED);
            g2d.drawLine(0, 0, getWidth(), getHeight());
            g2d.drawLine(getWidth(), 0, 0, getHeight());
        }
        public void paintBorder(Graphics g) {
            super.paintBorder(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setColor(Color.RED);
            g2d.drawRect(0, 0, getWidth()-1, getHeight()-1);
        }
    }
    private class ImagePanel extends JPanel {
        private BufferedImage buf;
        public ImagePanel() {
            setPreferredSize(new Dimension(100, 200));
            buf = new BufferedImage(100, 200, BufferedImage.TYPE_3BYTE_BGR);
            updateImage();
        }
        public void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g.drawImage(buf, 0, 0, null);
        }
        public void updateImage() {
            Random r = new Random();
            WritableRaster wr = buf.getRaster();
            for(int i = 0; i< buf.getWidth(); i++) {
                for(int j = 0; j< buf.getHeight(); j++) {
                    int[] pixel = new int[] {r.nextInt(255), r.nextInt(255), r.nextInt(255)};
                    wr.setPixel(i, j, pixel);
                }
            }
            repaint();
        }
    }
    public BufferedImageExample() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        ImagePanel panel = new ImagePanel();
        add(panel, BorderLayout.CENTER);
        add(new MyButton("Redraw"), BorderLayout.SOUTH);
        pack();
    }

    public static void main(String[] args) {
        new BufferedImageExample().setVisible(true);
    }
}
