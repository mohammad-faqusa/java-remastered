package dev.lpa.game;

import dev.lpa.pirate.PirateGame;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public sealed abstract class SealedGame<T extends Player> permits  ShooterGame {

    private final String gameName;
    private final List<T> players = new ArrayList<>();
    protected Map<Character, GameAction> standardActions = null ;


    public SealedGame(String gameName) {
        this(gameName, null);
    }

    public SealedGame(String gameName, Map<Character, GameAction> standardActions) {
        this.gameName = gameName;
        var basicStandardActions = new LinkedHashMap<>(Map.of(
                'I', new GameAction('I', "Print Player info" , this::printPlayer),
                'Q', new GameAction('Q', "Quit Game", this::quitGame)

        ));
        if(standardActions == null) {
            this.standardActions = basicStandardActions;
        } else {
            basicStandardActions.putAll(standardActions);
            this.standardActions = basicStandardActions;
        }
    }

    public String getGameName() {
        return gameName;
    }

    public SealedGame(Map<Character, GameAction> standardActions) {
        this("general name game", standardActions);
    }

    public abstract T createNewPlayer(String name);
    public abstract Map<Character, GameAction> getGameActions(int playerIndex);


    final int addPlayer(String name) {
        T player = createNewPlayer(name);
        if(player != null ) {
            players.add(player);
            return players.size() - 1;
        }
        return -1;
    }

    protected final T getPlayer(int playerIndex) {
        return players.get(playerIndex);
    }

    public boolean executeGameAction(int player, GameAction action ) {
        return action.action().test(player);
    }

    public boolean printPlayer(int playerIndex) {

        Player player = players.get(playerIndex);
        System.out.println(player);
        return false;
    }

    public boolean quitGame(int playerIndex) {
        Player player = players.get(playerIndex);
        System.out.println("sorry to see you " + player);
        return false;
    }
}
