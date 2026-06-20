package project3;
import java.awt.*;
import javax.swing.ImageIcon;
class Projectile {
    int x;
    int y;
    int width  = 20;
    int height = 10;
    int speed = 12;
    Image sprite;
    public Projectile(int x, int y) {
        this.x = x;
        this.y = y;
        try {
            sprite = new ImageIcon(getClass().getResource("projectile.png")).getImage();
        } catch (Exception e) {
            sprite = null;
        }
    }
    public void update() {
        x += speed;
    }
    public void draw(Graphics g) {
        if (sprite != null) {
            g.drawImage(sprite, x, y, width, height, null);
        } else {
            g.setColor(new Color(255, 230, 50));
            g.fillRoundRect(x, y, width, height, 6, 6);
            g.setColor(Color.ORANGE);
            g.drawRoundRect(x, y, width, height, 6, 6);
        }
    }
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}