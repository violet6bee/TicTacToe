package ru.tictactoe;

public class TicTacToe {
    private String[][] field;
    private String player;

    public TicTacToe() {
        newGame();
    }

    public void newGame() {
        field = new String[][]{
                {"-", "-", "-"},
                {"-", "-", "-"},
                {"-", "-", "-"}
        };

        player = "X";
    }

    public String[][] getField() {
        return field;
    }

    public String checkGame() {
        for (int x = 0; x <= 2; x++) {
            if (field[x][0].equals("X") &&
                    field[x][0].equals(field[x][1]) && field[x][1].equals(field[x][2])) {
                return "X";
            } else if (field[x][0].equals("0") &&
                    field[x][0].equals(field[x][1]) && field[x][1].equals(field[x][2])) {
                return "0";
            }
        }

        for (int y = 0; y <= 2; y++) {
            if (field[0][y].equals("X") &&
                    field[0][y].equals(field[1][y]) && field[1][y].equals(field[2][y])) {
                return "X";
            } else if (field[0][y].equals("0") &&
                    field[0][y].equals(field[1][y]) && field[1][y].equals(field[2][y])) {
                return "0";
            }

        }

        if (field[0][0].equals("X") && field[0][0].equals(field[1][1]) && field[1][1].equals(field[2][2])) {
            return "X";
        } else if (field[0][0].equals("0") && field[0][0].equals(field[1][1]) && field[1][1].equals(field[2][2])) {
            return "0";
        } else if (field[0][2].equals("X") && field[0][2].equals(field[1][1]) && field[1][1].equals(field[2][0])) {
            return "X";
        } else if (field[0][2].equals("0") && field[0][2].equals(field[1][1]) && field[1][1].equals(field[2][0])) {
            return "0";
        }

        boolean hasEmpty = false;
        for (int x = 0; x <= 2; x++) {
            for (int y = 0; y <= 2; y++) {
                if (field[x][y].equals("-")) {
                    hasEmpty = true;
                }
            }
        }
        if (!hasEmpty) {
            return "D";
        }

        return null;
    }

    public String makeMove(int x, int y) {
        String result = checkGame();

        if (result != null) {
            return "Game was ended";
        }

        if (!field[x - 1][y - 1].equals("-")) {
            return "Cell " + x + ", " + y + " is already occupied";
        }

        field[x - 1][y - 1] = player;

        String after = checkGame();

        if ("X".equals(after)) {
            return "Player X won";
        } else if ("0".equals(after)) {
            return "Player 0 won";
        } else if ("D".equals(after)) {
            return "Draw";
        } else if (player.equals("X")){
            player = "0";
        } else if (player.equals("0")) {
            player ="X";
        }
        return "Move completed";
    }
}
