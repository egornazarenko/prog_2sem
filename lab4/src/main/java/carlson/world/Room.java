package carlson.world;

import carlson.characters.Carlson;
import carlson.characters.Character;
import carlson.characters.Kid;
import carlson.characters.Parent;
import carlson.characters.Threat;
import carlson.enums.ThreatType;
import carlson.exception.FlightException;
import carlson.exception.NotEnginedException;
import carlson.exception.SecretExposedException;
import carlson.items.Item;
import carlson.items.Lamp;
import java.util.ArrayList;
import java.util.Random;

public class Room {
    private static final Random RANDOM = new Random();

    private final ArrayList<Character> characters = new ArrayList<>();
    private final ArrayList<Item> items = new ArrayList<>();
    private final Secret secret;

    public Room(Secret secret) {
        this.secret = secret;
    }

    public void addCharacter(Character character) {
        characters.add(character);
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void runScenario() {
        Carlson carlson = null;
        Kid kid = null;
        Lamp lamp = null;
        ArrayList<Parent> parents = new ArrayList<>();

        for (Character c : characters) {
            if (c instanceof Carlson cl) {
                carlson = cl;
            } else if (c instanceof Kid k) {
                kid = k;
            } else if (c instanceof Parent p) {
                parents.add(p);
            }
        }
        for (Item i : items) {
            if (i instanceof Lamp l) {
                lamp = l;
            }
        }
        if (carlson == null || kid == null || lamp == null || parents.isEmpty()) {
            throw new IllegalStateException("В комнате не хватает участников сценария");
        }

        flightPhase(carlson, lamp);
        threatPhase(parents);
        secretPhase(parents);

        if (carlson.isFlying()) {
            carlson.land();
        }
        System.out.println(kid.isResolved()
                ? kid.getName() + " спокоен: Карлсону всерьёз ничего не угрожает"
                : kid.getName() + " так и не успокоился");
    }

    private void flightPhase(Carlson carlson, Lamp lamp) {
        System.out.println("   Карлсон переполнен чувствами  ");
        try {
            if (RANDOM.nextInt(10) < 8) {
                carlson.pressStart();
            } else {
                System.out.println(carlson.getName() + " забыл нажать кнопку");
            }
            carlson.takeOff();
            carlson.shout();
            carlson.circleAround(lamp);
        } catch (NotEnginedException e) {
            System.out.println("Взлёт не удался: " + e.getMessage());
        } catch (FlightException e) {
            System.out.println("Взлёт не удался: " + e.getMessage());
        }
    }

    private void threatPhase(ArrayList<Parent> parents) {
        System.out.println("   Над Карлсоном нависла угроза  ");
        ThreatType[] types = ThreatType.values();
        ThreatType type = types[RANDOM.nextInt(types.length)];
        Parent source = parents.get(RANDOM.nextInt(parents.size()));
        Threat threat = new Threat(type, RANDOM.nextInt(11), source);

        for (Character c : characters) {
            if (!(c instanceof Kid)) {
                c.reactTo(threat);
            }
        }
        for (Character c : characters) {
            if (c instanceof Kid) {
                c.reactTo(threat);
            }
        }
    }

    private void secretPhase(ArrayList<Parent> parents) {
        System.out.println("    Родители скрывают Карлсона  ");
        try {
            for (Parent p : parents) {
                p.hideSecret(secret);
            }
            System.out.println("Существование Карлсона скрыть удалось");
        } catch (SecretExposedException e) {
            System.out.println(e.getMessage());
            System.out.println("Теперь скрывать Карлсона уже не удастся");
        }
    }
}