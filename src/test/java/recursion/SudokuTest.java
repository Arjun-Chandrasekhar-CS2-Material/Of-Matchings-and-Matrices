import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class SudokuTest {

    /**
     * Test for the countSolutions method with an empty 4x4 Sudoku grid.
     * Verifies that the method returns 288 solutions for a standard 4x4 grid.
     */
    @Test
    public void testCountSolutionsEmpty4x4Grid() {
        int[][] emptyGrid = new int[4][4]; // Standard 4x4 Sudoku
        Sudoku sudoku = new Sudoku(emptyGrid);
        assertDoesNotThrow(() -> {
            int solutions = sudoku.countSolutions();
            assertEquals(288, solutions, "Incorrect number of solutions for an empty 4x4 grid.");
        });
    }

    /**
     * Test for the countSolutions method with a grid having one empty square.
     * Verifies that the method returns exactly one solution.
     */
    @Test
    public void testCountSolutionsOneEmptySquare() {
        int[][] grid = {
            {1, 2, 3, 4},
            {3, 4, 1, 2},
            {2, 3, 4, 1},
            {4, 1, 2, 0} // One empty square
        };
        Sudoku sudoku = new Sudoku(grid);
        assertDoesNotThrow(() -> {
            int solutions = sudoku.countSolutions();
            assertEquals(1, solutions, "Incorrect number of solutions for a grid with one empty square.");
        });
    }

    /**
     * Test for the countSolutions method with a non-trivial 9x9 Sudoku grid having one unique solution.
     */
    @Test
    public void testCountSolutionsUnique9x9Solution() {
        int[][] grid = {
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
        Sudoku sudoku = new Sudoku(grid);
        int solutions = sudoku.countSolutions();
        assertEquals(1, solutions, "Incorrect number of solutions for the given 9x9 grid.")
    }

    @Test
    public void testCountSolutionsTwoSolutions() {
        int[][] gridWithTwoSolutions = {
            {5, 1, 6, 8, 4, 9, 7, 3, 2},
            {3, 0, 7, 6, 0, 5, 0, 0, 0},
            {8, 0, 9, 7, 0, 0, 0, 6, 5},
            {1, 3, 5, 0, 6, 0, 9, 0, 7},
            {4, 7, 2, 5, 9, 1, 0, 0, 6},
            {9, 6, 8, 3, 7, 0, 0, 5, 0},
            {2, 5, 3, 1, 8, 6, 0, 7, 4},
            {6, 8, 4, 2, 5, 7, 0, 0, 0},
            {7, 9, 1, 0, 3, 4, 6, 0, 0}
        };
        Sudoku sudoku = new Sudoku(gridWithTwoSolutions);
        int solutions = sudoku.countSolutions();
        assertEquals(2, solutions, "The grid should have exactly two solutions.");

    }

}
