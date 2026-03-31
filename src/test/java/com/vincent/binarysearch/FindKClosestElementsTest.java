package com.vincent.binarysearch;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FindKClosestElementsTest {

    private FindKClosestElements solution;

    @BeforeEach
    void setUp() {
        solution = new FindKClosestElements();
    }

    @Test
    void basicCase() {
        assertEquals(List.of(1, 2, 3, 4), solution.findClosestElements(new int[]{1, 2, 3, 4, 5}, 4, 3));
    }

    @Test
    void targetSmallerThanAll() {
        assertEquals(List.of(1, 2, 3, 4), solution.findClosestElements(new int[]{1, 2, 3, 4, 5}, 4, -1));
    }

    @Test
    void targetLargerThanAll() {
        assertEquals(List.of(2, 3, 4, 5), solution.findClosestElements(new int[]{1, 2, 3, 4, 5}, 4, 100));
    }

    @Test
    void kEqualsArrayLength() {
        assertEquals(List.of(1, 2, 3), solution.findClosestElements(new int[]{1, 2, 3}, 3, 2));
    }

    @Test
    void singleElement() {
        assertEquals(List.of(5), solution.findClosestElements(new int[]{5}, 1, 5));
    }

    @Test
    void tieBreakPreferSmaller() {
        // x=3, both 2 and 4 are distance 1. Prefer smaller (2).
        assertEquals(List.of(1, 2, 3), solution.findClosestElements(new int[]{1, 2, 3, 4, 5}, 3, 3));
    }

    @Test
    void targetNotInArray() {
        assertEquals(List.of(3, 4), solution.findClosestElements(new int[]{1, 3, 4, 7, 9}, 2, 5));
    }

    @Test
    void targetExactMatch() {
        assertEquals(List.of(10), solution.findClosestElements(new int[]{1, 5, 10, 15, 20}, 1, 10));
    }

    @Test
    void negativeNumbers() {
        assertEquals(List.of(-2, -1, 0), solution.findClosestElements(new int[]{-5, -2, -1, 0, 3, 7}, 3, -1));
    }
}
