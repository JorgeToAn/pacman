package org.example;

import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;
import java.util.Random;
import javax.swing.*;

public class Game extends JPanel implements ActionListener, KeyListener {
    private final int tilesize = 32;
    private final int rows = 21;
    private final int columns = 19;
    private int boardWidth = columns * tilesize;
    private int boardHeight = rows * tilesize;

    private Image wallImage;
    private Image blueGhostImage;
    private Image orangeGhostImage;
    private Image pinkGhostImage;
    private Image redGhostImage;

    private Image pacmanUpImage;
    private Image pacmanRightImage;
    private Image pacmanDownImage;
    private Image pacmanLeftImage;

    /*
     X = wall, O = skip, P = pac man, ' ' = food
     Ghosts: b = blue, o = orange, p = pink, r = red
    */
    private final String[] tileMap = {
            "XXXXXXXXXXXXXXXXXXX",
            "X        X        X",
            "X XX XXX X XXX XX X",
            "X                 X",
            "X XX X XXXXX X XX X",
            "X    X       X    X",
            "XXXX XXXX XXXX XXXX",
            "OOOX X       X XOOO",
            "XXXX X XXrXX X XXXX",
            "O       bpo       O",
            "XXXX X XXXXX X XXXX",
            "OOOX X       X XOOO",
            "XXXX X XXXXX X XXXX",
            "X        X        X",
            "X XX XXX X XXX XX X",
            "X  X     P     X  X",
            "XX X X XXXXX X X XX",
            "X    X   X   X    X",
            "X XXXXXX X XXXXXX X",
            "X                 X",
            "XXXXXXXXXXXXXXXXXXX"
    };

    HashSet<Block> walls;
    HashSet<Block> foods;
    HashSet<Block> ghosts;
    Block pacman;

    Random random = new Random();
    Timer gameLoop;

    int score = 0;
    int lives = 3;
    boolean gameOver = false;
    boolean levelFinished = false;

    Game() {
        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.BLACK);
        addKeyListener(this);
        setFocusable(true);

