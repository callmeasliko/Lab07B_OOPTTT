package Lab07B_OOPTTT;

import javax.swing.*;
import java.awt.*;

public class TicTacToeGame extends JFrame {
    private TicTacToeBoard board;
    private TicTacToePlayer playerX;
    private TicTacToePlayer playerO;
    private TicTacToePlayer currentPlayer;

    public TicTacToeGame() {
        super("Tic Tac Toe - OOP Edition");

        playerX = new TicTacToePlayer("X");
        playerO = new TicTacToePlayer("O");
        currentPlayer = playerX;

        board = new TicTacToeBoard(this);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        this.add(board, BorderLayout.CENTER);
        this.setSize(400, 400);
        this.setVisible(true);
    }

    public TicTacToePlayer getCurrentPlayer() {
        return currentPlayer;
    }

    public void switchPlayer() {
        currentPlayer = (currentPlayer == playerX) ? playerO : playerX;
    }

    public void handleMove(int row, int col, TicTacToeTileButton button) {
        if (!button.getText().equals("")) return;

        button.setText(currentPlayer.getSymbol());
        if (board.checkWin(currentPlayer.getSymbol())) {
            JOptionPane.showMessageDialog(this, currentPlayer.getSymbol() + " wins!");
            board.resetBoard();
        } else if (board.isBoardFull()) {
            JOptionPane.showMessageDialog(this, "It's a tie!");
            board.resetBoard();
        } else {
            switchPlayer();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TicTacToeGame::new);
    }
}
