package recursion;

/*
 * Part 2 of the CS2 recursion project: Nussinov-style maximum-cardinality
 * non-crossing RNA base-pairing.
 *
 * Models an RNA strand as a linear sequence of bases (A, U, G, C) and computes
 * the maximum number of non-crossing Watson-Crick pairs (A-U and G-C). This is
 * a simplified combinatorial toy model for secondary structure and omits
 * minimum hairpin-loop distances, wobble pairs, and stacking energies.
 */
public class RnaFolding {

    /**
     * Returns the maximum number of non-crossing Watson-Crick base pairs
     * possible in the given RNA strand.
     * 
     * @param rna a String represent a linear RNA sequence
     * 
     * @return the maximum number of non-crossing base-pairings that are possible for rna
     */
    public static int maxBasePairs(String rna) {
        // TODO: Call maxBasePairsHelper with the full index range of rna.
        return 0;
    }

    /**
     * Computes the size of the largest non-crossing Watson-Crick matching in
     * rna within the substring spanning lo to hi (inclusive).
     *
     * Conceptually, this implements the interval-decomposition recurrence from
     * the worksheet: either skip the base at lo and solve the remaining
     * interval, or pair lo with a compatible base j later in the interval and
     * combine the optimal non-crossing matchings inside (lo + 1, j - 1) and
     * after (j + 1, hi).
     * 
     * @param rna a String represent a linear RNA sequence
     * 
     * @param lo the leftmost index of the substring of rna that we are currently examining
     * 
     * @param hi the rightmost index of the substring of rna that we are currently examining
     * 
     * @return the maximum number of non-crossing base-pairings that are possible within 
     * the sustring of rna spanning the indices lo to hi
     */
    private static int maxBasePairsHelper(String rna, int lo, int hi) {
        // TODO: Implement the base cases and recursive interval choices.
        return 0;
    }

    /**
     * Returns true if two RNA bases can form a Watson-Crick pair (A-U or G-C).
     */
    public static boolean isComplementary(char a, char b) {
        return (a == 'A' && b == 'U')
                || (a == 'U' && b == 'A')
                || (a == 'G' && b == 'C')
                || (a == 'C' && b == 'G');
    }
}
