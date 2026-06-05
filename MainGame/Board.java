package MainGame;
import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.*;
public class Board extends JFrame{
     
        private final static Color darkSquare = new Color(255, 233, 197);
        private final static Color backgroundColor = new Color(0, 0, 0);
        private final static Color lightSquare = new Color (150,77,34);
        private ImageIcon image;
        private JLabel label;
        private final String LOGO = "ChessPiece.jpg";
        public Board(){
            label = new JLabel();
            this.setLayout(new GridLayout(8,8));
            this.setSize(1150,1200);
            this.image = new ImageIcon(LOGO);
            this.setIconImage(image.getImage());//change frame icon
            this.setVisible(true);
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          
            this.setTitle("Chess");
        }
        
    
    public boolean isOccupied(int x, int y){
        return false;
    }
    public void addLabel(JLabel label){
        this.add(label);
    }
    public void setBackgroundColor(Color color){
        this.getContentPane().setBackground(color);
    }
    public void refresh(){
            this.revalidate();
            this.repaint();
    }
    public  void createMainBoard(){
    int COLUMN = 8;
        for (int i = 0; i < COLUMN; i++){
            for (int j = 0; j < COLUMN; j++){
                JPanel square = new JPanel();
                if((i + j ) % 2 ==  0){
                    square.setBackground(lightSquare);
                }
                else{
                    square.setBackground(darkSquare);
                }
                this.add(square);
            }

        }

    refresh();
    }   
}
