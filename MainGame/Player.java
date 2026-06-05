package MainGame;
import java.util.Timer;
import java.util.TimerTask;

public class Player {
    private boolean won;
    private Timer timer;
    private int timeRemaining;
    private String playerName;
    private boolean isTurn;
    public Player(int timeControl,String playerName){
        this.playerName = playerName;
        won = false;
        isTurn = false;
        timer = new Timer();
        if (timeControl <= 0){
            throw new IllegalArgumentException("Can not have a negative time control");
        }
        else{
            this.timeRemaining = timeControl;
     }
    }
    public void startTimer(){
        this.timer = new Timer();
        TimerTask countdown = new TimerTask(){
            @Override
            public void run(){
                if (timeRemaining > 0){
                    if (isTurn){
                    timeRemaining --;
                    }
                    System.out.println(playerName + "s remaining Time: " + getFormattedTime()) ;
                }
                else{
                    won = false;
                }
            }
        };
        this.timer.scheduleAtFixedRate(countdown,1000,1000);
    }
    public String getFormattedTime(){
        int minutes, seconds;
        minutes =  this.timeRemaining/60;
        seconds = this.timeRemaining % 60;
        if (seconds < 10 && minutes > 10){
            return minutes + ":0"+seconds;
        }
        else if(seconds < 10 && minutes < 10){
            return "0" + minutes + ":0" + seconds;
        }
        else if (seconds > 10 && minutes < 10){
            return "0" + minutes + ":" + seconds;
        }
        else{
            return minutes + ":" + seconds;
        }
    }
    public void setIsTurn(boolean isTurn){
        this.isTurn = isTurn;
    }
}
