import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // objs
        Player p1 = new Player("Tom", "tommy@mail.com", "TommyInnit", 4);
        Player p2 = new Player("Emilis", "emilis@mail.com", "Emka", 6);
        Player p3 = new Player("Garfield", "garfield123@mail.com", "Kruck", 5);


        Match m1 = new Match("First Match", new Date(), new ArrayList<>(List.of( p1, p2 )));
        Match m2 = new Match("Semi-final Match", new Date(), new ArrayList<>(List.of( p3, p1 )));
        Match m3 = new Match("Final Match", new Date(), new ArrayList<>(List.of( p3, p2 )));

        Tournament tournament = new Tournament("Minecraft Build Battle");

        // adding to the tournament
        tournament.addPlayer(p1);
        tournament.addPlayer(p2);
        tournament.addPlayer(p3);

        tournament.addMatch(m1);
        tournament.addMatch(m2);
        tournament.addMatch(m3);

        //toStrings
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println();
        System.out.println(m1);
        System.out.println(m2);
        System.out.println(m3);
        System.out.println();
        System.out.println(tournament);






    }
}