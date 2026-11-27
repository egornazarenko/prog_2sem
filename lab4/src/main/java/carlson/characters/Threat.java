package carlson.characters;

import carlson.enums.ThreatType;

public record Threat(ThreatType type, int level, Character source) {

    public Threat {
        if (level < 0 || level > 10) {
            throw new IllegalArgumentException("Уровень угрозы должен быть от 0 до 10: " + level);
        }
    }

    public boolean isCritical() {
        return level >= 7;
    }
}