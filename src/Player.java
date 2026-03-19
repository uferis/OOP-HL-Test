public class Player extends Person{
    private String nickName;
    private int rankingPoints;

    public Player(String name, String email, String nickName, int rankingPts){
        super(name, email);
        this.nickName = nickName;
        rankingPoints = rankingPts;
    }

    public String getNickName() {
        return nickName;
    }

    public int getRankingPoints() {
        return rankingPoints;
    }

    @Override
    public String getRole() {
        return "[Role]";
    }

    @Override
    public String toString() {
        return "Player{" +
                super.toString() +
                "nickName='" + nickName + '\'' +
                ", rankingPoints=" + rankingPoints +
                '}';
    }
}
