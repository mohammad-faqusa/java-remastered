package dev.lpa.pirate;

public enum Loot {

    SELVER(10),
    GOLD(125),
    PERAL(250),
    GOLD_BAR(500);

    private final int worth;

    Loot(int worth) {
        this.worth = worth;
    }

    public int getWorth() {
        return worth;
    }
}
