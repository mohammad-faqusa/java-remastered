public interface Defensive {


    default Armor advanceArmor(Armor currentArmor) {
        return currentArmor.next();
    }


}
