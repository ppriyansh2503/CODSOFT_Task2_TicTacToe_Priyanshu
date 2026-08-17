package com.priyanshu.tictactoe;

import java.util.Scanner;

public class TicTacToeAI {

    static char[] board = {
            '1', '2', '3',
            '4', '5', '6',
            '7', '8', '9'
    };

    static final char HUMAN = 'X';
    static final char AI = 'O';

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("        CODSOFT TIC-TAC-TOE AI");
        System.out.println("======================================");
        System.out.println("You are X");
        System.out.println("AI is O");
        System.out.println("AI uses the Minimax algorithm.");
        System.out.println();

        while (true) {

            resetBoard();
            playGame(scanner);

            System.out.print("Do you want to play again? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase().trim();

            if (!choice.equals("yes")) {
                System.out.println("Thanks for playing!");
                break;
            }
        }

        scanner.close();
    }

    static void playGame(Scanner scanner) {

        printBoard();

        while (true) {

            // Human move
            int humanMove = getHumanMove(scanner);

            board[humanMove] = HUMAN;

            printBoard();

            if (checkWinner(HUMAN)) {
                System.out.println("🎉 Congratulations! You won!");
                break;
            }

            if (isBoardFull()) {
                System.out.println("It's a draw!");
                break;
            }

            // AI move
            System.out.println("AI is thinking...");

            int bestMove = findBestMove();

            board[bestMove] = AI;

            System.out.println("AI chose position: " + (bestMove + 1));

            printBoard();

            if (checkWinner(AI)) {
                System.out.println("AI wins! Better luck next time.");
                break;
            }

            if (isBoardFull()) {
                System.out.println("It's a draw!");
                break;
            }
        }
    }

    static int getHumanMove(Scanner scanner) {

        while (true) {

            System.out.print("Enter your move (1-9): ");

            String input = scanner.nextLine().trim();

            try {

                int move = Integer.parseInt(input);

                if (move < 1 || move > 9) {
                    System.out.println("Please enter a number between 1 and 9.");
                    continue;
                }

                if (board[move - 1] == 'X' || board[move - 1] == 'O') {
                    System.out.println("That position is already occupied.");
                    continue;
                }

                return move - 1;

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Please enter a number from 1 to 9.");
            }
        }
    }

    static void printBoard() {

        System.out.println();
        System.out.println("-------------");
        System.out.println("| " + board[0] + " | " + board[1] + " | " + board[2] + " |");
        System.out.println("-------------");
        System.out.println("| " + board[3] + " | " + board[4] + " | " + board[5] + " |");
        System.out.println("-------------");
        System.out.println("| " + board[6] + " | " + board[7] + " | " + board[8] + " |");
        System.out.println("-------------");
        System.out.println();
    }

    static void resetBoard() {

        for (int i = 0; i < board.length; i++) {
            board[i] = (char) ('1' + i);
        }
    }

    static boolean checkWinner(char player) {

        int[][] winningPositions = {
                {0, 1, 2},
                {3, 4, 5},
                {6, 7, 8},
                {0, 3, 6},
                {1, 4, 7},
                {2, 5, 8},
                {0, 4, 8},
                {2, 4, 6}
        };

        for (int[] position : winningPositions) {

            if (board[position[0]] == player &&
                    board[position[1]] == player &&
                    board[position[2]] == player) {

                return true;
            }
        }

        return false;
    }

    static boolean isBoardFull() {

        for (char cell : board) {

            if (cell != 'X' && cell != 'O') {
                return false;
            }
        }

        return true;
    }

    static int findBestMove() {

        int bestScore = Integer.MIN_VALUE;
        int bestMove = -1;

        for (int i = 0; i < board.length; i++) {

            if (board[i] != 'X' && board[i] != 'O') {

                char originalValue = board[i];

                board[i] = AI;

                int score = minimax(false);

                board[i] = originalValue;

                if (score > bestScore) {
                    bestScore = score;
                    bestMove = i;
                }
            }
        }

        return bestMove;
    }

    static int minimax(boolean isMaximizing) {

        if (checkWinner(AI)) {
            return 10;
        }

        if (checkWinner(HUMAN)) {
            return -10;
        }

        if (isBoardFull()) {
            return 0;
        }

        if (isMaximizing) {

            int bestScore = Integer.MIN_VALUE;

            for (int i = 0; i < board.length; i++) {

                if (board[i] != 'X' && board[i] != 'O') {

                    char originalValue = board[i];

                    board[i] = AI;

                    int score = minimax(false);

                    board[i] = originalValue;

                    bestScore = Math.max(bestScore, score);
                }
            }

            return bestScore;

        } else {

            int bestScore = Integer.MAX_VALUE;

            for (int i = 0; i < board.length; i++) {

                if (board[i] != 'X' && board[i] != 'O') {

                    char originalValue = board[i];

                    board[i] = HUMAN;

                    int score = minimax(true);

                    board[i] = originalValue;

                    bestScore = Math.min(bestScore, score);
                }
            }

            return bestScore;
        }
    }
}