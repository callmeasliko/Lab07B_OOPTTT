package Lab07B_OOPTTT;

import javax.swing.*;
import java.awt.*;

public class TicTacToeBoard extends JPanel {
    private TicTacToeTileButton[][] tiles;
    private TicTacToeGame game;

    public TicTacToeBoard(TicTacToeGame game) {
        this.game = game;
        this.setLayout(new GridLayout(3, 3));
        tiles = new TicTacToeTileButton[3][3];

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                tiles[row][col] = new TicTacToeTileButton(row, col, game);
                this.add(tiles[row][col]);
            }
        }
    }

    public boolean checkWin(String symbol) {
        for (int i = 0; i < 3; i++) {
            if (tiles[i][0].getText().equals(symbol) &&
                    tiles[i][1].getText().equals(symbol) &&
                    tiles[i][2].getText().equals(symbol)) return true;

            if (tiles[0][i].getText().equals(symbol) &&
                    tiles[1][i].getText().equals(symbol) &&
                    tiles[2][i].getText().equals(symbol)) return true;
        }

        if (tiles[0][0].getText().equals(symbol) &&
                tiles[1][1].getText().equals(symbol) &&
                tiles[2][2].getText().equals(symbol)) return true;

        if (tiles[0][2].getText().equals(symbol) &&
                tiles[1][1].getText().equals(symbol) &&
                tiles[2][0].getText().equals(symbol)) return true;

        return false;
    }

    public boolean isBoardFull() {
        for (TicTacToeTileButton[] row : tiles)
            for (TicTacToeTileButton tile : row)
                if (tile.getText().isEmpty()) return false;
        return true;
    }

    public void resetBoard() {
        for (TicTacToeTileButton[] row : tiles)
            for (TicTacToeTileButton tile : row)
                tile.setText("");
    }
}
