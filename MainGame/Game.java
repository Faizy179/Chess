package MainGame;
public class Game{
    Board board;
    Player Player1;
    Player Player2;
    public Game(int timeControl, String player1, String player2){
         this.board = new Board();
         Player1 = new Player(timeControl, player1);
         Player2 = new Player(timeControl, player2);
    }

    public void startGame(){
        this.board.createMainBoard();
        startClock();
    }
    public void startClock(){
        this.Player1.startTimer();
        this.Player2.startTimer();
    }
}