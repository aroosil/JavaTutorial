package entity;

public class Player extends Entity {
    public Player() {
        xCoord = (int) (Math.random() * World.WIDTH) + 1;
        yCoord = (int) (Math.random() * World.HEIGHT - 2) + 2;
        symbol = 'x';
        health = 5.0;
    }

    public void move(String input) {
        switch (input) {
            case "w" -> yCoord -= 1;
            case "s" -> yCoord += 1;
            case "a" -> xCoord -= 1;
            case "d" -> xCoord += 1;
        }

        xCoord = Math.clamp(xCoord, 1, World.WIDTH);
        yCoord = Math.clamp(yCoord, 2, World.HEIGHT - 1);
    }
}
