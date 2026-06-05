package Pieces;

public class Bishop {
    private final String FILENAME_BLACK = "Black-Bishop.png";
    private final String FILENAME_WHITE = "White-Bishop.png";
    boolean isWhite;
    public Bishop(){
        this.isWhite = true;
    }
    public Bishop (boolean isWhite ){
        this.isWhite = isWhite;
    }

    
}
