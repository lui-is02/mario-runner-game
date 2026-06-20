package project3;
import java.awt.*;
public abstract class Entity {
    protected int x, y;
    protected int width, height;
    protected Image sprite;
    public Entity(int x, int y, int width, int height, Image sprite) {
        if (sprite == null) {
            throw new IllegalArgumentException("Sprite cannot be null.");
        }
        if (width < 0 || height < 0) {
            throw new IllegalArgumentException("Width and height cannot be negative.");
        }
        this.x      = x;
        this.y      = y;
        this.width  = width;
        this.height = height;
        this.sprite = sprite;
    }
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
    public abstract void update();
    public void draw(Graphics g) {
        g.drawImage(sprite, x, y, width, height, null);
    }
}
 