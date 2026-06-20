package project3;
import java.awt.*;
import javax.swing.ImageIcon;
class PowerUp extends Entity {
    private int pointValue;
    private int speed = 3; 
    public PowerUp(int x, int y, int width, int height, int pointValue) {
        super(x, y, width, height, loadSprite());
        this.pointValue = pointValue;
    }
    private static Image loadSprite() {
        try {
            return new ImageIcon(PowerUp.class.getResource("powerup.png")).getImage();
        } catch (Exception e) {
            java.awt.image.BufferedImage img =
                new java.awt.image.BufferedImage(40, 40,
                    java.awt.image.BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = img.createGraphics();
            g2.setColor(new Color(255, 215, 0));   
            g2.fillOval(0, 0, 40, 40);
            g2.setColor(Color.ORANGE);
            g2.setStroke(new BasicStroke(3));
            g2.drawOval(1, 1, 38, 38);
            g2.dispose();
            return img;
        }
    }
    @Override
    public void update() {
        x -= speed;
    }
    public int getPointValue() {
        return pointValue;
    }
}