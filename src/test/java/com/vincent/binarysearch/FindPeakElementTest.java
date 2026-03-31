package com.vincent.binarysearch;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FindPeakElementTest {

    private FindPeakElement solution;

    @BeforeEach
    void setUp() {
        solution = new FindPeakElement();
    }

    private boolean isPeak(int[] nums, int index) {
        if (index < 0 || index >= nums.length) return false;
        boolean leftOk = (index == 0) || nums[index] > nums[index - 1];
        boolean rightOk = (index == nums.length - 1) || nums[index] > nums[index + 1];
        return leftOk && rightOk;
    }

    @Test
    void singleElement() {
        int[] nums = {1};
        assertTrue(isPeak(nums, solution.findPeakElement(nums)));
    }

    @Test
    void peakAtEnd() {
        int[] nums = {1, 2, 3};
        assertTrue(isPeak(nums, solution.findPeakElement(nums)));
    }

    @Test
    void peakAtBeginning() {
        int[] nums = {3, 2, 1};
        assertTrue(isPeak(nums, solution.findPeakElement(nums)));
    }

    @Test
    void peakInMiddle() {
        int[] nums = {1, 2, 3, 1};
        assertTrue(isPeak(nums, solution.findPeakElement(nums)));
    }

    @Test
    void multiplePeaks() {
        int[] nums = {1, 2, 1, 3, 5, 6, 4};
        assertTrue(isPeak(nums, solution.findPeakElement(nums)));
    }

    @Test
    void twoElementsAscending() {
        int[] nums = {1, 2};
        assertTrue(isPeak(nums, solution.findPeakElement(nums)));
    }

    @Test
    void twoElementsDescending() {
        int[] nums = {2, 1};
        assertTrue(isPeak(nums, solution.findPeakElement(nums)));
    }

    @Test
    void largeValues() {
        int[] nums = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        assertTrue(isPeak(nums, solution.findPeakElement(nums)));
    }

    @Test
    void valleyThenPeak() {
        int[] nums = {5, 1, 5};
        assertTrue(isPeak(nums, solution.findPeakElement(nums)));
    }
}
