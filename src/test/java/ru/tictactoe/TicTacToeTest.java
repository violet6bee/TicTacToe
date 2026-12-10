package ru.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeTest {

    private TicTacToe ticTacToe;

    @BeforeEach
    void setUp() {
        ticTacToe = new TicTacToe();
    }

    @Test
    void ticTacToeShouldBeCreatedWithDefaultField() {
        String[][] field = ticTacToe.getField();
        for (String[] row : field) {
            for (String cell : row) {
                assertEquals("-", cell);
            }
        }
    }

    @Test
    void ticTacToeShouldBeStartPlayerX() {
        assertEquals("X", ticTacToe.getPlayer());
        assertNull(ticTacToe.checkGame());
    }

    @Test
    void makeMovePlaceXAndSwitchesPlayer() {
        assertEquals("Координата поставлена", ticTacToe.makeMove(1, 1));
        assertEquals("X", ticTacToe.getField()[0][0]);
        assertEquals("0", ticTacToe.getPlayer());
    }

    @Test
    void makeMovePlaceXAndCheckOccupiedPlace() {
        ticTacToe.makeMove(1, 1);
        assertEquals("0", ticTacToe.getPlayer());
        assertEquals("Выбранная координата 1, 1 уже занята", ticTacToe.makeMove(1, 1));
        assertEquals("0", ticTacToe.getPlayer());
    }

    @Test
    void checkWonRow() {
        ticTacToe.makeMove(1, 1); //x
        ticTacToe.makeMove(2, 1); //0
        ticTacToe.makeMove(1, 2); //x
        ticTacToe.makeMove(2, 2); //0
        assertEquals("Игрок X выиграл", ticTacToe.makeMove(1, 3));
        assertEquals("X", ticTacToe.checkGame());
    }

    @Test
    void checkWonColumn() {
        ticTacToe.makeMove(1, 1); //x
        ticTacToe.makeMove(1, 2); //0
        ticTacToe.makeMove(1, 3); //x
        ticTacToe.makeMove(2, 2); //0
        ticTacToe.makeMove(2, 1); //x
        assertEquals("Игрок 0 выиграл", ticTacToe.makeMove(3, 2)); //0
        assertEquals("0", ticTacToe.checkGame());
    }

    @Test
    void checkWonDiagonal() {
        ticTacToe.makeMove(1, 1); //x
        ticTacToe.makeMove(1, 2); //0
        ticTacToe.makeMove(2, 2); //x
        ticTacToe.makeMove(1, 3); //0
        assertEquals("Игрок X выиграл", ticTacToe.makeMove(3, 3)); //x
        assertEquals("X", ticTacToe.checkGame());
    }

    @Test
    void checkWonDraw() {
        ticTacToe.makeMove(1, 1); //x
        ticTacToe.makeMove(1, 2); //0
        ticTacToe.makeMove(2, 2); //x
        ticTacToe.makeMove(3, 3); //0
        ticTacToe.makeMove(3, 2); //x
        ticTacToe.makeMove(1, 3); //0
        ticTacToe.makeMove(2, 3); //x
        assertNull(ticTacToe.checkGame());
        ticTacToe.makeMove(2, 1); //0
        assertEquals("Ничья", ticTacToe.makeMove(3, 1)); //x
        assertEquals("D", ticTacToe.checkGame());
    }

    @Test
    void checkGameEnded() {
        ticTacToe.makeMove(1, 1); //x
        ticTacToe.makeMove(1, 2); //0
        ticTacToe.makeMove(2, 2); //x
        ticTacToe.makeMove(3, 2); //0
        assertEquals("Игрок X выиграл", ticTacToe.makeMove(3, 3)); //x
        assertEquals("Игра окончена", ticTacToe.makeMove(1, 3)); //0
        assertEquals("X", ticTacToe.checkGame());
    }

    @Test
    void checkCoords() {
        assertEquals("Неправильные координаты. Введите числа от 1 до 3", ticTacToe.makeMove(1,4));
        assertEquals("-", ticTacToe.getField()[0][0]);
        assertEquals("X", ticTacToe.getPlayer());
    }

    @Test
    void checkNewGameMiddleParty() {
        ticTacToe.makeMove(1, 1); //x
        ticTacToe.makeMove(1, 2); //0
        ticTacToe.newGame();
        String[][] field = ticTacToe.getField();
        for (String[] row : field) {
            for (String cell : row) {
                assertEquals("-", cell);
            }
        }
    }
}