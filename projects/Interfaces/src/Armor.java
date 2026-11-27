public enum Armor {

    WOOD, IRON, GOLD;

    Armor next() {
        return Armor.values()[ordinal()+1 % Armor.values().length];
    }


}
