## Coding Exercise 048: Implementing the ISaveable Interface: Storing & Retrieving Player & Monster Data


```java



import java.util.List; 
import java.util.ArrayList; 


public class Player implements ISaveable {
    // write code here
    private String name; 
    private String weapon; 
    private int hitPoints; 
    private int strength; 
    
    public Player(String name, int hitPoints, int strength) {
        this.name = name; 
        this.hitPoints = hitPoints; 
        this.strength = strength; 
        this.weapon = "Sword"; 
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name; 
    }
    
    public String getWeapon(){
        return weapon; 
    }
    
    public void setWeapon(String weapon) {
        this.weapon = weapon; 
    }
    
    public int getHitPoints() {
        return hitPoints; 
    }
    
    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints; 
    }
    
    public int getStrength() {
        return strength;
    }
    
    public void setStrength(int strength) {
        this.strength = strength; 
    }
    
    public List<String> write() {
        
        List<String> values = new ArrayList<String>();
        values.add(0, name);
        values.add(1, "" + hitPoints);
        values.add(2, "" + strength);
        values.add(3, weapon);
        return values;
    }
    
    public void read(List<String> list) {
        if(list == null || list.size() <= 0 ) return ;
        var itr = list.iterator(); 
        name = itr.next(); 
        hitPoints = Integer.parseInt(itr.next()); 
        strength = Integer.parseInt(itr.next());
        weapon = itr.next(); 
    }
    
    @Override 
    public String toString() {
        return "Player{name='%s', hitPoints=%d, strength=%d, weapon='%s'}".formatted(name, hitPoints, strength, weapon);
    }
}

import java.util.List; 
import java.util.ArrayList;


public class Monster implements ISaveable {
    // write code here
    private String name;
    private int hitPoints;
    private int strength;

    public Monster(String name, int hitPoints, int strength) {
        this.name = name;
        this.hitPoints = hitPoints;
        this.strength = strength;
    }

    public String getName() {
        return name;
    }

    public int getHitPoints() {
        return hitPoints;
    }


    public int getStrength() {
        return strength;
    }


    public List<String> write() {

        List<String> values = new ArrayList<String>();
        values.add(0, name);
        values.add(1, "" + hitPoints);
        values.add(2, "" + strength);
        return values;
    }

    public void read(List<String> list) {
        if(list == null || list.size() <= 0 ) return ;
        var itr = list.iterator();
        name = itr.next();
        hitPoints = Integer.parseInt(itr.next());
        strength = Integer.parseInt(itr.next());
    }

    @Override
    public String toString() {
        return "Monster{name='%s', hitPoints=%d, strength=%d}".formatted(name, hitPoints, strength);
    }
}


import java.util.List;


public interface ISaveable {
    // write code here
    List<String> write();
    void read(List<String> list);
}
```
