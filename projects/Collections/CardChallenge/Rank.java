public enum Rank {

    NONE, ONE_PAIR, THREE_OF_KIND, FULL_HOUSE, FOUR_OF_A_KIND;

    @Override
    public String toString() {
        return this.name().replace('_', ' ');
    }
}
