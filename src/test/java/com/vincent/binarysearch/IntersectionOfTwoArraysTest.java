package com.vincent.binarysearch;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class IntersectionOfTwoArraysTest {

    private IntersectionOfTwoArrays solution;

    @BeforeEach
    void setUp() {
        solution = new IntersectionOfTwoArrays();
    }

    private void assertIntersection(int[] expected, int[] result) {
        Arrays.sort(expected);
        Arrays.sort(result);
        assertArrayEquals(expected, result);
    }

    @Test
    void basicIntersection() {
        assertIntersection(new int[]{2}, solution.intersection(new int[]{1, 2, 2, 1}, new int[]{2, 2}));
    }

    @Test
    void multipleCommonElements() {
        assertIntersection(new int[]{4, 9}, solution.intersection(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4}));
    }

    @Test
    void noIntersection() {
        assertIntersection(new int[]{}, solution.intersection(new int[]{1, 2, 3}, new int[]{4, 5, 6}));
    }

    @Test
    void identicalArrays() {
        assertIntersection(new int[]{1, 2, 3}, solution.intersection(new int[]{1, 2, 3}, new int[]{1, 2, 3}));
    }

    @Test
    void oneEmpty() {
        assertIntersection(new int[]{}, solution.intersection(new int[]{}, new int[]{1, 2, 3}));
    }

    @Test
    void bothEmpty() {
        assertIntersection(new int[]{}, solution.intersection(new int[]{}, new int[]{}));
    }

    @Test
    void singleElementMatch() {
        assertIntersection(new int[]{5}, solution.intersection(new int[]{5}, new int[]{5}));
    }

    @Test
    void singleElementNoMatch() {
        assertIntersection(new int[]{}, solution.intersection(new int[]{5}, new int[]{3}));
    }

    @Test
    void duplicatesInBothButUniqueResult() {
        assertIntersection(new int[]{2}, solution.intersection(new int[]{2, 2, 2}, new int[]{2, 2}));
    }

    @Test
    void largeRange() {
        assertIntersection(new int[]{1000}, solution.intersection(new int[]{1, 1000}, new int[]{1000, 999}));
    }
}
