## 107 Encapsulation Essentials, Part 1: Data Hiding and Simplifying Interfaces

### why hide ? 
- make simpler 
- protect 
- decouple the published interface from the internal details  


### practice 
- create a project Encapsulation 


```mermaid

classDiagram
    class Player {
        name:String
        health:int
        weapon:String
        
        loseHealth(int damage)
        resotreHealth(int extraHealth)
        healthRemaining():int
        
    }
```

### defining the fields 
- it is a problem to define the access modifiers as public 
  - like name, health , etc 
- another reason is that the class it self is repsonsible for fields initialization , not the main code 

```java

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

    }
}

public class Player {

    public String name;
    public int health;
    public String weapon;


    public void loseHealth(int damage) {
        health = health - damage;
        if(health <= 0) {
            System.out.println("the player is knocked out from the game ");
            health = 0;
        }
    }

    public int healthRemaining() {
        return health;
    }

    public void restoreHealth(int extraHealth) {
        health += extraHealth;
        if(health >= 100) {
            System.out.println("Playere ressotred to 100%");
            health = 100;
        }
    }

}


```