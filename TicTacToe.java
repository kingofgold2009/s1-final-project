import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class TicTacToe extends JPanel implements MouseListener {
    private int xClick = -9999;
	private int yClick = -9999;
    private boolean won = false;
    private int turn = 0;

    ArrayList<Tile> squares = new ArrayList<Tile>();
    public TicTacToe () {
    
        JFrame myFrame = new JFrame();

        this.setPreferredSize(new Dimension(300, 300));

        myFrame.add (this);
        myFrame.pack();
this.initializeTiles();
        myFrame.setVisible(true);

        addMouseListener (this);
    
}
public void initializeTiles(){
    int tileCount = 9;
    int k = 0;
    while(k < tileCount){
        Tile aTileObject = new Tile(k, "");
        squares.add(aTileObject);
        k++;
    }
}

public void paintComponent(Graphics g){
    super.paintComponent(g);
	Graphics2D g2d = (Graphics2D) g;
         // Vertical lines
        g2d.drawLine(100, 0, 100, 300);
        g2d.drawLine(200, 0, 200, 300);

        // Horizontal lines
        g2d.drawLine(0, 100, 300, 100);
        g2d.drawLine(0, 200, 300, 200);
    

// Draw Xs and Os
    for (int i = 0; i < 9; i++) {

        int column = i % 3;
        int row = i / 3;

        int x = column * 100;
        int y = row * 100;
        if (squares.get(i).getState().equals("X")) {
            // Draw X
            g2d.drawLine(x + 20, y + 20, x + 80, y + 80);
            g2d.drawLine(x + 80, y + 20, x + 20, y + 80);
        }
        else if (squares.get(i).getState().equals("O")) {
            // Draw O
            g2d.drawOval(x + 20, y + 20, 60, 60);
        }
    }
}

public void mouseClicked(MouseEvent e) {
    if(!won){
        this.xClick = e.getX();
		this.yClick = e.getY();

        int column = xClick / 100;
        int row = yClick / 100;

        int index = row*3 + column;

        if(turn % 2 == 0){
        if(squares.get(index).getState().equals("")){
            turn++;
            squares.get(index).setState("O");
            repaint();
            if (
    (squares.get(0).getState().equals("O") && squares.get(1).getState().equals("O") && squares.get(2).getState().equals("O")) ||

    (squares.get(3).getState().equals("O") && squares.get(4).getState().equals("O") && squares.get(5).getState().equals("O")) ||

    (squares.get(6).getState().equals("O") && squares.get(7).getState().equals("O") && squares.get(8).getState().equals("O")) ||

    (squares.get(0).getState().equals("O") && squares.get(3).getState().equals("O") && squares.get(6).getState().equals("O")) ||

    (squares.get(1).getState().equals("O") && squares.get(4).getState().equals("O") && squares.get(7).getState().equals("O")) ||

    (squares.get(2).getState().equals("O") && squares.get(5).getState().equals("O") && squares.get(8).getState().equals("O")) ||

    (squares.get(0).getState().equals("O") && squares.get(4).getState().equals("O") && squares.get(8).getState().equals("O")) ||

    (squares.get(2).getState().equals("O") && squares.get(4).getState().equals("O") && squares.get(6).getState().equals("O"))
    ) {
    System.out.println("O wins!");
    won = true;
    }
        }
        }
        else if((squares.get(0).getState().equals("X") || squares.get(0).getState().equals("O")) && (squares.get(1).getState().equals("X") || squares.get(1).getState().equals("O")) &&
            (squares.get(2).getState().equals("X") || squares.get(2).getState().equals("O")) && (squares.get(3).getState().equals("X") || squares.get(3).getState().equals("O")) &&
            (squares.get(4).getState().equals("X") || squares.get(4).getState().equals("O")) && (squares.get(5).getState().equals("X") || squares.get(5).getState().equals("O")) &&
            (squares.get(6).getState().equals("X") || squares.get(6).getState().equals("O")) && (squares.get(7).getState().equals("X") || squares.get(7).getState().equals("O")) &&
            (squares.get(8).getState().equals("X") || squares.get(8).getState().equals("O"))){
                System.out.println("Draw!");
                won = true;
            }
        else{
            if(squares.get(index).getState().equals("")){
                turn++;
            squares.get(index).setState("X");
                repaint();
                if (
    (squares.get(0).getState().equals("X") && squares.get(1).getState().equals("X") && squares.get(2).getState().equals("X")) ||

    (squares.get(3).getState().equals("X") && squares.get(4).getState().equals("X") && squares.get(5).getState().equals("X")) ||

    (squares.get(6).getState().equals("X") && squares.get(7).getState().equals("X") && squares.get(8).getState().equals("X")) ||

    (squares.get(0).getState().equals("X") && squares.get(3).getState().equals("X") && squares.get(6).getState().equals("X")) ||

    (squares.get(1).getState().equals("X") && squares.get(4).getState().equals("X") && squares.get(7).getState().equals("X")) ||

    (squares.get(2).getState().equals("X") && squares.get(5).getState().equals("X") && squares.get(8).getState().equals("X")) ||

    (squares.get(0).getState().equals("X") && squares.get(4).getState().equals("X") && squares.get(8).getState().equals("X")) ||

    (squares.get(2).getState().equals("X") && squares.get(4).getState().equals("X") && squares.get(6).getState().equals("X"))
) {
    System.out.println("X wins!");
    won = true;
}
    }
}
    }

}


public void mousePressed(MouseEvent e) {

}

public void mouseReleased(MouseEvent e) {

}

public void mouseEntered(MouseEvent e) {

}

public void mouseExited(MouseEvent e) {

}




}
