public class EnhancedPlayer {

    private String fullName;
    private int healthPercentage;
    private String weapon;

    public EnhancedPlayer(String fullName, int healthPercentage, String weapon) {
        this.fullName = fullName;
        healthPercentage = Math.max(1 , healthPercentage);
        this.healthPercentage = Math.min(100 , healthPercentage);
        this.weapon = weapon;
    }

    public EnhancedPlayer(String fullName) {
        this(fullName, 100, "Sword");
    }

    public void loseHealth(int damage) {
        healthPercentage = healthPercentage - damage;
        if(healthPercentage <= 0) {
            System.out.println("the player is knocked out from the game ");
            healthPercentage = 0;
        }
    }

    public int healthRemaining() {
        return healthPercentage;
    }

    public void restoreHealth(int extraHealth) {
        healthPercentage += extraHealth;
        if(healthPercentage >= 100) {
            System.out.println("Playere ressotred to 100%");
            healthPercentage = 100;
        }
    }
}
