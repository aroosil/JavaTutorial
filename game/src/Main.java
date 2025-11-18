import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Vector;

import entity.Enemy;
import entity.Entity;
import entity.Player;
import entity.World;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        //        System.out.printf("Hello and welcome!");
        //

        Player player = new Player();
        Enemy enemy = new Enemy();

        List<Entity> entities = new ArrayList<>();
        entities.add(enemy);
        entities.add(player);

        World.drawMap(entities);

        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        while (!input.equals("exit")) {
            player.move(input);

            World.drawMap(entities);

            input = scanner.nextLine();
        }
    }


}