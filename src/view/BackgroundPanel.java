package src.view;

import javax.swing.*;
import java.awt.*;

public class BackgroundPanel extends JPanel {
    private final Image backgroundImage;

    public BackgroundPanel(String imagePath) {

       // System.out.println("Image url: " + getClass().getResource("C:\\Users\\Karthavya S\\Desktop\\Habitat Assesment Tracker Db project1\\src\\images\\project_bg.png"));
        backgroundImage = new ImageIcon("C:\\Users\\Karthavya S\\Desktop\\Habitat Assesment Tracker Db project1\\src\\images\\project_bg.png").getImage();
        setLayout(new BorderLayout());
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
