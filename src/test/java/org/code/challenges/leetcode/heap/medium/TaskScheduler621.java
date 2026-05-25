package org.code.challenges.leetcode.heap.medium;

import java.util.*;

public class TaskScheduler621 {

    public int leastInterval(char[] tasks, int n) {

        Map<Character, Integer> freqMap = new HashMap<>();

        for (char c : tasks) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[1] - a[1]);

        for (char c : freqMap.keySet()) {
            maxHeap.offer(new int[]{c, freqMap.get(c)});
        }

        int time = 0;

        Queue<int[]> waitQueue = new LinkedList<>();


        while (!maxHeap.isEmpty() || !waitQueue.isEmpty()) {
            time++;

            if (!maxHeap.isEmpty()) {
                int[] cur = maxHeap.poll();

                cur[1]--;

                if (cur[1] > 0) {
                    waitQueue.offer(new int[]{cur[0], cur[1], time + n});
                }
            }


            if (!waitQueue.isEmpty() && waitQueue.peek()[2] == time) {
                maxHeap.offer(new int[]{waitQueue.peek()[0], waitQueue.poll()[1]});

            }
        }

        return time;

    }


  

    }
