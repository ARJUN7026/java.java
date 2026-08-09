public class Alphabets {
 import javax.swing.*;
import java.awt.*;

public class BikeDrawing extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Set background
        setBackground(Color.WHITE);

        // Draw wheels
        g.setColor(Color.BLACK);
        g.drawOval(50, 200, 100, 100);   // Rear wheel
        g.drawOval(250, 200, 100, 100);  // Front wheel

        // Draw frame
        g.setColor(Color.BLUE);
        g.drawLine(100, 250, 200, 150);  // Rear wheel to seat
        g.drawLine(200, 150, 300, 250);  // Seat to front wheel
        g.drawLine(100, 250, 300, 250);  // Bottom frame
        g.drawLine(200, 150, 200, 100);  // Seat post

        // Draw seat
        g.setColor(Color.RED);
        g.drawLine(180, 100, 220, 100);

        // Draw handlebars
        g.setColor(Color.GREEN);
        g.drawLine(300, 250, 300, 120);  // Handlebar post
        g.drawLine(280, 120, 320, 120);  // Handlebar

        // Pedals
        g.setColor(Color.BLACK);
        g.drawLine(200, 250, 220, 270);
        g.drawLine(200, 250, 180, 270);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Bike Drawing");
        BikeDrawing bike = new BikeDrawing();
        frame.add(bike);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

