package com.vincent.binarysearch;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SearchInRotatedSortedArrayTest {

    private SearchInRotatedSortedArray solution;

    @BeforeEach
    void setUp() {
        solution = new SearchInRotatedSortedArray();
    }

    @Test
    void targetInLeftPortion() {
        assertEquals(4, solution.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));
    }

    @Test
    void targetNotFound() {
        assertEquals(-1, solution.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3));
    }

    @Test
    void singleElementFound() {
        assertEquals(0, solution.search(new int[]{1}, 1));
    }

    @Test
    void singleElementNotFound() {
        assertEquals(-1, solution.search(new int[]{1}, 0));
    }

    @Test
    void noRotation() {
        assertEquals(2, solution.search(new int[]{1, 2, 3, 4, 5}, 3));
    }

    @Test
    void rotatedByOne() {
        assertEquals(0, solution.search(new int[]{5, 1, 2, 3, 4}, 5));
    }

    @Test
    void targetIsMinimum() {
        assertEquals(4, solution.search(new int[]{3, 4, 5, 6, 1}, 1));
    }

    @Test
    void targetIsMaximum() {
        assertEquals(3, solution.search(new int[]{3, 4, 5, 6, 1}, 6));
    }

    @Test
    void twoElementsRotated() {
        assertEquals(1, solution.search(new int[]{2, 1}, 1));
    }

    @Test
    void twoElementsNotRotated() {
        assertEquals(0, solution.search(new int[]{1, 2}, 1));
    }

    @Test
    void targetAtPivot() {
        assertEquals(0, solution.search(new int[]{6, 7, 0, 1, 2, 4, 5}, 6));
    }
}
