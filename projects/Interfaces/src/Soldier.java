public class Soldier implements Defensive{

    @Override
    public Armor advanceArmor(Armor currentArmor) {
        Armor next =  Defensive.super.advanceArmor(currentArmor);
        System.out.println("upgrading the soldier from " + currentArmor + " to " + next);
        return next;
    }


}
