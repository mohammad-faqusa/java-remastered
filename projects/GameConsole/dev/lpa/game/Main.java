package dev.lpa.game;

import dev.lpa.pirate.Pirate;
import dev.lpa.pirate.PirateGame;
import dev.lpa.pirate.Weapon;

public class Main {

    public static void main(String[] args) {

//        var console = new GameConsole<>(new ShooterGame("The Shootout Game"));
//
//        int playerIndex = console.addPlayer();
//        console.playGame(playerIndex);

        Weapon weapon = Weapon.getWeaponByChar('p');

        var list = Weapon.getWeaponsBeLevel(1);

        list.forEach(System.out::println);

        Pirate mohammad = new Pirate("mohammad");
        System.out.println(mohammad);

        PirateGame pirateGame = new PirateGame("captin jack sparrow");

        PirateGame.getTowns(1).forEach(System.out::println);



    }
}
