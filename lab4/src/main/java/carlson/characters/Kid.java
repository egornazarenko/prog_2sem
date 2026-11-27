package carlson.characters;

import carlson.enums.Mood;
import carlson.enums.Position;
import carlson.enums.ThreatType;
import java.util.Objects;

public class Kid extends Character {
    private int worry;
    private boolean resolved;

    public Kid(String name, int worry) {
        super(name, Mood.WORRIED, Position.FLOOR);
        this.worry = worry;
        this.resolved = false;
    }

    public int getWorry() {
        return worry;
    }

    public boolean isResolved() {
        return resolved;
    }

    // Малыш понимает, что родители боятся за свой покой
    public void realize(Parent parent) {
        System.out.println(getName() + " понял, что родители испугались не за Карлсона, а за свой покой");
        worry = Math.max(0, worry - 1);
    }

    public void decideToLetGo() {
        resolved = true;
        setMood(Mood.CALM);
        System.out.println(getName() + " решил махнуть на всё рукой");
    }

    @Override
    public void reactTo(Threat threat) {
        System.out.println(getName() + " слышит угрозу: " + threat.type().getText());
        if (threat.type() == ThreatType.ARREST_AS_SPY) {
            System.out.println("Ведь Карлсон на самом деле не шпион");
            worry = Math.max(0, worry - 2);
        } else {
            worry += threat.level() / 3;
        }
        if (threat.source() instanceof Parent parent && parent.getFear() >= 4) {
            realize(parent);
        }
        if (worry <= 3) {
            decideToLetGo();
        } else {
            setMood(Mood.WORRIED);
            System.out.println(getName() + " продолжает переживать, тревога: " + worry);
        }
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode());
    }

    @Override
    public String toString() {
        return super.toString() + "{worry=" + worry + ", resolved=" + resolved + "}";
    }
}