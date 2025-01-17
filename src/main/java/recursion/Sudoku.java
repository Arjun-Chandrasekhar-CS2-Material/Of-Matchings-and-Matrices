package recursion;

import java.util.ArrayList;

public class Sudoku
{
    private int[][] grid;
    
    /**
     * Parameterized constructor that allows the user to create a Sudoku object and initialize
     * it with from the contents of a 2-D array. Note that this does not have to be a 9x9
     * Sudoku, it can be 4x4, 16x16; all we need is for the dimensions to be a square number
     *
     * @param arr - the 2-D array containing the grid contents
     */
    public Sudoku(int[][] arr)
    {
        this.grid = arr;
    }

    /*
     * Standard getter method that allows us to retrive the grid contents
     *
     * We will use it for testing purposes to make sure that the grid contains the
     * correct contents after we call the solve method
     */
    public int[][] getGrid()
    {
        return this.grid;
    }
    
    /*
     * Attempts to find a unique solution to the sudoku puzzle. It will output true if
     * it managed to find a unique solution. It will output false if the puzzle cannot
     * be solved, or if more than one solution exists.
     * 
     * You should use recursive backtracking to attempt to solve it. 
     * 
     * Write a helper method that attempts to solve it starting from a particular point
     * 
     * Then, this method will attempt to use your helper method to attempt to solve it
     * starting from the first square
     * 
     * If you manage to solve the grid, then you should leave the solution in the array
     * 
     * If you did not manage to solve the grid, or if there are multiple solutions,
     * then you should leave the array as it was before
     * 
     * @return true if a solution was found, and false otherwise
     */
    public boolean solve()
    {
        // TODO: fill in this method (and any helper methods that you need)
        return false;
    }
    
}