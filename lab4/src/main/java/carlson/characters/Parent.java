package carlson.characters;

import carlson.enums.Mood;
import carlson.enums.ParentRole;
import carlson.enums.Position;
import carlson.exception.SecretExposedException;
import carlson.world.Secret;
import java.util.Objects;
import java.util.Random;

public class Parent extends Character {
    private static final Random RANDOM = new Random();

    private final ParentRole role;
    private int fear;

    public Parent(String name, ParentRole role, int fear) {
        super(name, Mood.CALM, Position.FLOOR);
        this.role = role;
        this.fear = fear;
    }

    public ParentRole getRole() {
        return role;
    }

    public int getFear() {
        return fear;
    }

    // Родители боятся не за Карлсона, а за свой покой
    public void fearForPeace() {
        fear += 1 + RANDOM.nextInt(3);
        setMood(fear > 5 ? Mood.SCARED : Mood.WORRIED);
        System.out.println(role.getText() + " боится за свой покой, страх: " + fear);
    }

    // Чем сильнее страх, тем скорее всего, что родитель проговорится
    public void hideSecret(Secret secret) throws SecretExposedException {
        System.out.println(role.getText() + " пытается скрыть существование Карлсона");
        if (RANDOM.nextInt(10) < fear) {
            secret.addWitness();
        } else {
            System.out.println("Скрыть удалось");
        }
    }

    @Override
    public void reactTo(Threat threat) {
        System.out.println(role.getText() + " слышит угрозу: " + threat.type().getText());
        fearForPeace();
        if (threat.isCritical()) {
            fear += 2;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        return role == ((Parent) o).role;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), role);
    }

    @Override
    public String toString() {
        return super.toString() + "{role=" + role + ", fear=" + fear + "}";
    }
}