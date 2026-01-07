# L-Shape Tiling (Tromino Tiling) - Divide & Conquer

This project implements the **L-Shape Tiling (Tromino Tiling)** algorithm using a **Divide and Conquer** approach. It was developed as a term project for the **Data Structures and Algorithms** course (2nd Year Computer Engineering).

## 📖 Project Overview
The L-Shape Tiling problem involves covering a grid of size $2^n \times 2^n$ with L-shaped trominoes (tiles made of 3 unit squares), leaving exactly one cell empty (the "damaged" cell).

**Key Features:**
* **Recursive Algorithm:** Uses Divide & Conquer to recursively solve sub-problems.
* **Performance Analysis:** Measures execution time (nanoseconds/milliseconds) and memory usage for different values of $n$.
* **Robustness:** Includes input validation for board size and coordinates.
* **Visualization:** Prints the tiled board to the console with unique IDs for each tromino.

## 🚀 How It Works
1.  **Divide:** The board is divided into four equal quadrants.
2.  **Place Center Tromino:** An L-tromino is placed at the center to cover the corners of the three quadrants that *do not* contain the damaged cell. This creates "artificial" damaged cells in those quadrants.
3.  **Conquer:** The algorithm recursively solves the problem for each of the four quadrants until the base case ($1 \times 1$ board) is reached.

## 📊 Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time Complexity** | $O(N^2)$ | where $N = 2^n$. The algorithm visits every cell in the grid exactly once. Equivalently $O(4^n)$. |
| **Space Complexity** | $O(N^2)$ | Due to the $N \times N$ matrix storage. The recursion stack depth is $O(n)$. |

## 🛠️ Installation & Usage

### Prerequisites
* Java Development Kit (JDK) 8 or higher.

### Running the Project
1.  Clone the repository:
    ```bash
    git clone [https://github.com/MehmethanUral/l-shape-tiling.git](https://github.com/MehmethanUral/l-shape-tiling.git)
    ```
2.  Compile the Java file:
    ```bash
    javac LShapeTilingPhase2.java
    ```
3.  Run the application:
    ```bash
    java LShapeTilingPhase2
    ```

## 📝 Example Output

```text
n values: 3 (Board Size: 8x8)
Execution time: 0.245 ms
Memory used: 1024 KB
Total L-Trominoes used: 21

--- TILED BOARD ---
 XX   2   3   3   7   7   8   8 
  2   2   1   3   7   6   6   8 
  4   1   1   5   9   6  10  10 
  4   4   5   5   9   9  10  11 
 ...

```
## Author

Mehmethan Ural

Computer Engineering 

Data Structures and Algorithms Project