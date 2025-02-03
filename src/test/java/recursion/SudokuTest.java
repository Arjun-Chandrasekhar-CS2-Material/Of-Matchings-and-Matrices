package recursion;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class SudokuTest {

    @Test
    void test4x4AlreadySolved() {
        int[][] grid = {
            {1, 2, 3, 4},
            {3, 4, 1, 2},
            {4, 3, 2, 1},
            {2, 1, 4, 3}
        };
        Sudoku sudoku = new Sudoku(grid);
        assertTrue(sudoku.solve());
        assertArrayEquals(grid, sudoku.getGrid());
    }

    @Test
    void test4x4UniqueSolution() {
        int[][] grid = {
            {0, 2, 3, 4},
            {3, 4, 1, 2},
            {4, 3, 2, 0},
            {2, 1, 4, 3}
        };
        Sudoku sudoku = new Sudoku(grid);
        assertTrue(sudoku.solve());
        assertArrayEquals(new int[][] {
            {1, 2, 3, 4},
            {3, 4, 1, 2},
            {4, 3, 2, 1},
            {2, 1, 4, 3}
        }, sudoku.getGrid());
    }

    @Test
    void test4x4UniqueSolution2() {
        int[][] grid = {
            {1, 0, 3, 4},
            {3, 4, 0, 2},
            {4, 3, 2, 0},
            {0, 1, 4, 3}
        };
        Sudoku sudoku = new Sudoku(grid);
        assertTrue(sudoku.solve());
        assertArrayEquals(new int[][] {
            {1, 2, 3, 4},
            {3, 4, 1, 2},
            {4, 3, 2, 1},
            {2, 1, 4, 3}
        }, sudoku.getGrid());
    }

    @Test
    void test4x4MultipleSolutions() {
        int[][] grid = {
            {0, 0, 3, 4},
            {3, 4, 0, 0},
            {4, 0, 0, 0},
            {0, 0, 4, 3}
        };
        Sudoku sudoku = new Sudoku(grid);
        assertFalse(sudoku.solve());
        assertArrayEquals(grid, sudoku.getGrid()); // Ensure the grid remains unchanged
    }

    void test4x4MultipleSolutions2() {
        int[][] grid = {
            {1, 0, 3, 0},
            {0, 3, 0, 1},
            {3, 0, 1, 0},
            {0, 1, 0, 3}
        };
        Sudoku sudoku = new Sudoku(grid);
        assertFalse(sudoku.solve());
        assertArrayEquals(grid, sudoku.getGrid()); // Ensure the grid remains unchanged
    }

    @Test
    void test4x4NoSolution() {
        int[][] grid = {
            {1, 2, 3, 4},
            {3, 4, 0, 0},
            {4, 0, 0, 0},
            {2, 0, 0, 0}
        };
        Sudoku sudoku = new Sudoku(grid);
        assertFalse(sudoku.solve());
        assertArrayEquals(grid, sudoku.getGrid()); // Ensure the grid remains unchanged
    }


    @Test
    void test9x9AlreadySolved() {
        int[][] grid = {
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
        Sudoku sudoku = new Sudoku(grid);
        assertTrue(sudoku.solve());
        assertArrayEquals(grid, sudoku.getGrid());
    }

    @Test
    void test9x9UniqueSolution() {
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
        assertTrue(sudoku.solve());
        assertArrayEquals(new int[][] {
            {5, 3, 4, 6, 7, 8, 9, 1, 2},
            {6, 7, 2, 1, 9, 5, 3, 4, 8},
            {1, 9, 8, 3, 4, 2, 5, 6, 7},
            {8, 5, 9, 7, 6, 1, 4, 2, 3},
            {4, 2, 6, 8, 5, 3, 7, 9, 1},
            {7, 1, 3, 9, 2, 4, 8, 5, 6},
            {9, 6, 1, 5, 3, 7, 2, 8, 4},
            {2, 8, 7, 4, 1, 9, 6, 3, 5},
            {3, 4, 5, 2, 8, 6, 1, 7, 9}
        }, sudoku.getGrid());
    }

    @Test
    void test9x9UniqueSolution2() {
        int[][] grid = {
            {8, 7, 6, 9, 0, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 6, 0, 0, 0},
            {0, 4, 0, 3, 0, 5, 8, 0, 0},
            {4, 0, 0, 0, 0, 0, 2, 1, 0},
            {0, 9, 0, 5, 0, 0, 0, 0, 0},
            {0, 5, 0, 0, 4, 0, 3, 0, 6},
            {0, 2, 9, 0, 0, 0, 0, 0, 8},
            {0, 0, 4, 6, 9, 0, 1, 7, 3},
            {0, 0, 0, 0, 0, 1, 0, 0, 4}
        };
        Sudoku sudoku = new Sudoku(grid);
        assertTrue(sudoku.solve());
        assertArrayEquals(new int[][] {
            {8, 7, 6, 9, 1, 4, 5, 3, 2},
            {3, 1, 5, 2, 8, 6, 7, 4, 9},
            {9, 4, 2, 3, 7, 5, 8, 6, 1},
            {4, 3, 8, 7, 6, 9, 2, 1, 5},
            {6, 9, 1, 5, 2, 3, 4, 8, 7},
            {2, 5, 7, 1, 4, 8, 3, 9, 6},
            {1, 2, 9, 4, 3, 7, 6, 5, 8},
            {5, 8, 4, 6, 9, 2, 1, 7, 3},
            {7, 6, 3, 8, 5, 1, 9, 2, 4}
        }, sudoku.getGrid());
    }

    @Test
    void test9x9UniqueSolution3() {
        int[][] grid = {
            {7, 4, 0, 0, 3, 0, 0, 1, 0},
            {0, 1, 9, 0, 6, 8, 5, 0, 2},
            {0, 0, 0, 0, 0, 4, 3, 0, 0},
            {0, 5, 6, 3, 7, 0, 0, 0, 1},
            {0, 0, 1, 8, 0, 0, 0, 9, 5},
            {0, 9, 0, 0, 2, 0, 6, 0, 0},
            {1, 0, 3, 4, 0, 7, 2, 0, 0},
            {5, 0, 0, 2, 0, 0, 0, 0, 8},
            {0, 8, 0, 0, 0, 1, 4, 7, 0}
        };
        Sudoku sudoku = new Sudoku(grid);
        assertTrue(sudoku.solve());
        assertArrayEquals(new int[][] {
            {7, 4, 8, 5, 3, 2, 9, 1, 6},
            {3, 1, 9, 7, 6, 8, 5, 4, 2},
            {6, 2, 5, 9, 1, 4, 3, 8, 7},
            {4, 5, 6, 3, 7, 9, 8, 2, 1},
            {2, 3, 1, 8, 4, 6, 7, 9, 5},
            {8, 9, 7, 1, 2, 5, 6, 3, 4},
            {1, 6, 3, 4, 8, 7, 2, 5, 9},
            {5, 7, 4, 2, 9, 3, 1, 6, 8},
            {9, 8, 2, 6, 5, 1, 4, 7, 3}
        }, sudoku.getGrid());
    }

    @Test
    void test9x9NoSolutionValidInitialConfig() {
        int[][] grid = {
            {5, 1, 6, 8, 4, 9, 7, 3, 2},
            {3, 0, 7, 6, 2, 5, 4, 8, 9},
            {8, 9, 4, 7, 3, 1, 5, 6, 0},
            {1, 3, 5, 0, 6, 2, 9, 7, 4},
            {4, 7, 2, 5, 9, 8, 6, 1, 3},
            {9, 6, 8, 3, 1, 7, 2, 5, 0},
            {2, 5, 9, 1, 8, 6, 0, 4, 7},
            {6, 8, 3, 4, 7, 0, 1, 9, 5},
            {7, 4, 1, 9, 5, 3, 8, 2, 6}
        };
        Sudoku sudoku = new Sudoku(grid);
        assertFalse(sudoku.solve());
        assertArrayEquals(grid, sudoku.getGrid()); // Ensure the grid remains unchanged
    }

    @Test
    void test9x9MultipleSolutions() {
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
        assertTrue(sudoku.solve());
        
        // Since there are multiple solutions, we can only check that the solution is valid
        assertTrue(sudoku.isValidSolution());
        assertArrayEquals(grid, sudoku.getGrid()); // Ensure the grid remains unchanged
    }
}
