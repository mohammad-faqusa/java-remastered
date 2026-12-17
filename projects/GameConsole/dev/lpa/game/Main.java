package dev.lpa.game;

import dev.lpa.pirate.Pirate;
import dev.lpa.pirate.PirateGame;
import dev.lpa.pirate.Weapon;

public class Main {

    public static void main(String[] args) {

//        var console = new GameConsole<>(new ShooterGame("The Shootout Game"));
//
//        int playerIndex = console.addPlayer();
//
//        console.playGame(playerIndex);

        Weapon weapon = Weapon.getWeaponByChar('P');

        System.out.println("weapon = %s, hitPoints = %d , minLevel = %d".formatted(weapon, weapon.getHitPoints(), weapon.getMinLevel()));

        var list = Weapon.getWeaponByLevel(1);

        System.out.println(list);

        Pirate tim = new Pirate("Tim");
        System.out.println(tim);

        PirateGame.getTowns(0).forEach(System.out::println);
        System.out.println("------------------------------------------------------------------");
        PirateGame.getTowns(1).forEach(System.out::println);

        var console = new GameConsole<>(new PirateGame("The priate game"));
        int playerIndex = console.addPlayer();

        console.playGame(playerIndex);


    }
}
