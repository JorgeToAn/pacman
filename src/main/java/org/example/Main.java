package org.example;

import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        int tilesize = 32;
        int rows = 21;
        int columns = 19;
        int boardWidth = columns * tilesize;
        int boardHeight = rows * tilesize;

        JFrame frame = new JFrame("Pac-Man");
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Game game = new Game();
        frame.add(game);
        frame.pack();
        game.requestFocus();
        frame.setVisible(true);
    }
}