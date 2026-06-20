package project3;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.*;

class GamePanel extends JPanel implements ActionListener, KeyListener {

    Timer timer;
    Image background;

    private int lives = 3;

    boolean canTakeDamage = true;
    long lastHitTime = 0;
    final int DAMAGE_COOLDOWN = 2000;

    private int spawnCooldown   = 0;
    private int powerUpCooldown = 0;

    Player player;
    ArrayList<Entity> gameEntities = new ArrayList<>();
    ArrayList<Projectile> projectiles = new ArrayList<>();

    double time = 0;
    int obstaclesDodged = 0;
    int score = 0;

    int ammo = 1;
    int maxAmmo = 1;
    long lastShotTime = 0;
    final int RELOAD_TIME = 600;

    boolean isGameOver = false;

    final int GROUND = 270;
    final int PANEL_WIDTH  = 800;
    final int PANEL_HEIGHT = 400;

    public GamePanel() {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));

        timer  = new Timer(16, this);
        player = new Player(100, GROUND);

        addKeyListener(this);
        setFocusable(true);

        try {
            background = new ImageIcon(getClass().getResource("background.jpg")).getImage();
        } catch (Exception e) {
            background = null;
        }

        timer.start();
    }

    @Override
    public void addNotify() {
        super.addNotify();
        requestFocusInWindow();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        updateProjectiles();
        checkProjectileHits();

        if (ammo < maxAmmo) {
            if (System.currentTimeMillis() - lastShotTime > RELOAD_TIME) {
                ammo++;
                lastShotTime = System.currentTimeMillis();
            }
        }

        if (!isGameOver) {
            player.update();
            updateGameEntities();
            checkCollisions();

            time += 0.016;

            if (!canTakeDamage) {
                if (System.currentTimeMillis() - lastHitTime > DAMAGE_COOLDOWN) {
                    canTakeDamage = true;
                }
            }
        }

        repaint();
    }

    private void updateGameEntities() {

        if (spawnCooldown > 0) spawnCooldown--;
        if (spawnCooldown == 0 && Math.random() < 0.02) {
            gameEntities.add(new Obstacle(PANEL_WIDTH, GROUND, 50, 50));
            spawnCooldown = 60;
        }

        if (powerUpCooldown > 0) powerUpCooldown--;
        if (powerUpCooldown == 0 && Math.random() < 0.008) {
            int pointValue = (Math.random() < 0.5) ? 50 : 100;
            gameEntities.add(new PowerUp(PANEL_WIDTH, GROUND - 80, 40, 40, pointValue));
            powerUpCooldown = 120;
        }

        for (Entity entity : gameEntities) {
            entity.update();
        }

        Iterator<Entity> it = gameEntities.iterator();
        while (it.hasNext()) {
            Entity entity = it.next();
            if (entity.x + entity.width < 0) {
                if (entity instanceof Obstacle) obstaclesDodged++;
                it.remove();
            }
        }
    }

    private void checkCollisions() {
        Rectangle playerBox = player.getBounds();

        for (Entity e : new ArrayList<>(gameEntities)) {
            if (playerBox.intersects(e.getBounds())) {
                if (e instanceof Obstacle) {
                    if (canTakeDamage) {
                        lives--;
                        canTakeDamage = false;
                        lastHitTime   = System.currentTimeMillis();

                        if (lives <= 0) {
                            isGameOver = true;
                            Stats s = new Stats(time, obstaclesDodged);
                            FileManager.save(s.toFileString());
                            timer.stop();
                        }
                    }
                } else if (e instanceof PowerUp) {
                    score += ((PowerUp) e).getPointValue();
                    gameEntities.remove(e);
                }
            }
        }
    }

    private void updateProjectiles() {
        for (Projectile p : projectiles) p.update();

        Iterator<Projectile> it = projectiles.iterator();
        while (it.hasNext()) {
            if (it.next().x > PANEL_WIDTH) it.remove();
        }
    }

    private void checkProjectileHits() {
        Iterator<Projectile> pit = projectiles.iterator();
        while (pit.hasNext()) {
            Projectile p = pit.next();
            Iterator<Entity> oit = gameEntities.iterator();
            while (oit.hasNext()) {
                Entity o = oit.next();
                if (o instanceof Obstacle && p.getBounds().intersects(o.getBounds())) {
                    pit.remove();
                    oit.remove();
                    obstaclesDodged++;
                    break;
                }
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        // Scale the fixed 800x400 game world to fill however big the panel actually is
        double scaleX = getWidth()  / (double) PANEL_WIDTH;
        double scaleY = getHeight() / (double) PANEL_HEIGHT;

        Graphics2D gameG = (Graphics2D) g2d.create();
        gameG.scale(scaleX, scaleY);

        drawGame(gameG);
        gameG.dispose();
    }

    private void drawGame(Graphics2D g) {
        if (background != null) {
            g.drawImage(background, 0, 0, PANEL_WIDTH, PANEL_HEIGHT, null);
        } else {
            GradientPaint sky = new GradientPaint(0, 0, new Color(135, 206, 235),
                                                  0, PANEL_HEIGHT, new Color(100, 180, 100));
            g.setPaint(sky);
            g.fillRect(0, 0, PANEL_WIDTH, PANEL_HEIGHT);
            g.setColor(new Color(80, 50, 20));
            g.fillRect(0, GROUND + 50, PANEL_WIDTH, PANEL_HEIGHT);
        }

        player.draw(g, canTakeDamage);

        for (Entity e : gameEntities) e.draw(g);
        for (Projectile p : projectiles) p.draw(g);

        g.setColor(new Color(255, 255, 255, 200));
        g.fillRoundRect(8, 8, 230, 90, 12, 12);
        g.setColor(Color.DARK_GRAY);
        g.setStroke(new BasicStroke(2));
        g.drawRoundRect(8, 8, 230, 90, 12, 12);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString(String.format("Time:  %.1f s",        time),           18, 28);
        g.drawString(String.format("Lives: %d",            lives),           18, 46);
        g.drawString(String.format("Ammo:  %d / %d", ammo, maxAmmo),        18, 64);
        g.drawString(String.format("Score: %d",            score),           18, 82);

        if (isGameOver) {
            g.setColor(new Color(0, 0, 0, 160));
            g.fillRoundRect(PANEL_WIDTH / 2 - 130, PANEL_HEIGHT / 2 - 55, 260, 110, 20, 20);
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 28));
            g.drawString("GAME OVER", PANEL_WIDTH / 2 - 90, PANEL_HEIGHT / 2 - 15);
            g.setFont(new Font("Arial", Font.PLAIN, 16));
            g.drawString(String.format("Score: %d  |  Time: %.1fs", score, time),
                         PANEL_WIDTH / 2 - 95, PANEL_HEIGHT / 2 + 15);
            g.drawString("Press R to restart", PANEL_WIDTH / 2 - 68, PANEL_HEIGHT / 2 + 40);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            player.jump();
        }
        if (e.getKeyCode() == KeyEvent.VK_R && isGameOver) {
            resetGame();
        }
        if (e.getKeyCode() == KeyEvent.VK_F && ammo > 0) {
            projectiles.add(new Projectile(player.x + player.width, player.y + player.height / 2 - 5));
            ammo--;
            lastShotTime = System.currentTimeMillis();
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

    private void resetGame() {
        player = new Player(100, GROUND);
        gameEntities.clear();
        projectiles.clear();
        time            = 0;
        obstaclesDodged = 0;
        score           = 0;
        lives           = 3;
        canTakeDamage   = true;
        isGameOver      = false;
        timer.start();
    }
}