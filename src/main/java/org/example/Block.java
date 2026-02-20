package org.example;

import java.awt.*;

public class Block {
    int x;
    int y;
    int width;
    int height;
    Image image;

    int startX;
    int startY;

    Direction direction = Direction.UP;
    int velocityX = 0;
    int velocityY = 0;

    private final int tilesize = 32;

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    Block(int x, int y, int width, int height, Image image) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.image = image;
        this.startX = x;
        this.startY = y;
    }

    public void updateDirection(Direction direction) {
        this.direction = direction;
        updateVelocity();
    }

    public void updateVelocity() {
        int velocity = tilesize / 4;
        switch (direction) {
            case Direction.UP:
                velocityX = 0;
                velocityY = -velocity;
                break;
            case Direction.DOWN:
                velocityX = 0;
                velocityY = velocity;
                break;
            case Direction.LEFT:
                velocityX = -velocity;
                velocityY = 0;
                break;
            case Direction.RIGHT:
                velocityX = velocity;
                velocityY = 0;
                break;
        }
    }
}
