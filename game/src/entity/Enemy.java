package entity;

public class Enemy extends Entity {
    public Enemy() {
        xCoord = (int) (Math.random() * 5) + 1;
        yCoord = (int) (Math.random() * 3) + 2;
        symbol = 'z';
        health = 5.0;
    }
}
