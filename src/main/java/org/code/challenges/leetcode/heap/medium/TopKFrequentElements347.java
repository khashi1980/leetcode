package org.code.challenges.leetcode.heap.medium;

import java.util.PriorityQueue;
import java.util.Queue;

public class TopKFrequentElements347 {
    public int[] topKFrequent(int[] nums, int k) {


        Queue<Integer> queue = new PriorityQueue<>();

        for (int i : nums) {
            queue.add(i);
            if (queue.size() > k) {
                queue.remove(i);
            }
        }

        int[] result = new int[k];
        int i = 0;


        while (!queue.isEmpty()) {
            i++;
            result[i] = queue.poll();
        }

        return result;
    }
}
