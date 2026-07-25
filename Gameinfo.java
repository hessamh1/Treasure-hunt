import java.io.Serializable;

public class Gameinfo implements Serializable {
    Player Player1, Player2;
    int Turn;
 public Gameinfo (Player player1, Player player2, int turn ){
     this.Player1 = player1;
     this.Player2 = player2;
     Turn = turn;

 }
 public Gameinfo(){

 }
    public Gameinfo(int turn) {
        Turn = turn;
    }

    public Gameinfo(Player player1) {
        Player1 = player1;
    }


    public int getTurn() {
        return Turn;
    }

    public void setTurn(int turn) {
        Turn = turn;
    }

    public Player getPlayer2() {
        return Player2;
    }

    public void setPlayer2(Player player2) {
        Player2 = player2;
    }

    public Player getPlayer1() {
        return Player1;
    }

    public void setPlayer1(Player player1) {
        Player1 = player1;
    }
}
