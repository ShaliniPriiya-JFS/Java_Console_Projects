package com.tictactoe;

import java.util.Scanner;

public class TicTacToee {

    static char arr[][] = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    static char currentPlayer = 'X';

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            display();

            System.out.println("Player " + currentPlayer);
            System.out.println("Enter your row position (0-2):");
            int row = sc.nextInt();

            System.out.println("Enter your column position (0-2):");
            int col = sc.nextInt();

            // Check for invalid move
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid Position");
                continue;
            }

            if (arr[row][col] != ' ') {
                System.out.println("Position already occupied!");
                continue;
            }

            // Place the player's symbol
            arr[row][col] = currentPlayer;

            // Check winning condition
            if (winning()) {
                display();
                System.out.println(currentPlayer + " is the Winner!");
                break;
            }

            // Check draw condition
            if (isDraw()) {
                display();
                System.out.println("Match is Draw!");
                break;
            }

            // Switch player
            currentPlayer = currentPlayer == 'X' ? 'O' : 'X';
        }

        sc.close();
    }

    // Display the board
    static void display() {

        System.out.println("_______________");

        for (char c[] : arr) {

            System.out.print("| ");

            for (char c1 : c) {
                System.out.print(c1 + " | ");
            }

            System.out.println();
            System.out.println("_______________");
        }
    }

    // Check winning condition
    static boolean winning() {

        // Check rows
        for (int i = 0; i < 3; i++) {

            if (arr[i][0] == currentPlayer &&
                arr[i][1] == currentPlayer &&
                arr[i][2] == currentPlayer) {

                return true;
            }
        }

        // Check columns
        for (int i = 0; i < 3; i++) {

            if (arr[0][i] == currentPlayer &&
                arr[1][i] == currentPlayer &&
                arr[2][i] == currentPlayer) {

                return true;
            }
        }

        // Check diagonal
        if (arr[0][0] == currentPlayer &&
            arr[1][1] == currentPlayer &&
            arr[2][2] == currentPlayer) {

            return true;
        }

        // Check opposite diagonal
        if (arr[2][0] == currentPlayer &&
            arr[1][1] == currentPlayer &&
            arr[0][2] == currentPlayer) {

            return true;
        }

        return false;
    }

    // Check draw condition
    static boolean isDraw() {

        for (char c[] : arr) {

            for (char c1 : c) {

                if (c1 == ' ') {
                    return false;
                }
            }
        }

        return true;
    }
}	