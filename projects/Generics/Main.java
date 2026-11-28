public class Main {



    public static void main(String[] args) {

        BaseballTeam pollies = new BaseballTeam(("philidilphia phillis"));
        BaseballTeam dura = new BaseballTeam("shabab dura");
        scoreResult(pollies, 5, dura, 3);

        var jonny = new BaseballPlayer("JOnny", "defence");
        var mohammad = new BaseballPlayer("Mohammad", "attacker");
        pollies.addTeamMember(jonny);
        dura.addTeamMember(mohammad);


        var yatta = new Team<Player>("yatta");
        yatta.addTeamMember(new BaseballPlayer("sameh", "defence"));

        yatta.listTeamMembers();

    }

    public static void scoreResult(BaseballTeam team1, int t1_score, BaseballTeam team2, int t2_score) {

        String message = team1.setScore(t1_score, t2_score);
        team2.setScore(t2_score, t1_score);
        System.out.printf("%s %s %s %n", team1, message, team2);
    }
}
