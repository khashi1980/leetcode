package org.code.challenges.leetcode.heap.medium;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SingleThreadedCPU1834Test {

    @Test
    void getOrder_whenMultipleTasksArriveWhileCpuBusy_returnsShortestProcessingOrder() {

        SingleThreadedCPU1834 solution = new SingleThreadedCPU1834();

        int[][] tasks = {
                {1, 10},
                {2, 2},
                {3, 1},
                {4, 5}
        };

        int[] expected = {0, 2, 1, 3};

        int[] actual = solution.getOrder(tasks);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void getOrder_whenAllTaskAvailableImmediately_returnsShortestProcessingOrder() {
        SingleThreadedCPU1834 solution = new SingleThreadedCPU1834();
        int[][] tasks = {
                {0, 3},
                {0, 1},
                {0, 2},
        };
        int[] expected = {1, 2, 0};
        int[] actual = solution.getOrder(tasks);
        assertArrayEquals(expected, actual);
    }

}