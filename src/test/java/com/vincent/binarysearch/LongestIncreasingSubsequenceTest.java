package com.vincent.binarysearch;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestIncreasingSubsequenceTest {

    private LongestIncreasingSubsequence solution;

    @BeforeEach
    void setUp() {
        solution = new LongestIncreasingSubsequence();
    }

    @Test
    void basicCase() {
        assertEquals(4, solution.lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
    }

    @Test
    void allIncreasing() {
        assertEquals(4, solution.lengthOfLIS(new int[]{1, 2, 3, 4}));
    }

    @Test
    void allDecreasing() {
        assertEquals(1, solution.lengthOfLIS(new int[]{4, 3, 2, 1}));
    }

    @Test
    void allSame() {
        assertEquals(1, solution.lengthOfLIS(new int[]{7, 7, 7, 7}));
    }

    @Test
    void singleElement() {
        assertEquals(1, solution.lengthOfLIS(new int[]{10}));
    }

    @Test
    void twoElementsIncreasing() {
        assertEquals(2, solution.lengthOfLIS(new int[]{1, 2}));
    }

    @Test
    void twoElementsDecreasing() {
        assertEquals(1, solution.lengthOfLIS(new int[]{2, 1}));
    }

    @Test
    void mixedWithNegatives() {
        assertEquals(6, solution.lengthOfLIS(new int[]{-5, -2, 0, 3, 5, 10}));
    }

    @Test
    void longerMixed() {
        assertEquals(4, solution.lengthOfLIS(new int[]{0, 1, 0, 3, 2, 3}));
    }

    @Test
    void subsequenceNotContiguous() {
        assertEquals(3, solution.lengthOfLIS(new int[]{3, 1, 4, 1, 5}));
    }
}
