public class Board {
    private int[][] grid;
    private int[][] initialGrid;
    private int[][] solutionGrid;
    private int difficulty; // 1 = Easy, 2 = Medium, 3 = Hard

    public Board() {
        this.grid = new int[9][9];
        this.initialGrid = new int[9][9];
        this.solutionGrid = new int[9][9];
        loadPuzzle(1); // Default to Easy
    }

    public void loadPuzzle(int difficulty) {
        this.difficulty = difficulty;

        int[][] puzzle;
        int[][] solution;

        if (difficulty == 2) {
            // Medium Puzzle
            puzzle = new int[][] {
                {0, 0, 0, 6, 0, 0, 4, 0, 0},
                {7, 0, 0, 0, 0, 3, 6, 0, 0},
                {0, 0, 0, 0, 9, 1, 0, 8, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 5, 0, 1, 8, 0, 0, 0, 3},
                {0, 0, 0, 3, 0, 6, 0, 4, 5},
                {0, 4, 0, 2, 0, 0, 0, 6, 0},
                {9, 0, 3, 0, 0, 0, 0, 0, 0},
                {0, 2, 0, 0, 0, 0, 1, 0, 0}
            };
            solution = new int[][] {
                {5, 8, 1, 6, 7, 2, 4, 3, 9},
                {7, 9, 2, 8, 4, 3, 6, 5, 1},
                {3, 6, 4, 5, 9, 1, 7, 8, 2},
                {4, 3, 8, 9, 5, 7, 2, 1, 6},
                {2, 5, 6, 1, 8, 4, 9, 7, 3},
                {1, 7, 9, 3, 2, 6, 8, 4, 5},
                {8, 4, 5, 2, 1, 9, 3, 6, 7},
                {9, 1, 3, 7, 6, 8, 5, 2, 4},
                {6, 2, 7, 4, 3, 5, 1, 9, 8}
            };
        } else if (difficulty == 3) {
            // Hard Puzzle
            puzzle = new int[][] {
                {0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 3, 0, 8, 5},
                {0, 0, 1, 0, 2, 0, 0, 0, 0},
                {0, 0, 0, 5, 0, 7, 0, 0, 0},
                {0, 0, 4, 0, 0, 0, 1, 0, 0},
                {0, 9, 0, 0, 0, 0, 0, 0, 0},
                {5, 0, 0, 0, 0, 0, 0, 7, 3},
                {0, 0, 2, 0, 1, 0, 0, 0, 0},
                {0, 0, 0, 0, 4, 0, 0, 0, 9}
            };
            solution = new int[][] {
                {9, 8, 7, 6, 5, 4, 3, 2, 1},
                {2, 4, 6, 1, 7, 3, 9, 8, 5},
                {3, 5, 1, 9, 2, 8, 7, 4, 6},
                {1, 2, 8, 5, 3, 7, 6, 9, 4},
                {6, 3, 4, 8, 9, 2, 1, 5, 7},
                {7, 9, 5, 4, 6, 1, 8, 3, 2},
                {5, 1, 9, 2, 8, 6, 4, 7, 3},
                {4, 7, 2, 3, 1, 9, 5, 6, 8},
                {8, 6, 3, 7, 4, 5, 2, 1, 9}
            };
        } else {
            // Easy Puzzle (Default)
            this.difficulty = 1;
            puzzle = new int[][] {
                {5, 3, 0, 0, 7, 0, 0, 0, 0},
                {6, 0, 0, 1, 9, 5, 0, 0, 0},
                {0, 9, 8, 0, 0, 0, 0, 6, 0},
                {8, 0, 0, 0, 6, 0, 0, 0, 3},
                {4, 0, 0, 8, 0, 3, 0, 0, 1},
                {7, 0, 0, 0, 2, 0, 0, 0, 6},
                {0, 6, 0, 0, 0, 0, 2, 8, 0},
                {0, 0, 0, 4, 1, 9, 0, 0, 5},
                {0, 0, 0, 0, 8, 0, 0, 7, 9}
            };
            solution = new int[][] {
                {5, 3, 4, 6, 7, 8, 9, 1, 2},
                {6, 7, 2, 1, 9, 5, 3, 4, 8},
                {1, 9, 8, 3, 4, 2, 5, 6, 7},
                {8, 5, 9, 7, 6, 1, 4, 2, 3},
                {4, 2, 6, 8, 5, 3, 7, 9, 1},
                {7, 1, 3, 9, 2, 4, 8, 5, 6},
                {9, 6, 1, 5, 3, 7, 2, 8, 4},
                {2, 8, 7, 4, 1, 9, 6, 3, 5},
                {3, 4, 5, 2, 8, 6, 1, 7, 9}
            };
        }

        copyGrid(puzzle, this.initialGrid);
        copyGrid(puzzle, this.grid);
        copyGrid(solution, this.solutionGrid);
    }

    public void restart() {
        copyGrid(this.initialGrid, this.grid);
    }

    private void copyGrid(int[][] source, int[][] target) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                target[row][col] = source[row][col];
            }
        }
    }

    public boolean isFixedCell(int row, int col) {
        return initialGrid[row][col] != 0;
    }

    public int getCell(int row, int col) {
        return grid[row][col];
    }

    public void setCell(int row, int col, int value) {
        grid[row][col] = value;
    }

    public boolean isValidPlacement(int row, int col, int num) {
        // Check row
        for (int c = 0; c < 9; c++) {
            if (c != col && grid[row][c] == num) {
                return false;
            }
        }

        // Check column
        for (int r = 0; r < 9; r++) {
            if (r != row && grid[r][col] == num) {
                return false;
            }
        }

        // Check 3x3 box
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                if ((r != row || c != col) && grid[r][c] == num) {
                    return false;
                }
            }
        }

        return true;
    }

    public boolean isCompleted() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                int val = grid[row][col];
                if (val == 0 || !isValidPlacement(row, col, val)) {
                    return false;
                }
            }
        }
        return true;
    }

    public String getDifficultyName() {
        if (difficulty == 2) {
            return "Medium";
        } else if (difficulty == 3) {
            return "Hard";
        }
        return "Easy";
    }

    public void display() {
        printGrid(this.grid);
    }

    public void displaySolution() {
        System.out.println("\n=== SOLUTION (" + getDifficultyName() + ") ===");
        printGrid(this.solutionGrid);
    }

    private void printGrid(int[][] targetGrid) {
        System.out.println("\n    1 2 3   4 5 6   7 8 9");
        System.out.println("  +-------+-------+-------+");
        for (int row = 0; row < 9; row++) {
            System.out.print((row + 1) + " | ");
            for (int col = 0; col < 9; col++) {
                if (targetGrid[row][col] == 0) {
                    System.out.print(". ");
                } else {
                    System.out.print(targetGrid[row][col] + " ");
                }
                if ((col + 1) % 3 == 0) {
                    System.out.print("| ");
                }
            }
            System.out.println();
            if ((row + 1) % 3 == 0) {
                System.out.println("  +-------+-------+-------+");
            }
        }
    }
}