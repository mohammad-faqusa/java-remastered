public class MethodChallenge {

    public static void main(String[] args) {
        int highScorePosition = calculateHighScorePosition(1500);
        displayHighScorePosition("Mohammad", highScorePosition);

        highScorePosition = calculateHighScorePosition(600);
        displayHighScorePosition("Bob", highScorePosition);

        highScorePosition = calculateHighScorePosition(400);
        displayHighScorePosition("sami", highScorePosition);

        highScorePosition = calculateHighScorePosition(50);
        displayHighScorePosition("ali", highScorePosition);
    }

    public static void displayHighScorePosition(String playerName, int position) {
        System.out.println(playerName + " managed to get into position " + position + " on the high score list");
    }

    public static int calculateHighScorePosition( int score) {
        if (score >= 1000) return 1 ;
        if(score >= 500) return 2;
        if(score >= 100) return 3;
        return 4;
    }

}
