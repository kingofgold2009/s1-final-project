import java.awt.*;
public class Tile {
    private int position;
    private String state;

    public Tile(int position, String state){
        this.position = position;
        this.state = state;
    }

    public void setState(String state){
    this.state = state;
    }

    public String getState(){
    return state;
    }

}
