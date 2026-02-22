package org.example;

import java.awt.*;

public class Block {
    Vector position;
    int width;
    int height;
    Image image;

    Vector startPosition;

    Direction direction = Direction.UP;
    Vector velocity;

    private final int tilesize = 32;

    Block(int x, int y, int width, int height, Image image) {
        this.position = new Vector(x, y);
        this.width = width;
        this.height = height;
        this.image = image;
        this.startPosition = new Vector(x, y);
        this.velocity = new Vector(0, 0);
    }

    public void updateDirection(Direction direction) {
        this.direction = direction;
        updateVelocity();
    }

    public void updateVelocity() {
        int speed = tilesize / 4;
        switch (direction) {
            case Direction.UP:
                velocity = new Vector(0, -speed);
                break;
            case Direction.DOWN:
                velocity = new Vector(0, speed);
                break;
            case Direction.LEFT:
                velocity = new Vector(-speed, 0);
                break;
            case Direction.RIGHT:
                velocity = new Vector(speed, 0);
                break;
        }
    }

    public void reset() {
        position = startPosition;
        velocity = new Vector(0, 0);
    }
}
