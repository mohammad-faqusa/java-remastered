public class Main {

    public static void main(String[] args) {

        Player player = new Player();

        player.name = "Mohammad";
        player.health = 20;
        player.weapon = "Sword";

        int damage = 10;
        player.loseHealth(damage);
        System.out.println("Remaining health = " + player.healthRemaining());

        player.loseHealth(11);
        System.out.println("Remaining health = " + player.healthRemaining());

        player.health = 100 ; // accessing directly is wrong, so we need to encapsulate


        EnhancedPlayer mohammad = new EnhancedPlayer("mohammad");
        System.out.println("Initial health is " + mohammad.healthRemaining());

        EnhancedPlayer tim = new EnhancedPlayer("Tim", 200, "Sword");

        System.out.println("Initial health is " + tim.healthRemaining());
    }
}
