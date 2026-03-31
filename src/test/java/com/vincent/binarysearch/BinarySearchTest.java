package com.vincent.binarysearch;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTest {

    private BinarySearch solution;

    @BeforeEach
    void setUp() {
        solution = new BinarySearch();
    }

    @Test
    void targetInMiddle() {
        assertEquals(3, solution.search(new int[]{-1, 0, 3, 5, 9, 12}, 5));
    }

    @Test
    void targetAtBeginning() {
        assertEquals(0, solution.search(new int[]{-1, 0, 3, 5, 9, 12}, -1));
    }

    @Test
    void targetAtEnd() {
        assertEquals(5, solution.search(new int[]{-1, 0, 3, 5, 9, 12}, 12));
    }

    @Test
    void targetNotFound() {
        assertEquals(-1, solution.search(new int[]{-1, 0, 3, 5, 9, 12}, 2));
    }

    @Test
    void singleElementFound() {
        assertEquals(0, solution.search(new int[]{5}, 5));
    }

    @Test
    void singleElementNotFound() {
        assertEquals(-1, solution.search(new int[]{5}, 3));
    }

    @Test
    void twoElementsFoundFirst() {
        assertEquals(0, solution.search(new int[]{1, 2}, 1));
    }

    @Test
    void twoElementsFoundSecond() {
        assertEquals(1, solution.search(new int[]{1, 2}, 2));
    }

    @Test
    void targetSmallerThanAll() {
        assertEquals(-1, solution.search(new int[]{2, 5, 8}, 1));
    }

    @Test
    void targetLargerThanAll() {
        assertEquals(-1, solution.search(new int[]{2, 5, 8}, 10));
    }

    @Test
    void negativeNumbers() {
        assertEquals(1, solution.search(new int[]{-10, -5, -2, 0, 3}, -5));
    }
}
