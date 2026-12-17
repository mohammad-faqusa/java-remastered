package dev.lpa.pirate;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public final class Pirate extends Combatant  {

    private final List<String> townsVisited = new LinkedList<>();
    private List<Loot> loot;
    private List<Combatant> opponents;
    private List<Feature> features;

    public Pirate(String name) {
        super(name, Map.of("level", 0, "townIndex", 0));
        visitTown();
    }

    // ----------------------------------------------------------







    boolean useWeapon() {

        System.out.println("Used the " + super.getCurrentWeapon());
        return visitNextTown();

    }

    @Override
    public String information() {
        var current = ((LinkedList<String>) townsVisited).getLast();
        String[] simpleNames = new String[townsVisited.size()];
        Arrays.setAll(simpleNames ,i -> townsVisited.get(i).split(",")[0]);
        return "-------> " + current +
                "\n" + super.information() +
                "\n\ttownsvisited= " + Arrays.toString(simpleNames);
    }

    boolean visitTown() {

        List<String> levelTowns = PirateGame.getTowns(value("level"));
        if(levelTowns == null ) return true;

        String town = levelTowns.get(value("townIndex"));
        if(town != null ) {
            townsVisited.add(town);
            return false;
        }
        return true;
    }

    private boolean visitNextTown() {

        int townIndex = value("townIndex");
        var towns = PirateGame.getTowns(value("level"));
        if(towns == null ) return true;
        if(townIndex >= (towns.size() -1)) {
            System.out.println("Leveling up! bonsue 500 points ");
            adjustValue("score" , 500);
            adjustValue("level" , 1);
            setValue("townIndex", 0);
        } else {
            System.out.println("saling to the next town ! bonuse : 50 points ");
            setValue("townIndex", 1);
            adjustValue("score" , 50);
        }
        return visitTown();
    }
}
