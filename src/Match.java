import java.util.ArrayList;
import java.util.Date;

public class Match {
    private String title;
    private Date date;
    private ArrayList<Player> players;
    private Player winner;

    public Match(String title, Date date, ArrayList<Player> players){
        this.title = title;
        this.date = date;
        this.players = players;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public Player getWinner() {
        return winner;
    }

    @Override
    public String toString() {
        return "Match{" +
                "title='" + title + '\'' +
                ", date=" + date +
                ", players=" + players +
                ", winner=" + winner +
                '}';
    }
}
