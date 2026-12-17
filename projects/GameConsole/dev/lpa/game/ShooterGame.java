package dev.lpa.game;

import java.util.LinkedHashMap;
import java.util.Map;

public  final class ShooterGame extends Game<Shooter> {
    public ShooterGame(String gameName) {
        super(gameName);
    }

    @Override
    public Shooter createNewPlayer(String name) {
        return new Shooter(name);
    }

    @Override
    public Map<Character, GameAction> getGameActions(int playerIndex) {

        var map = new LinkedHashMap<>(Map.of(
                'F', new GameAction('F', "Fidn prize", this::findPrize),
                'S', new GameAction('S', "use your gone", this::useWeapon)
        ));

        map.putAll(getStandardActions());

        return map;
    }

    private boolean useWeapon(Integer playerIndex) {
        return getPlayer(playerIndex).useWeapon("pistol");
    }

    private boolean findPrize(Integer playerIndex) {
        return getPlayer(playerIndex).findPrize();
    }


}
