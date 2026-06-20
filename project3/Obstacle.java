package project3;
import java.awt.*;
import javax.swing.ImageIcon;
class Obstacle extends Entity {
    int speed = 5;
    public Obstacle(int x, int y, int w, int h) {
        super(x, y, w, h, loadSprite(w, h));
    }
    private static Image loadSprite(int w, int h) {
        try {
            return new ImageIcon(Obstacle.class.getResource("obstacle.png")).getImage();
        } catch (Exception e) {
            java.awt.image.BufferedImage img =
                new java.awt.image.BufferedImage(w, h,
                    java.awt.image.BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = img.createGraphics();
            g2.setColor(new Color(180, 60, 60));
            g2.fillRect(0, 0, w, h);
            g2.dispose();
            return img;
        }
    }
    @Override
    public void update() {
        x -= speed;
    }
}