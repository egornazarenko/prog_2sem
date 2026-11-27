package carlson;

import carlson.characters.Carlson;
import carlson.characters.Kid;
import carlson.characters.Parent;
import carlson.enums.ParentRole;
import carlson.items.Lamp;
import carlson.items.StartButton;
import carlson.items.Stomach;
import carlson.world.Room;
import carlson.world.Secret;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        Stomach stomach;
        try {
            stomach = new Stomach(random.nextInt(100) - 5, new StartButton());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage() + ". Берём талию 90");
            stomach = new Stomach(90, new StartButton());
        }

        Lamp lamp = new Lamp(random.nextInt(10) < 8, 20 + random.nextInt(80));
        Carlson carlson = new Carlson("Карлсон", random.nextInt(10) == 0, stomach, lamp);
        Kid kid = new Kid("Малыш", 2 + random.nextInt(6));
        Parent mother = new Parent("Мама", ParentRole.MOTHER, 1 + random.nextInt(4));
        Parent father = new Parent("Папа", ParentRole.FATHER, 1 + random.nextInt(4));

        Room room = new Room(new Secret());
        room.addCharacter(carlson);
        room.addCharacter(kid);
        room.addCharacter(mother);
        room.addCharacter(father);
        room.addItem(lamp);

        room.runScenario();
    }
}