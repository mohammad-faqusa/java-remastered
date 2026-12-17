package dev.lpa.game;

import java.util.LinkedHashMap;
import java.util.Map;

public non-sealed class ShooterGame extends Game<Shooter> {

    public ShooterGame(String gameName) {
        super(gameName);
        var map = new LinkedHashMap<>(Map.of(
                'F', new GameAction('F', "Find price", this::findPrize),
                'S', new GameAction('S', "use your gone ", this::useWeapon)
        ));
        standardActions.putAll(map);
    }

    @Override
    public Shooter createNewPlayer(String name) {
        return new Shooter(name );
    }

    @Override
    public Map<Character, GameAction> getGameActions(int playerIndex) {
        return standardActions;
    }

    public boolean findPrize(int playerIndex) {
        return getPlayer(playerIndex).findPrize();
    }

    public boolean useWeapon(int playerIndex) {
        return getPlayer(playerIndex).useWeapon("pistol");
    }
}
