package MainGame;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Game game = new Game(600,"Player1","Player2");
        game.startGame();
        
    }
}
