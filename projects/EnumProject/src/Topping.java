public enum Topping {

    MILK,
    TOMATO,
    JUICE,
    EGG,
    YOGURT;

    public double getPrice() {
        return switch (this) {
            case MILK -> 1.5;
            case JUICE -> 2;
            case EGG -> 1;
            case YOGURT -> 1.25;
            case TOMATO -> 2;
            default -> 0;
        };
    }
}
