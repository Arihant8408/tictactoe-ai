import java.util.*;

/**
 * Tic-Tac-Toe Game with Unbeatable AI
 * Features minimax algorithm for optimal AI moves
 */
public class TicTacToe {
    private static char[][] board = new char[3][3];
    private static final char PLAYER = 'X';
    private static final char AI = 'O';
    private static final char EMPTY = '-';
    private static Scanner scanner = new Scanner(System.in);
    private static GameStats stats = new GameStats();

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   Tic-Tac-Toe with AI");
        System.out.println("=================================\n");

        boolean playAgain = true;
        while (playAgain) {
            int mode = selectGameMode();
            playGame(mode);

            System.out.print("\nPlay again? (y/n): ");
            playAgain = scanner.nextLine().trim().equalsIgnoreCase("y");
        }

        stats.displayStats();
        System.out.println("\nThanks for playing!");
        scanner.close();
    }

    private static int selectGameMode() {
        System.out.println("\n--- Select Game Mode ---");
        System.out.println("1. Player vs AI (Unbeatable)");
        System.out.println("2. Player vs Player");
        System.out.print("\nChoose mode: ");

        while (true) {
            try {
                int mode = Integer.parseInt(scanner.nextLine().trim());
                if (mode == 1 || mode == 2) {
                    return mode;
                }
                System.out.print("Invalid choice. Enter 1 or 2: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter 1 or 2: ");
            }
        }
    }

    private static void playGame(int mode) {
        initializeBoard();
        boolean gameOver = false;
        char currentPlayer = PLAYER;

        System.out.println("\n" + (mode == 1 ? "You are X, AI is O" : "Player 1 is X, Player 2 is O"));
        displayBoard();

        while (!gameOver) {
            if (mode == 1 && currentPlayer == AI) {
                System.out.println("\nAI is thinking...");
                makeAIMove();
            } else {
                String playerName = (mode == 1) ? "Your" : ("Player " + (currentPlayer == PLAYER ? "1" : "2") + "'s");
                System.out.println("\n" + playerName + " turn (" + currentPlayer + ")");
                makePlayerMove(currentPlayer);
            }

            displayBoard();

            if (checkWinner(currentPlayer)) {
                if (mode == 1) {
                    if (currentPlayer == PLAYER) {
                        System.out.println("\nCongratulations! You won!");
                        stats.recordWin();
                    } else {
                        System.out.println("\nAI wins! Better luck next time.");
                        stats.recordLoss();
                    }
                } else {
                    System.out.println("\nPlayer " + (currentPlayer == PLAYER ? "1" : "2") + " wins!");
                }
                gameOver = true;
            } else if (isBoardFull()) {
                System.out.println("\nIt's a draw!");
                if (mode == 1) stats.recordDraw();
                gameOver = true;
            }

            currentPlayer = (currentPlayer == PLAYER) ? AI : PLAYER;
        }
    }

    private static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = EMPTY;
            }
        }
    }

    private static void displayBoard() {
        System.out.println("\n     1   2   3");
        System.out.println("   +---+---+---+");
        for (int i = 0; i < 3; i++) {
            System.out.print(" " + (i + 1) + " |");
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + board[i][j] + " |");
            }
            System.out.println("\n   +---+---+---+");
        }
    }

    private static void makePlayerMove(char player) {
        while (true) {
            System.out.print("Enter row (1-3): ");
            String rowInput = scanner.nextLine().trim();
            System.out.print("Enter column (1-3): ");
            String colInput = scanner.nextLine().trim();

            try {
                int row = Integer.parseInt(rowInput) - 1;
                int col = Integer.parseInt(colInput) - 1;

                if (row >= 0 && row < 3 && col >= 0 && col < 3) {
                    if (board[row][col] == EMPTY) {
                        board[row][col] = player;
                        return;
                    } else {
                        System.out.println("That cell is already occupied. Try again.");
                    }
                } else {
                    System.out.println("Invalid position. Use numbers 1-3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numbers.");
            }
        }
    }

    private static void makeAIMove() {
        int[] bestMove = findBestMove();
        board[bestMove[0]][bestMove[1]] = AI;
        System.out.println("AI placed O at (" + (bestMove[0] + 1) + ", " + (bestMove[1] + 1) + ")");
    }

    private static int[] findBestMove() {
        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = new int[2];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == EMPTY) {
                    board[i][j] = AI;
                    int score = minimax(0, false);
                    board[i][j] = EMPTY;

                    if (score > bestScore) {
                        bestScore = score;
                        bestMove[0] = i;
                        bestMove[1] = j;
                    }
                }
            }
        }

        return bestMove;
    }

    /**
     * Minimax algorithm for optimal AI decision making
     * @param depth Current depth in game tree
     * @param isMaximizing True if AI's turn, false if player's turn
     * @return Best score for current position
     */
    private static int minimax(int depth, boolean isMaximizing) {
        if (checkWinner(AI)) return 10 - depth;
        if (checkWinner(PLAYER)) return depth - 10;
        if (isBoardFull()) return 0;

        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == EMPTY) {
                        board[i][j] = AI;
                        int score = minimax(depth + 1, false);
                        board[i][j] = EMPTY;
                        bestScore = Math.max(score, bestScore);
                    }
                }
            }
            return bestScore;
        } else {
            int bestScore = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == EMPTY) {
                        board[i][j] = PLAYER;
                        int score = minimax(depth + 1, true);
                        board[i][j] = EMPTY;
                        bestScore = Math.min(score, bestScore);
                    }
                }
            }
            return bestScore;
        }
    }

    private static boolean checkWinner(char player) {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
        }

        // Check columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == player && board[1][j] == player && board[2][j] == player) {
                return true;
            }
        }

        // Check diagonals
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }

        return false;
    }

    private static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }
}

/**
 * Tracks game statistics across multiple games
 */
class GameStats {
    private int wins = 0;
    private int losses = 0;
    private int draws = 0;

    public void recordWin() {
        wins++;
    }

    public void recordLoss() {
        losses++;
    }

    public void recordDraw() {
        draws++;
    }

    public void displayStats() {
        int total = wins + losses + draws;
        if (total > 0) {
            System.out.println("\n=== Game Statistics ===");
            System.out.println("Games Played: " + total);
            System.out.println("Wins: " + wins);
            System.out.println("Losses: " + losses);
            System.out.println("Draws: " + draws);
            System.out.printf("Win Rate: %.1f%%%n", (wins * 100.0 / total));
        }
    }
}
