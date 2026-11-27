package carlson.world;

import carlson.exception.SecretExposedException;

public class Secret {
    private static final int LIMIT = 2;

    private boolean hidden;
    private int witnesses;

    public Secret() {
        this.hidden = true;
        this.witnesses = 0;
    }

    public boolean isHidden() {
        return hidden;
    }

    public int getWitnesses() {
        return witnesses;
    }

    // Ещё кто-то узнал о Карлсоне, если узнали слишком многие, секрет раскрыт.
    public void addWitness() throws SecretExposedException {
        witnesses++;
        System.out.println("О Карлсоне узнал ещё кто-то, всего знают: " + witnesses);
        if (witnesses >= LIMIT) {
            expose();
        }
    }

    public void expose() throws SecretExposedException {
        hidden = false;
        throw new SecretExposedException(witnesses);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Secret secret = (Secret) o;
        return hidden == secret.hidden && witnesses == secret.witnesses;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(hidden, witnesses);
    }

    @Override
    public String toString() {
        return "Secret[hidden=" + hidden + ", witnesses=" + witnesses + "]";
    }
}