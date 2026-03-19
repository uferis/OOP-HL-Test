import java.awt.image.AreaAveragingScaleFilter;
import java.util.ArrayList;

public class Tournament {
    private String name;
    private ArrayList<Player> players = new ArrayList<>(); // Composition. This object is created inside, lifecycle depends on Tournament.
    private ArrayList<Match> matches = new ArrayList<>(); // Same

    public Tournament(String name){
        this.name = name;
    }

    // adders
    public void addPlayer(Player player){
        players.add(player);
    }
    public void addMatch(Match match){
        matches.add(match);
    }

    // getters
    public ArrayList<Match> getMatches() {
        return matches;
    }
    public ArrayList<Player> getPlayers() {
        return players;
    }

    @Override
    public String toString() {
        return "Tournament{" +
                "name='" + name + '\'' +
                ", players=" + players +
                ", matches=" + matches +
                '}';
    }
}
