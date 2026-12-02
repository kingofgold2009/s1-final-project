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
        for (int i = 0; i < 9; i++) {
        squares.add("");

        JFrame myFrame = new JFrame();

        this.setPreferredSize(new Dimension(300, 300));

        myFrame.add (this);
        myFrame.pack();

        myFrame.setVisible(true);

        addMouseListener (this);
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
        }
        }
        else{
            if(squares.equals("")){
            squares.set(index, "x");
        }
    }
		repaint();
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
