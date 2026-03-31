package com.vincent.binarysearch;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KokoEatingBananasTest {

    private KokoEatingBananas solution;

    @BeforeEach
    void setUp() {
        solution = new KokoEatingBananas();
    }

    @Test
    void basicCase() {
        assertEquals(4, solution.minEatingSpeed(new int[]{3, 6, 7, 11}, 8));
    }

    @Test
    void tightHours() {
        assertEquals(30, solution.minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5));
    }

    @Test
    void relaxedHours() {
        assertEquals(23, solution.minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 6));
    }

    @Test
    void singlePile() {
        assertEquals(5, solution.minEatingSpeed(new int[]{5}, 1));
    }

    @Test
    void singlePileMultipleHours() {
        assertEquals(3, solution.minEatingSpeed(new int[]{5}, 2));
    }

    @Test
    void allSamePiles() {
        assertEquals(4, solution.minEatingSpeed(new int[]{4, 4, 4}, 3));
    }

    @Test
    void exactlyEnoughHours() {
        // h == number of piles, must eat max pile size per hour
        assertEquals(10, solution.minEatingSpeed(new int[]{1, 5, 10}, 3));
    }

    @Test
    void manyHours() {
        assertEquals(1, solution.minEatingSpeed(new int[]{1, 1, 1}, 100));
    }

    @Test
    void largePile() {
        assertEquals(500000000, solution.minEatingSpeed(new int[]{1000000000}, 2));
    }
}