        loadAssets();
        loadMap();
        setInitialGhostDirections();
        gameLoop = new Timer(50, this); // 1000ms/50ms = 20fps
        gameLoop.start();
    }

    public void loadAssets() {
        wallImage = new ImageIcon(getClass().getResource("/wall.png")).getImage();
        blueGhostImage = new ImageIcon(getClass().getResource("/blue_ghost.png")).getImage();
        orangeGhostImage = new ImageIcon(getClass().getResource("/orange_ghost.png")).getImage();
        pinkGhostImage = new ImageIcon(getClass().getResource("/pink_ghost.png")).getImage();
        redGhostImage = new ImageIcon(getClass().getResource("/red_ghost.png")).getImage();

        pacmanUpImage = new ImageIcon(getClass().getResource("/pacman_up.png")).getImage();
        pacmanRightImage = new ImageIcon(getClass().getResource("/pacman_right.png")).getImage();
        pacmanDownImage = new ImageIcon(getClass().getResource("/pacman_down.png")).getImage();
        pacmanLeftImage = new ImageIcon(getClass().getResource("/pacman_left.png")).getImage();
    }

    public void loadMap() {
        walls = new HashSet<>();
        foods = new HashSet<>();
        ghosts = new HashSet<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                char tileMapChar = tileMap[r].charAt(c);
                int x = c * tilesize;
                int y = r * tilesize;

                switch (tileMapChar) {
                    case 'X':
                        Block wall = new Block(x, y, tilesize, tilesize, wallImage);
                        walls.add(wall);
                        break;
                    case 'b':
                        Block blueGhost = new Block(x, y, tilesize, tilesize, blueGhostImage);
                        ghosts.add(blueGhost);
                        break;
                    case 'r':
                        Block redGhost = new Block(x, y, tilesize, tilesize, redGhostImage);
                        ghosts.add(redGhost);
                        break;
                    case 'p':
                        Block pinkGhost = new Block(x, y, tilesize, tilesize, pinkGhostImage);
                        ghosts.add(pinkGhost);
                        break;
                    case 'o':
                        Block orangeGhost = new Block(x, y, tilesize, tilesize, orangeGhostImage);
                        ghosts.add(orangeGhost);
                        break;
                    case 'P':
                        pacman = new Block(x, y, tilesize, tilesize, pacmanRightImage);
                        break;
                    case ' ':
                        Block food = new Block(x + 14, y + 14, 4, 4, null);
                        foods.add(food);
                        break;
                    case 'O':
                        break;
                    default:
                        System.out.printf("unrecognized symbol '%s' in tilemap%n", tileMapChar);
                }
            }
        }
    }

    public void setInitialGhostDirections() {
        for (Block ghost : ghosts) {
            ghost.updateDirection(Direction.values()[random.nextInt(4)]);
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        g.drawImage(pacman.image, pacman.position.x, pacman.position.y, pacman.width, pacman.height, null);

        for (Block wall : walls) {
            g.drawImage(wall.image, wall.position.x, wall.position.y, wall.width, wall.height, null);
        }

        for (Block ghost : ghosts) {
            g.drawImage(ghost.image, ghost.position.x, ghost.position.y, ghost.width, ghost.height, null);
        }

        g.setColor(Color.WHITE);
        for (Block food : foods) {
            g.fillRect(food.position.x, food.position.y, food.width, food.height);
        }

        if (gameOver || levelFinished) {
            int halfWidth = (boardWidth / 2) - 64;
            int halfHeight = boardHeight / 2;
            g.setFont(new Font("Arial", Font.BOLD, 24));
            if (gameOver) {
                g.drawString("GAME OVER", halfWidth, halfHeight);
                g.drawString("Final Score", halfWidth, halfHeight + 32);
                g.drawString(String.valueOf(score), halfWidth, halfHeight + 64);
                g.drawString("Press any key to restart", halfWidth - 64, halfHeight + 96);
            }
            if (levelFinished) {
                g.drawString("YOU WIN", halfWidth, halfHeight);
                g.drawString("Press any key to continue", halfWidth - 96, halfHeight + 32);
                g.drawString("to the next level", halfWidth - 32, halfHeight + 64);
            }
        } else {
            g.setFont(new Font("Arial", Font.PLAIN, 18));
            g.drawString(String.format("Lives: %d", lives), boardWidth - 96, 16);
            g.drawString(String.format("Score: %d", score), 16, 16);
        }
    }

    public void move() {
        pacman.position = pacman.position.add(pacman.velocity);

        for (Block wall : walls) {
            if (checkCollision(pacman, wall)) {
                pacman.position = pacman.position.subtract(pacman.velocity);
                break;
            }
        }

        for (Block ghost : ghosts) {
            if (checkCollision(ghost, pacman)) {
                lives -= 1;
                if (lives == 0) {
                    gameOver = true;
                    return;
                }
                resetPositions();
            }
            // if the ghost is stuck on the long hallway, try to go up
            if (ghost.position.y == tilesize * 9 && ghost.direction != Direction.UP && ghost.direction != Direction.DOWN) {
                Direction prevDirection = ghost.direction;
                ghost.updateDirection(Direction.UP);
                ghost.position = ghost.position.add(ghost.velocity);
                // check that it's a valid direction
                for (Block wall : walls) {
                    if (checkCollision(ghost, wall)) {
                        ghost.position = ghost.position.subtract(ghost.velocity);
                        ghost.updateDirection(prevDirection);
                    }
                }
            }
            ghost.position = ghost.position.add(ghost.velocity);
            for (Block wall : walls) {
                if (checkCollision(ghost, wall) || ghost.position.x <= 0 || ghost.position.x + ghost.width >= boardWidth) {
                    ghost.position = ghost.position.subtract(ghost.velocity);
                    ghost.updateDirection(Direction.values()[random.nextInt(4)]);
                }
            }
        }

        Block foodEaten = null;
        for (Block food : foods) {
            if (checkCollision(pacman, food)) {
                score += 10;
                foodEaten = food;
            }
        }
        foods.remove(foodEaten);

        if (foods.isEmpty()) {
            levelFinished = true;
        }
    }

    // collision between AABBs
    public boolean checkCollision(Block a, Block b) {
        boolean collisionX = a.position.x + a.width > b.position.x && b.position.x + b.width > a.position.x;
        boolean collisionY = a.position.y + a.height > b.position.y && b.position.y + b.height > a.position.y;

        return collisionX && collisionY;
    }

    public void updatePacmanImage() {
        switch (pacman.direction) {
            case Direction.UP:
                pacman.image = pacmanUpImage;
                break;
            case Direction.DOWN:
                pacman.image = pacmanDownImage;
                break;
            case Direction.LEFT:
                pacman.image = pacmanLeftImage;
                break;
            case Direction.RIGHT:
                pacman.image = pacmanRightImage;
                break;
        }
    }

    public void resetPositions() {
        pacman.reset();
        pacman.image = pacmanRightImage;
        for (Block ghost : ghosts) {
            ghost.reset();
        }
        setInitialGhostDirections();
    }

    public void resetGame() {
        resetPositions();
        score = 0;
        lives = 3;
        gameOver = false;
        gameLoop.start();
    }

    public void nextLevel() {
        loadMap();
        levelFinished = false;
        gameLoop.start();
    }

    // update function, called by the gameLoop Timer
    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        move();
        repaint();
        if (gameOver || levelFinished) {
            gameLoop.stop();
        }
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {}

    @Override
    public void keyPressed(KeyEvent keyEvent) {}

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (gameOver) {
            resetGame();
            return;
        }
        if (levelFinished) {
            nextLevel();
            return;
        }

        Direction prevDirection = pacman.direction;

        switch (keyEvent.getKeyCode()) {
            case KeyEvent.VK_UP:
                if (pacman.direction == Direction.UP) return;
                pacman.updateDirection(Direction.UP);
                break;
            case KeyEvent.VK_DOWN:
                if (pacman.direction == Direction.DOWN) return;
                pacman.updateDirection(Direction.DOWN);
                break;
            case KeyEvent.VK_LEFT:
                if (pacman.direction == Direction.LEFT) return;
                pacman.updateDirection(Direction.LEFT);
                break;
            case KeyEvent.VK_RIGHT:
                if (pacman.direction == Direction.RIGHT) return;
                pacman.updateDirection(Direction.RIGHT);
                break;
        }

        pacman.position = pacman.position.add(pacman.velocity);
        for (Block wall : walls) {
            if (checkCollision(pacman, wall)) {
                pacman.position = pacman.position.subtract(pacman.velocity);
                pacman.updateDirection(prevDirection);
                break;
            }
        }

        updatePacmanImage();
    }
}
