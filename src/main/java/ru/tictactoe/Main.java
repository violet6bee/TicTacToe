package ru.tictactoe;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        TicTacToe ticTacToe = new TicTacToe();
        Scanner scanner = new Scanner(System.in);

        while (ticTacToe.checkGame() == null){

            printField(ticTacToe);

            System.out.printf("Игрок %s, введите координаты:", ticTacToe.getPlayer());

            if (!scanner.hasNextInt()) {
                System.out.println("Введите числа!");
                scanner.next();
                continue;
            }

            int koorX = scanner.nextInt();
            int koorY = scanner.nextInt();

            System.out.println(ticTacToe.makeMove(koorX,koorY));
        }

    }

    private static void printField(TicTacToe ticTacToe) {
        for (String[] row : ticTacToe.getField()) {
            System.out.println(Arrays.toString(row));
        }
        System.out.println();
    }
}