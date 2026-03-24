package Lab07B_OOPTTT;

import javax.swing.*;
import java.awt.event.*;

public class TicTacToeTileButton extends JButton {
    private int row;
    private int col;

    public TicTacToeTileButton(int row, int col, TicTacToeGame game) {
        this.row = row;
        this.col = col;
        this.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 40));
        this.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                game.handleMove(row, col, TicTacToeTileButton.this);
            }
        });
    }
}
