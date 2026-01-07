import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class LShapeTilingPhase2 {

    static int[][] board;
    static int tileId = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<TestResult> results = new ArrayList<>();

        System.out.println("===============================================================");
        System.out.println("         L-SHAPE TILING PROBLEM - PHASE 2                     ");
        System.out.println("         Divide & Conquer Algorithm with Analysis             ");
        System.out.println("===============================================================");
        System.out.println();

        boolean continueTests = true;

        while (continueTests) {
            try {
                int n = getValidatedN(sc);
                int size = (int) Math.pow(2, n);

                int[] damagedCell = getValidatedDamagedCell(sc, size);
                int damageRow = damagedCell[0];
                int damageCol = damagedCell[1];

                board = new int[size][size];
                tileId = 1;

                board[damageRow][damageCol] = -1;

                System.out.println("\nStarting tiling process...");

                long startTime = System.nanoTime();
                long startMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

                tile(size, 0, 0, damageRow, damageCol);

                long endTime = System.nanoTime();
                long endMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

                double executionTime = (endTime - startTime) / 1_000_000.0;
                long memoryUsed = (endMemory - startMemory) / 1024;

                System.out.println("\nTiling completed successfully!");
                System.out.println("\n=============== TILED BOARD ===============");
                printBoard(size);

                int totalTiles = (size * size - 1) / 3;
                System.out.println("\nTotal L-Trominoes used: " + totalTiles);
                System.out.println("Execution time: " + String.format("%.3f", executionTime) + " ms");
                System.out.println("Memory used: " + memoryUsed + " KB");

                TestResult result = new TestResult(n, size, executionTime, memoryUsed, totalTiles);
                results.add(result);

                System.out.print("\nRun another test? (y/n): ");
                String choice = sc.next().trim().toLowerCase();
                continueTests = choice.equals("y") || choice.equals("yes");

            } catch (Exception e) {
                System.err.println("Error occurred: " + e.getMessage());
                System.out.println("Please try again.\n");
                sc.nextLine();
            }
        }

        if (!results.isEmpty()) {
            displayPerformanceAnalysis(results);
        }

    }

    private static int getValidatedN(Scanner sc) {
        int n = -1;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("Enter the value of n (board size will be 2^n x 2^n): ");
                n = sc.nextInt();

                if (n < 0) {
                    System.out.println("Error: n must be non-negative. Please try again.");
                } else if (n > 10) {
                    System.out.println("Warning: Large values of n (>10) may take significant time.");
                    System.out.print("Continue anyway? (y/n): ");
                    String choice = sc.next().trim().toLowerCase();
                    if (choice.equals("y") || choice.equals("yes")) {
                        valid = true;
                    }
                } else {
                    valid = true;
                }
            } catch (Exception e) {
                System.out.println("Error: Invalid input. Please enter an integer.");
                sc.nextLine();
            }
        }

        int size = (int) Math.pow(2, n);
        System.out.println("Board Size: " + size + "x" + size);
        return n;
    }

    private static int[] getValidatedDamagedCell(Scanner sc, int size) {
        int damageRow = -1;
        int damageCol = -1;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("Enter the row of the damaged cell (0-" + (size - 1) + "): ");
                damageRow = sc.nextInt();

                System.out.print("Enter the column of the damaged cell (0-" + (size - 1) + "): ");
                damageCol = sc.nextInt();

                if (damageRow < 0 || damageRow >= size || damageCol < 0 || damageCol >= size) {
                    System.out.println("Error: Coordinates must be within range [0, " + (size - 1) + "]. Please try again.");
                } else {
                    valid = true;
                }
            } catch (Exception e) {
                System.out.println("Error: Invalid input. Please enter integers.");
                sc.nextLine();
            }
        }

        return new int[]{damageRow, damageCol};
    }

    public static void tile(int size, int topRow, int topCol, int damageRow, int damageCol) {
        if (size == 1) {
            return;
        }

        int half = size / 2;
        int t = tileId++;

        // Top left
        if (damageRow < topRow + half && damageCol < topCol + half) {
            tile(half, topRow, topCol, damageRow, damageCol);
        } else {
            board[topRow + half - 1][topCol + half - 1] = t;
            tile(half, topRow, topCol, topRow + half - 1, topCol + half - 1);
        }

        // Top right
        if (damageRow < topRow + half && damageCol >= topCol + half) {
            tile(half, topRow, topCol + half, damageRow, damageCol);
        } else {
            board[topRow + half - 1][topCol + half] = t;
            tile(half, topRow, topCol + half, topRow + half - 1, topCol + half);
        }

        // Bottom left
        if (damageRow >= topRow + half && damageCol < topCol + half) {
            tile(half, topRow + half, topCol, damageRow, damageCol);
        } else {
            board[topRow + half][topCol + half - 1] = t;
            tile(half, topRow + half, topCol, topRow + half, topCol + half - 1);
        }

        // Bottom right
        if (damageRow >= topRow + half && damageCol >= topCol + half) {
            tile(half, topRow + half, topCol + half, damageRow, damageCol);
        } else {
            board[topRow + half][topCol + half] = t;
            tile(half, topRow + half, topCol + half, topRow + half, topCol + half);
        }
    }

    public static void printBoard(int size) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == -1) {
                    System.out.print(" XX ");
                } else {
                    System.out.printf("%3d ", board[i][j]);
                }
            }
            System.out.println();
        }
    }

    private static void displayPerformanceAnalysis(List<TestResult> results) {
        System.out.println("\n===============================================================");
        System.out.println("              PERFORMANCE ANALYSIS REPORT                      ");
        System.out.println("===============================================================");

        System.out.println("\nTest Results Summary:");
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-8s %-12s %-15s %-15s %-12s\n", "n", "Board Size", "Time (ms)", "Memory (KB)", "Trominoes");
        System.out.println("---------------------------------------------------------------");

        for (TestResult result : results) {
            System.out.printf("%-8d %-12s %-15.3f %-15d %-12d\n",
                    result.n,
                    result.size + "X" + result.size,
                    result.executionTime,
                    result.memoryUsed,
                    result.totalTiles);
        }

        System.out.println("\nObserved Performance Trends:");
        System.out.println("---------------------------------------------------------------");

        if (results.size() >= 2) {
            for (int i = 1; i < results.size(); i++) {
                TestResult prev = results.get(i - 1);
                TestResult curr = results.get(i);

                double timeGrowth = curr.executionTime / prev.executionTime;
                double expectedGrowth = Math.pow(4, curr.n - prev.n);

                System.out.printf("n=%d to n=%d: Time increased by %.2fx (expected ~%.2fx)\n",
                        prev.n, curr.n, timeGrowth, expectedGrowth);
            }
        }
    }

    static class TestResult {
        int n;
        int size;
        double executionTime;
        long memoryUsed;
        int totalTiles;

        TestResult(int n, int size, double executionTime, long memoryUsed, int totalTiles) {
            this.n = n;
            this.size = size;
            this.executionTime = executionTime;
            this.memoryUsed = memoryUsed;
            this.totalTiles = totalTiles;
        }
    }
}