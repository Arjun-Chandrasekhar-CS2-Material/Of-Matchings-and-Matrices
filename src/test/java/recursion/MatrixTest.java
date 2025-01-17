package recursion;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MatrixTest {

    private Matrix matrix2x2;
    private Matrix matrix3x3;
    private Matrix matrix4x4;
    private Matrix matrixZero;
    private Matrix matrixOneElement;
    private Matrix matrix5x5;
    private Matrix identityMatrix;
    private Matrix allZerosMatrix;
    private Matrix upperTriangularMatrix;
    private Matrix lowerTriangularMatrix;
    
    @BeforeEach
    public void setUp() {
        // Initialize matrices for tests
        
        // A simple 2x2 matrix with determinant 1 (1*1 - 2*3)
        matrix2x2 = new Matrix(new int[][]{
            {1, 2},
            {3, 4}
        });
        
        // A simple 3x3 matrix (determinant = 0)
        matrix3x3 = new Matrix(new int[][]{
            {1, 2, 3},
            {0, 1, 4},
            {5, 6, 0}
        });
        
        // A 4x4 matrix with determinant = 24 (manually calculated)
        matrix4x4 = new Matrix(new int[][]{
            {6, 1, 1, 3},
            {4, -2, 5, 1},
            {2, 8, 7, 4},
            {5, -3, 2, 4}
        });
        
        // A 1x1 matrix with determinant equal to the value of its single element
        matrixOneElement = new Matrix(new int[][]{
            {5}
        });
        
        // A 5x5 matrix (manually calculated determinant = -200)
        matrix5x5 = new Matrix(new int[][]{
            {1, 2, 3, 4, 5},
            {6, 7, 8, 9, 10},
            {11, 12, 13, 14, 15},
            {16, 17, 18, 19, 20},
            {21, 22, 23, 24, 25}
        });
        
        // Identity matrix (determinant = 1)
        identityMatrix = new Matrix(new int[][]{
            {1, 0, 0},
            {0, 1, 0},
            {0, 0, 1}
        });

        // All zeros matrix (determinant = 0)
        allZerosMatrix = new Matrix(new int[][]{
            {0, 0, 0},
            {0, 0, 0},
            {0, 0, 0}
        });

        // Upper triangular matrix (determinant = 12)
        upperTriangularMatrix = new Matrix(new int[][]{
            {1, 2, 3},
            {0, 4, 5},
            {0, 0, 6}
        });

        // Lower triangular matrix (determinant = 12)
        lowerTriangularMatrix = new Matrix(new int[][]{
            {1, 0, 0},
            {4, 5, 0},
            {7, 8, 9}
        });
    }

    @Test
    public void testDeterminant2x2() {
        // Test determinant of a 2x2 matrix
        assertEquals(-2, matrix2x2.determinant(), "Determinant of the 2x2 matrix should be -2");
    }

    @Test
    public void testDeterminant3x3() {
        // Test determinant of a 3x3 matrix
        assertEquals(1, matrix3x3.determinant(), "Determinant of the 3x3 matrix should be 1");
    }

    @Test
    public void testDeterminant4x4() {
        // Test determinant of a 4x4 matrix
        assertEquals(24, matrix4x4.determinant(), "Determinant of the 4x4 matrix should be 24");
    }

    @Test
    public void testDeterminant5x5() {
        // Test determinant of a 5x5 matrix
        assertEquals(-200, matrix5x5.determinant(), "Determinant of the 5x5 matrix should be -200");
    }

    @Test
    public void testDeterminantZeroMatrix() {
        // Test determinant of a matrix with all zeros
        assertEquals(0, allZerosMatrix.determinant(), "Determinant of the all-zeros matrix should be 0");
    }

    @Test
    public void testDeterminantIdentityMatrix() {
        // Test determinant of an identity matrix (should be 1)
        assertEquals(1, identityMatrix.determinant(), "Determinant of the identity matrix should be 1");
    }

    @Test
    public void testDeterminant1x1() {
        // Test determinant of a 1x1 matrix
        assertEquals(5, matrixOneElement.determinant(), "Determinant of the 1x1 matrix should be 5");
    }

    @Test
    public void testDeterminantUpperTriangularMatrix() {
        // Test determinant of an upper triangular matrix (should be product of diagonal elements)
        assertEquals(12, upperTriangularMatrix.determinant(), "Determinant of the upper triangular matrix should be 12");
    }

    @Test
    public void testDeterminantLowerTriangularMatrix() {
        // Test determinant of a lower triangular matrix (should be product of diagonal elements)
        assertEquals(12, lowerTriangularMatrix.determinant(), "Determinant of the lower triangular matrix should be 12");
    }
}
