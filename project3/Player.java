package project3;
import java.awt.*;
import javax.swing.ImageIcon;

class Player extends Entity {

    double velocityY;
    boolean onGround;

    final int groundLevel = 270;
    final double gravity  = 0.65;

    public Player(int x, int y) {
        super(x, y, 60, 60, loadSprite());
        this.velocityY = 0;
        this.onGround  = true;
    }

    private static Image loadSprite() {
        try {
            java.net.URL url = Player.class.getResource("player.png");
            System.out.println("Player sprite URL: " + url);
            java.awt.image.BufferedImage raw = javax.imageio.ImageIO.read(url);

            java.awt.image.BufferedImage transparent =
                new java.awt.image.BufferedImage(raw.getWidth(), raw.getHeight(),
                    java.awt.image.BufferedImage.TYPE_INT_ARGB);

            Color bg = new Color(raw.getRGB(0, 0), true);

            for (int px = 0; px < raw.getWidth(); px++) {
                for (int py = 0; py < raw.getHeight(); py++) {
                    Color c = new Color(raw.getRGB(px, py), true);
                    if (Math.abs(c.getRed()   - bg.getRed())   < 30 &&
                        Math.abs(c.getGreen() - bg.getGreen()) < 30 &&
                        Math.abs(c.getBlue()  - bg.getBlue())  < 30) {
                        transparent.setRGB(px, py, 0x00000000);
                    } else {
                        transparent.setRGB(px, py, raw.getRGB(px, py));
                    }
                }
            }
            return transparent;
        } catch (Exception e) {
            System.out.println("Failed to load player sprite: " + e.getMessage());
            java.awt.image.BufferedImage img =
                new java.awt.image.BufferedImage(60, 60,
                    java.awt.image.BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = img.createGraphics();
            g2.setColor(new Color(255, 50, 50));
            g2.fillRect(0, 0, 60, 60);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 10));
            g2.drawString("MARIO", 8, 35);
            g2.dispose();
            return img;
        }
    }

    @Override
    public void update() {
        y += (int) velocityY;

        if (y < groundLevel) {
            velocityY += gravity;
        }

        if (y >= groundLevel) {
            y         = groundLevel;
            velocityY = 0;
            onGround  = true;
        }
    }

    public void jump() {
        if (onGround) {
            velocityY = -12;
            onGround  = false;
        }
    }

    public void stand() {
        y         = groundLevel;
        velocityY = 0;
        onGround  = true;
    }

    public void draw(Graphics g, boolean canTakeDamage) {
        g.drawImage(sprite, x, y, width, height, null);

        if (!canTakeDamage) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setColor(new Color(255, 0, 0, 80));
            g2d.fillRect(x, y, width, height);
        }
    }
}