package org.code.challenges.leetcode.heap.easy;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class MeetingRooms920 {

    public record Interval(int start, int end) {
    }

    public boolean canAttendMeetings(List<Interval> intervals) {
        intervals.sort(Comparator.comparingInt(a -> a.start));

        Integer prevEnd = null;


        for (Interval interval : intervals) {
            if (prevEnd != null && prevEnd > interval.start) {
                return false;
            }
            prevEnd = interval.end;
        }

        return false;
    }

}
