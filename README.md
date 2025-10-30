# Tic-Tac-Toe with AI

A command-line Tic-Tac-Toe game featuring an unbeatable AI opponent using the minimax algorithm.

## Features

- **Two Game Modes**:
  - Player vs AI (Unbeatable)
  - Player vs Player (Local multiplayer)
- **Minimax Algorithm**: AI makes optimal moves every time
- **Game Statistics**: Track your wins, losses, and draws
- **Input Validation**: Robust error handling for user input
- **Clean UI**: Clear board visualization with coordinates

## How to Play

### Compile and Run

```bash
cd tictactoe-ai/src
javac TicTacToe.java
java TicTacToe
```

### Game Rules

1. Players take turns placing X or O on a 3x3 grid
2. First to get three in a row (horizontal, vertical, or diagonal) wins
3. If the board fills with no winner, it's a draw

### Controls

- Enter row number (1-3)
- Enter column number (1-3)
- Board coordinates:
  ```
       1   2   3
     +---+---+---+
   1 | - | - | - |
     +---+---+---+
   2 | - | - | - |
     +---+---+---+
   3 | - | - | - |
     +---+---+---+
  ```

## AI Algorithm

The AI uses the **minimax algorithm** with the following strategy:

- **Maximizing Player (AI - O)**: Tries to maximize score
- **Minimizing Player (Human - X)**: AI assumes optimal play
- **Scoring**:
  - AI win: +10 (minus depth for faster wins)
  - Player win: -10 (plus depth)
  - Draw: 0

This ensures the AI:
- Always takes winning moves
- Always blocks player winning moves
- Chooses optimal moves to force draws or wins
- Cannot be beaten (best outcome is a draw)

## Sample Game

```
=================================
   Tic-Tac-Toe with AI
=================================

--- Select Game Mode ---
1. Player vs AI (Unbeatable)
2. Player vs Player

Choose mode: 1

You are X, AI is O

     1   2   3
   +---+---+---+
 1 | - | - | - |
   +---+---+---+
 2 | - | - | - |
   +---+---+---+
 3 | - | - | - |
   +---+---+---+

Your turn (X)
Enter row (1-3): 2
Enter column (1-3): 2

AI is thinking...
AI placed O at (1, 1)

     1   2   3
   +---+---+---+
 1 | O | - | - |
   +---+---+---+
 2 | - | X | - |
   +---+---+---+
 3 | - | - | - |
   +---+---+---+
```

## Game Statistics

After multiple games, view your performance:

```
=== Game Statistics ===
Games Played: 5
Wins: 0
Losses: 2
Draws: 3
Win Rate: 0.0%
```

(Winning against the AI is impossible if it plays first or you make any mistake!)

## Requirements

- Java 8 or higher

## Algorithm Complexity

- **Time Complexity**: O(9!) ≈ O(362,880) for first move, decreases exponentially
- **Space Complexity**: O(9) for recursion depth
- Despite brute-force approach, 3x3 grid is small enough for instant moves

## Future Enhancements

- Difficulty levels (easy, medium, hard)
- GUI interface
- Larger board sizes (4x4, 5x5)
- Online multiplayer
- Move hints for players
