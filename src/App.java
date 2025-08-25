import javax.swing.*;
import java.awt.*;
import java.awt.color.ColorSpace;
import java.awt.image.*;
import java.lang.*;

public class App extends JPanel{


    private BufferedImage canvas;

    public App(int width, int height) {
        // Create a BufferedImage to act as a pixel buffer
        canvas = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
    }
    
    @Override
    public void paintComponent(Graphics g)  {
        super.paintComponent(g);
        g.setColor(new Color(0,255,0));
        g.fillOval(100, 100, 100, 100);
    }

     public void setPixel(int x, int y, Color color) {
        if (x >= 0 && x < canvas.getWidth() && y >= 0 && y < canvas.getHeight()) {
            canvas.setRGB(x, y, color.getRGB());
            repaint();
        }
    }
    public static void main(String[] args) throws Exception {
        
        JFrame frame = new JFrame("Cuntbag");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(1000,1000);

        App appPanel = new App(1000, 1000);
        appPanel.setBackground(Color.WHITE);
        frame.add(appPanel);
        frame.setVisible(true);
        new javax.swing.Timer(1000, e -> {
            appPanel.setPixel(500, 500, Color.RED);
        }).start();
       
    }
}
