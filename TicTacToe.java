import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class TicTacToe extends JPanel implements MouseListener {
    private int xClick = -9999;
	private int yClick = -9999;
    private boolean won = false;
    private int turn = 0;

    ArrayList<String> squares = new ArrayList<String>();
    public TicTacToe () {
        //initializeTiles();








        for (int i = 0; i < 9; i++) {
        squares.add("");
        }
        JFrame myFrame = new JFrame();

        this.setPreferredSize(new Dimension(300, 300));

        myFrame.add (this);
        myFrame.pack();

        myFrame.setVisible(true);

        addMouseListener (this);
    
}
public void initializeTiles(){
    int tileCount = 8;
    int k = 0;
    while(k < tileCount){
        //Tile aTileObject = new Tile()
    }
}

public void paintComponent(Graphics g){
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
        if (squares.get(i).equals("x")) {
            // Draw X
            g2d.drawLine(x + 20, y + 20, x + 80, y + 80);
            g2d.drawLine(x + 80, y + 20, x + 20, y + 80);
        }
        else if (squares.get(i).equals("o")) {
            // Draw O
            g2d.drawOval(x + 20, y + 20, 60, 60);
        }
    }
}

public void mouseClicked(MouseEvent e) {
    turn++;
    while (won == false){
        this.xClick = e.getX();
		this.yClick = e.getY();

        int column = xClick / 100;
        int row = yClick / 100;

        int index = row*3 + column;

        if(turn % 2 == 0){
        if(squares.equals("")){
            squares.set(index, "o");
                repaint();
            if (
    (squares.get(0).equals("o") && squares.get(1).equals("x") && squares.get(2).equals("x")) ||

    (squares.get(3).equals("o") && squares.get(4).equals("x") && squares.get(5).equals("x")) ||

    (squares.get(6).equals("o") && squares.get(7).equals("x") && squares.get(8).equals("x")) ||

    (squares.get(0).equals("o") && squares.get(3).equals("x") && squares.get(6).equals("x")) ||

    (squares.get(1).equals("o") && squares.get(4).equals("x") && squares.get(7).equals("x")) ||

    (squares.get(2).equals("o") && squares.get(5).equals("x") && squares.get(8).equals("x")) ||

    (squares.get(0).equals("o") && squares.get(4).equals("x") && squares.get(8).equals("x")) ||

    (squares.get(2).equals("o") && squares.get(4).equals("x") && squares.get(6).equals("x"))
) {
    System.out.println("O wins!");
}
        }
        }
        else{
            if(squares.equals("")){
            squares.set(index, "x");
                repaint();
                if (
    (squares.get(0).equals("x") && squares.get(1).equals("x") && squares.get(2).equals("x")) ||

    (squares.get(3).equals("x") && squares.get(4).equals("x") && squares.get(5).equals("x")) ||

    (squares.get(6).equals("x") && squares.get(7).equals("x") && squares.get(8).equals("x")) ||

    (squares.get(0).equals("x") && squares.get(3).equals("x") && squares.get(6).equals("x")) ||

    (squares.get(1).equals("x") && squares.get(4).equals("x") && squares.get(7).equals("x")) ||

    (squares.get(2).equals("x") && squares.get(5).equals("x") && squares.get(8).equals("x")) ||

    (squares.get(0).equals("x") && squares.get(4).equals("x") && squares.get(8).equals("x")) ||

    (squares.get(2).equals("x") && squares.get(4).equals("x") && squares.get(6).equals("x"))
) {
    System.out.println("X wins!");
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
