import java.util.Scanner;

public class Game {
    private Board board;
    private Scanner scanner;
    private boolean isRunning;

    public Game() {
        this.board = new Board();
        this.scanner = new Scanner(System.in);
        this.isRunning = true;
    }

    public void start() {
        System.out.println("Welcome to Sudoku Console!");
        while (isRunning) {
            printMenu();
            System.out.print("Select an option: ");
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                handleMenuChoice(choice);
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid token
            }
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Display Sudoku Board");
        System.out.println("2. Exit");
    }

    private void handleMenuChoice(int choice) {
        if (choice == 1) {
            board.display();
        } else if (choice == 2) {
            System.out.println("Exiting Sudoku Console. Goodbye!");
            isRunning = false;
        } else {
            System.out.println("Unknown option. Please choose 1 or 2.");
        }
    }
}