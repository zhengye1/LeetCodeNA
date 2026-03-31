package com.vincent.binarysearch;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HeatersTest {

    private Heaters solution;

    @BeforeEach
    void setUp() {
        solution = new Heaters();
    }

    @Test
    void basicCase() {
        assertEquals(1, solution.findRadius(new int[]{1, 2, 3}, new int[]{2}));
    }

    @Test
    void twoHeaters() {
        assertEquals(1, solution.findRadius(new int[]{1, 2, 3, 4}, new int[]{1, 4}));
    }

    @Test
    void heaterCoversAll() {
        assertEquals(0, solution.findRadius(new int[]{1, 2, 3}, new int[]{1, 2, 3}));
    }

    @Test
    void singleHouseAndHeater() {
        assertEquals(0, solution.findRadius(new int[]{5}, new int[]{5}));
    }

    @Test
    void houseBeforeAllHeaters() {
        assertEquals(3, solution.findRadius(new int[]{1}, new int[]{4}));
    }

    @Test
    void houseAfterAllHeaters() {
        assertEquals(5, solution.findRadius(new int[]{10}, new int[]{5}));
    }

    @Test
    void unsortedInput() {
        // Houses and heaters may not be sorted
        assertEquals(1, solution.findRadius(new int[]{3, 1, 2}, new int[]{2}));
    }

    @Test
    void largeGap() {
        assertEquals(999999999, solution.findRadius(new int[]{1, 1000000000}, new int[]{1}));
    }

    @Test
    void multipleHousesOneHeater() {
        assertEquals(4, solution.findRadius(new int[]{1, 2, 3, 5}, new int[]{1}));
    }
}
