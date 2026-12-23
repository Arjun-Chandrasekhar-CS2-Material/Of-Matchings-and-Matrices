package recursion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RnaFoldingTest {

    @Test
    void testEmpty() {
        assertEquals(0, RnaFolding.maxBasePairs(""));
    }

    @Test
    void testSingleA() {
        assertEquals(0, RnaFolding.maxBasePairs("A"));
    }

    @Test
    void testSingleU() {
        assertEquals(0, RnaFolding.maxBasePairs("U"));
    }

    @Test
    void testAAAA() {
        assertEquals(0, RnaFolding.maxBasePairs("AAAA"));
    }

    @Test
    void testAU() {
        assertEquals(1, RnaFolding.maxBasePairs("AU"));
    }

    @Test
    void testGC() {
        assertEquals(1, RnaFolding.maxBasePairs("GC"));
    }

    @Test
    void testGCGC() {
        assertEquals(2, RnaFolding.maxBasePairs("GCGC"));
    }

    @Test
    void testGCAUGC() {
        assertEquals(3, RnaFolding.maxBasePairs("GCAUGC"));
    }

    @Test
    void testGAUC() {
        assertEquals(2, RnaFolding.maxBasePairs("GAUC"));
    }

    @Test
    void testGGCC() {
        assertEquals(2, RnaFolding.maxBasePairs("GGCC"));
    }

    @Test
    void testGGCCUU() {
        assertEquals(2, RnaFolding.maxBasePairs("GGCCUU"));
    }

    @Test
    void testGGAAUUCC() {
        assertEquals(4, RnaFolding.maxBasePairs("GGAAUUCC"));
    }

    @Test
    void testACCGUUGG() {
        assertEquals(2, RnaFolding.maxBasePairs("ACCGUUGG"));
    }

    @Test
    void testACGUACGU() {
        assertEquals(4, RnaFolding.maxBasePairs("ACGUACGU"));
    }

    @Test
    void testACUGAUUAG() {
        assertEquals(3, RnaFolding.maxBasePairs("ACUGAUUAG"));
    }

    @Test
    void testGGAAUUCAC() {
        assertEquals(4, RnaFolding.maxBasePairs("GGAAUUCAC"));
    }

    @Test
    void testGAUCGGCC() {
        assertEquals(4, RnaFolding.maxBasePairs("GAUCGGCC"));
    }

    @Test
    void testGCAAUGCU() {
        assertEquals(4, RnaFolding.maxBasePairs("GCAAUGCU"));
    }

    @Test
    void testGGAAUUCCC() {
        assertEquals(4, RnaFolding.maxBasePairs("GGAAUUCCC"));
    }

    @Test
    void testGGAAUUCCU() {
        assertEquals(4, RnaFolding.maxBasePairs("GGAAUUCCU"));
    }

    @Test
    void testAGGAAUUCC() {
        assertEquals(4, RnaFolding.maxBasePairs("AGGAAUUCC"));
    }

    @Test
    void testUGGAAUUCC() {
        assertEquals(4, RnaFolding.maxBasePairs("UGGAAUUCC"));
    }

    @Test
    public void testWorksheetCustomRna() {
        // Write a test for the RNA sequence and partner-verified max pair count from your in-class worksheet.
        
    }

}
