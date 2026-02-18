package org.example;

import java.awt.*;
import java.util.HashSet;
import javax.swing.*;

public class Game extends JPanel {
    private int tilesize = 32;
    private int rows = 21;
    private int columns = 19;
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
    private String[] tileMap = {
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

    Game() {
        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.BLACK);

        wallImage = new ImageIcon(getClass().getResource("/wall.png")).getImage();
        blueGhostImage = new ImageIcon(getClass().getResource("/blue_ghost.png")).getImage();
        orangeGhostImage = new ImageIcon(getClass().getResource("/orange_ghost.png")).getImage();
        pinkGhostImage = new ImageIcon(getClass().getResource("/pink_ghost.png")).getImage();
        redGhostImage = new ImageIcon(getClass().getResource("/red_ghost.png")).getImage();

        pacmanUpImage = new ImageIcon(getClass().getResource("/pacman_up.png")).getImage();
        pacmanRightImage = new ImageIcon(getClass().getResource("/pacman_right.png")).getImage();
        pacmanDownImage = new ImageIcon(getClass().getResource("/pacman_down.png")).getImage();
        pacmanLeftImage = new ImageIcon(getClass().getResource("/pacman_left.png")).getImage();

        loadMap();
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
                        pacman = new Block(x, y, tilesize, tilesize, pacmanLeftImage);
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

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        g.drawImage(pacman.image, pacman.x, pacman.y, pacman.width, pacman.height, null);

        for (Block wall : walls) {
            g.drawImage(wall.image, wall.x, wall.y, wall.width, wall.height, null);
        }

        for (Block ghost : ghosts) {
            g.drawImage(ghost.image, ghost.x, ghost.y, ghost.width, ghost.height, null);
        }

        g.setColor(Color.WHITE);
        for (Block food : foods) {
            g.fillRect(food.x, food.y, food.width, food.height);
        }
    }
}
