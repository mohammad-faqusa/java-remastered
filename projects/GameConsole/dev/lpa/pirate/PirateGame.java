package dev.lpa.pirate;

import dev.lpa.game.Game;
import dev.lpa.game.GameAction;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PirateGame extends Game<Pirate> {


    private static final List<List<String>> levelMap;

    // -----------------------------------------------

    static {

        levelMap = new ArrayList<>();
        System.out.println("Loading data ....");
        loadData();

        if(levelMap.size() == 0) {
            throw new RuntimeException("Could not load data, try later");
        }
        System.out.println("Finished loading data");
    }


    public PirateGame(String gameName) {
        super(gameName);
    }

    @Override
    public Pirate createNewPlayer(String name) {
        return new Pirate(name);
    }

    @Override
    public Map<Character, GameAction> getGameActions(int playerIndex) {
        return Map.of();
    }

    private static void loadData() {
        // level 1 towns
        levelMap.add(new ArrayList<>(List.of(
                "bridgetown, Barbodos",
                "Fitts Village, Barbados",
                "Holetown, Barbados"
        )));

        // level 2 towns
        levelMap.add(new ArrayList<>(List.of(
                "Fortdefrance, martinique",
                "sainte-ann e, martinique",
                "le vauclin, martinique"

        )));


    }

    public static List<String> getTowns(int level) {
        if(level <= (levelMap.size() - 1)) {
            return levelMap.get(level);
        }
        return null;
    }

    private boolean useWeapon(int playerIndex) {
        return getPlayer(playerIndex).useWeapon();
    }

    @Override
    public boolean executeGameAction(int player, GameAction action) {

        getPlayer(player).setCurrentWeapon(Weapon.getWeaponByChar(action.key()));
        return super.executeGameAction(player, action);
    }


}
