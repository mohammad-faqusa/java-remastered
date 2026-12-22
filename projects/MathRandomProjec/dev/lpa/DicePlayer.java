package dev.lpa;

import java.util.*;

public class DicePlayer implements Player {

    private String name;
    private final List<Integer> currentDice = new ArrayList<>();
    private final Map<ScoredItem, Integer> scoreCard = new EnumMap<>(ScoredItem.class);

    public DicePlayer(String name) {
        this.name = name;
        for (ScoredItem item : ScoredItem.values()) {
            scoreCard.put(item, null);
        }
    }


    @Override
    public String name() {
        return name;
    }

    @Override
    public String toString() {
        return "DicePlayer{" +
                "name='" + name + '\'' +
                ", currentDice=" + currentDice +
                ", scoreCard=" + scoreCard +
                '}';
    }

    public void rollDice() {

        int randomCount = 5 - currentDice.size();

        var newDice = new Random()
                .ints(randomCount, 1, 7)
                .sorted()
                .boxed()
                .toList();

        currentDice.addAll(newDice);

        System.out.println("You're dice are: " + currentDice);

    }

    private boolean pickLosers() {
        String prompt = """
                 
                 Press Enter to Score. 
                 Type "ALL" to re-roll all the dice. 
                 List numbers (seperated by spaces) to re-roll selected dice 
                 
                 """;

        String userInput = GameConsole.getUserInput(prompt);

        if(userInput.isBlank()) {
            return true;
        }

        try {
            removeDice(userInput.split(" "));
        } catch (Exception e ) {
            e.printStackTrace(System.out);
            System.out.println("Bad input, Try again");
        }
        return false;
    }

    private  void removeDice(String[] selected) {

        if(selected.length == 1 && selected[0].contains("ALL")) {
            currentDice.clear();
        } else {
            for (String removed : selected) {
                currentDice.remove(Integer.valueOf(removed));
            }
            System.out.println("Keeping : " + currentDice);
        }
    }

    public boolean rollDiceAndSelect() {

        do{
            rollDice();
        } while(!pickLosers());

        return false;
    }
}
