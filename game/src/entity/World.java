package entity;

import java.util.List;

public class World {
    public static int WIDTH = 6;
    public static int HEIGHT = 6;

    public World(int width, int height) {
        WIDTH = width;
        HEIGHT = height;
    }

    public static void drawMap(List<Entity> entities) {
        for (int y = 1; y <= HEIGHT; y++) {
            System.out.print("|");

            for (int x = 1; x <= WIDTH; x++) {
                if (y == 1 || y == HEIGHT) {
                    System.out.print("-");
                } else {
                    char symbol = ' ';

                    for (Entity e : entities) {
                        if (x == e.xCoord && y == e.yCoord) {
                            symbol = e.symbol;
                        }
                    }
                    System.out.printf(symbol + "");
                }
            }
            System.out.println("|");
        }
    }
}
