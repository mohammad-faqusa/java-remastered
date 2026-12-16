package dev.lpa;


//class SpeicialGameAction extends GameAction; // cannot inherit record
//class SpeicialGameAction extends Weapon; // cannot inherit enum

import dev.lpa.game.Game;
import dev.lpa.game.GameConsole;
import dev.lpa.game.Player;
import dev.lpa.pirate.PirateGame;

class SpeicalGameConsole<T extends Game<? extends Player>> extends GameConsole<Game<? extends Player>> {

    public SpeicalGameConsole(Game<? extends Player> game) {
        super(game);
    }
}
public class MainFinal {

    public static void main(String[] args) {



        SpeicalGameConsole<PirateGame> game = new SpeicalGameConsole<>(new PirateGame("priate game"));


    }
}
