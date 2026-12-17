package dev.lpa.pirate;

import java.util.ArrayList;
import java.util.List;

public enum Weapon {

    KNIFE(0, 10),
    AXE(0, 30),
    MACHETE(1, 40),
    PISTOL(1,50);

    private final int minLevel;
    private final int hitPoints;

    Weapon(int minLevel, int hitPoints) {
        this.minLevel = minLevel;
        this.hitPoints = hitPoints;
    }

    public int getMinLevel() {
        return minLevel;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public static Weapon getWeaponByChar(char firstInitial) {
        for (Weapon weapon : values()) {
            if(weapon.name().charAt(0) == firstInitial) {
                return weapon;
            }
        }
        return values()[0];
    }

    public static List<Weapon> getWeaponByLevel(int levelOfPlay) {

        List<Weapon> weapons = new ArrayList<>();
        weapons.removeIf(w -> w.minLevel > levelOfPlay);
        return weapons;
    }
}
