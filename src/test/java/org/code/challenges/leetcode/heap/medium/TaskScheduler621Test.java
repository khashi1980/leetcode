package org.code.challenges.leetcode.heap.medium;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskScheduler621Test {

    @Test
    public void leastInterval_whenNotEnoughTasksToFillCycle_addsIdleTime() {
        TaskScheduler621 solution = new TaskScheduler621();
        char[] tasks = {'A', 'A', 'A'};
        int n = 2;

        int expected = 7;
        int actual = solution.leastInterval(tasks, n);

        assertEquals(expected, actual);
    }


}