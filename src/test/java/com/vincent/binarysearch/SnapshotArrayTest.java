package com.vincent.binarysearch;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SnapshotArrayTest {

    @Test
    void basicUsage() {
        SnapshotArray arr = new SnapshotArray(3);
        arr.set(0, 5);
        assertEquals(0, arr.snap());
        arr.set(0, 6);
        assertEquals(5, arr.get(0, 0));
    }

    @Test
    void defaultValueIsZero() {
        SnapshotArray arr = new SnapshotArray(3);
        assertEquals(0, arr.snap());
        assertEquals(0, arr.get(0, 0));
        assertEquals(0, arr.get(1, 0));
        assertEquals(0, arr.get(2, 0));
    }

    @Test
    void multipleSnapshots() {
        SnapshotArray arr = new SnapshotArray(2);
        arr.set(0, 1);
        assertEquals(0, arr.snap()); // snap 0
        arr.set(0, 2);
        assertEquals(1, arr.snap()); // snap 1
        arr.set(0, 3);
        assertEquals(2, arr.snap()); // snap 2

        assertEquals(1, arr.get(0, 0));
        assertEquals(2, arr.get(0, 1));
        assertEquals(3, arr.get(0, 2));
    }

    @Test
    void multipleSetsBetweenSnaps() {
        SnapshotArray arr = new SnapshotArray(1);
        arr.set(0, 10);
        arr.set(0, 20);
        arr.set(0, 30);
        assertEquals(0, arr.snap());
        assertEquals(30, arr.get(0, 0)); // last set wins
    }

    @Test
    void noSetBeforeSnap() {
        SnapshotArray arr = new SnapshotArray(3);
        assertEquals(0, arr.snap());
        assertEquals(1, arr.snap());
        assertEquals(0, arr.get(0, 0));
        assertEquals(0, arr.get(0, 1));
    }

    @Test
    void setDifferentIndices() {
        SnapshotArray arr = new SnapshotArray(3);
        arr.set(0, 10);
        arr.set(1, 20);
        arr.set(2, 30);
        assertEquals(0, arr.snap());

        assertEquals(10, arr.get(0, 0));
        assertEquals(20, arr.get(1, 0));
        assertEquals(30, arr.get(2, 0));
    }

    @Test
    void getOlderSnapshotAfterUpdate() {
        SnapshotArray arr = new SnapshotArray(1);
        arr.set(0, 100);
        assertEquals(0, arr.snap());
        arr.set(0, 200);
        assertEquals(1, arr.snap());

        // older snapshot unchanged
        assertEquals(100, arr.get(0, 0));
        assertEquals(200, arr.get(0, 1));
    }

    @Test
    void snapIdIncrementsCorrectly() {
        SnapshotArray arr = new SnapshotArray(1);
        assertEquals(0, arr.snap());
        assertEquals(1, arr.snap());
        assertEquals(2, arr.snap());
        assertEquals(3, arr.snap());
    }
}
