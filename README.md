# Mario Runner Game

A side-scrolling runner game inspired by the offline Chrome dinosaur game, reimagined with a Mario theme. Built in Java using the Swing/AWT GUI framework as a final project for an Object-Oriented Programming course.

## Features

- Object-oriented design with dedicated classes for the player, obstacles, power-ups, and projectiles
- Real-time collision detection for jumping over obstacles
- Live score tracking and a lives/health system
- Game history saved to a local file, with best score tracked across sessions
- Background and player sprites scale dynamically when the game window is resized

## Controls

- **Space** — Jump
- **R** — Restart after Game Over

## How to Run

This project requires Java to be installed on your machine.

1. Clone the repository:

       git clone https://github.com/lui-is02/mario-runner-game.git
       cd mario-runner-game

2. Compile the project:

       javac project3/*.java

3. Run the game:

       java project3.RunnerGame

## Project Structure

    project3/
    ├── RunnerGame.java     # Entry point, sets up the game window
    ├── GamePanel.java      # Core game loop, rendering, and input handling
    ├── Player.java         # Player sprite, physics, and jump logic
    ├── Entity.java         # Base class for game objects
    ├── Obstacle.java       # Obstacles the player must avoid
    ├── PowerUp.java        # Collectible power-ups
    ├── Projectile.java     # Projectile logic
    ├── Stats.java          # Tracks game stats (time survived, obstacles dodged)
    ├── FileManager.java    # Saves and loads game history to a local file
    ├── player.png           # Player sprite
    └── background.jpg       # Background image

## Notes

This was built as a course project to practice object-oriented design, GUI development, and collision detection in Java.
