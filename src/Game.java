import java.util.Scanner;

public class Game {
    private Board board;
    private Scanner scanner;
    private boolean isRunning;
    private int moveCount;

    public Game() {
        this.board = new Board();
        this.scanner = new Scanner(System.in);
        this.isRunning = true;
        this.moveCount = 0;
    }

    public void start() {
        System.out.println("Welcome to Sudoku Console!");
        while (isRunning) {
            printMenu();
            int choice = readIntInRange("Select an option (1-7): ", 1, 7);
            handleMenuChoice(choice);
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("Difficulty: " + board.getDifficultyName() + " | Moves: " + moveCount);
        System.out.println("1. New Game (Select Difficulty)");
        System.out.println("2. Display Sudoku Board");
        System.out.println("3. Enter a Number");
        System.out.println("4. Remove a Number");
        System.out.println("5. Restart Current Puzzle");
        System.out.println("6. Show Solution");
        System.out.println("7. Exit");
    }

    private void handleMenuChoice(int choice) {
        if (choice == 1) {
            startNewGame();
        } else if (choice == 2) {
            board.display();
        } else if (choice == 3) {
            enterNumber();
        } else if (choice == 4) {
            removeNumber();
        } else if (choice == 5) {
            restartGame();
        } else if (choice == 6) {
            board.displaySolution();
        } else if (choice == 7) {
            System.out.println("Exiting Sudoku Console. Goodbye!");
            isRunning = false;
        }
    }

    private void startNewGame() {
        System.out.println("\n=== SELECT DIFFICULTY ===");
        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");
        int level = readIntInRange("Choose difficulty (1-3): ", 1, 3);
        board.loadPuzzle(level);
        moveCount = 0;
        System.out.println("Started a new " + board.getDifficultyName() + " puzzle!");
        board.display();
    }

    private void enterNumber() {
        board.display();
        int row = readIntInRange("Enter row (1-9): ", 1, 9) - 1;
        int col = readIntInRange("Enter column (1-9): ", 1, 9) - 1;

        if (board.isFixedCell(row, col)) {
            System.out.println("Invalid move: That cell is part of the original puzzle and cannot be modified.");
            return;
        }

        int num = readIntInRange("Enter number (1-9): ", 1, 9);

        if (!board.isValidPlacement(row, col, num)) {
            System.out.println("Conflict detected! The number " + num + " violates Sudoku rules in that row, column, or 3x3 box.");
            return;
        }

        board.setCell(row, col, num);
        moveCount++;
        System.out.println("Number " + num + " placed at (" + (row + 1) + ", " + (col + 1) + ").");
        board.display();

        if (board.isCompleted()) {
            System.out.println("\nCongratulations! You solved the " + board.getDifficultyName() + " Sudoku puzzle in " + moveCount + " moves!");
        }
    }

    private void removeNumber() {
        board.display();
        int row = readIntInRange("Enter row to clear (1-9): ", 1, 9) - 1;
        int col = readIntInRange("Enter column to clear (1-9): ", 1, 9) - 1;

        if (board.isFixedCell(row, col)) {
            System.out.println("Invalid move: Original puzzle numbers cannot be removed.");
            return;
        }

        if (board.getCell(row, col) == 0) {
            System.out.println("That cell is already empty.");
            return;
        }

        board.setCell(row, col, 0);
        moveCount++;
        System.out.println("Cleared cell (" + (row + 1) + ", " + (col + 1) + ").");
        board.display();
    }

    private void restartGame() {
        board.restart();
        moveCount = 0;
        System.out.println("Puzzle restarted.");
        board.display();
    }

    private int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Out of range. Please enter a number between " + min + " and " + max + ".");
            } else {
                System.out.println("Invalid input. Please enter a valid integer.");
                scanner.next(); // Clear invalid token
            }
        }
    }
}