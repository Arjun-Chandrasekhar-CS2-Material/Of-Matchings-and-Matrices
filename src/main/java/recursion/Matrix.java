package recursion;

/**
 * A class that represents a matrix using a 2-D array.
 * It provides a constructor to initialize the matrix and a method
 * for calculating the determinant of the matrix (to be implemented).
 */
public class Matrix {

    private int[][] matrix;

    /**
     * Constructs a Matrix object with the specified 2-D array.
     * 
     * @param matrix A 2-D array representing the matrix.
     */
    public Matrix(int[][] matrix) {
        this.matrix = matrix;
    }

    /**
     * Calculates the determinant of the matrix.
     * The implementation of this method is left to the students.
     * 
     * @return The determinant of the matrix.
     * @throws IllegalArgumentException if the matrix is not square.
     */
    public int determinant() {
        // Method body left blank for students to implement.
        // The implementation should calculate and return the determinant of the matrix.
        // Ensure that the matrix is square before attempting to calculate the determinant.
        return 0;  // Placeholder return value
    }

    /**
     * Gets the matrix as a 2-D array.
     * 
     * @return A 2-D array representing the matrix.
     */
    public int[][] getMatrix() {
        return matrix;
    }
}
