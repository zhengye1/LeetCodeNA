package com.vincent.binarysearch;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MissingNumberTest {

    private MissingNumber solution;

    @BeforeEach
    void setUp() {
        solution = new MissingNumber();
    }

    @Test
    void missingMiddle() {
        assertEquals(2, solution.missingNumber(new int[]{3, 0, 1}));
    }

    @Test
    void missingLast() {
        assertEquals(2, solution.missingNumber(new int[]{0, 1}));
    }

    @Test
    void missingFromLarger() {
        assertEquals(8, solution.missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1}));
    }

    @Test
    void missingZero() {
        assertEquals(0, solution.missingNumber(new int[]{1}));
    }

    @Test
    void singleElementZero() {
        assertEquals(1, solution.missingNumber(new int[]{0}));
    }

    @Test
    void missingFirst() {
        assertEquals(0, solution.missingNumber(new int[]{1, 2, 3}));
    }

    @Test
    void missingLastInSequence() {
        assertEquals(3, solution.missingNumber(new int[]{0, 1, 2}));
    }

    @Test
    void twoElementsMissingMiddle() {
        assertEquals(1, solution.missingNumber(new int[]{0, 2}));
    }
}
