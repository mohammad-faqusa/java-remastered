package dev.lpa.pirate;

public enum Feature {

    ALLIGATOR(-45),
    ALOE(5),
    JELLYFISH(-10),
    PINAPPLE(10),
    SPRINT(25),
    SUN(-10);


    private final int healthPoints;

    Feature(int healthPoints) {
        this.healthPoints = healthPoints;
    }

    public int gethealthPoints() {
        return healthPoints;
    }
    }
