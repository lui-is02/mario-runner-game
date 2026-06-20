package project3;
import java.time.LocalDateTime;
class Stats {
    double time;
    int distance;
    int obstacles;
    public Stats(double time, int obstacles) {
        this.time      = time;
        this.obstacles = obstacles;
    }
    public String toFileString() {
        return String.format("%s | Time: %.2fs | Obstacles: %d",
                LocalDateTime.now(), time, obstacles);
    }
}