import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0][];
        }

        // Sort intervals ascending by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        merged.add(intervals[0]);

        for (int i = 1; i < intervals.length; i++) {
            int start = intervals[i][0];
            int end = intervals[i][1];
            int[] last = merged.get(merged.size() - 1);

            if (start <= last[1]) {
                // Overlapping intervals: extend the end boundary
                last[1] = Math.max(last[1], end);
            } else {
                // Non-overlapping interval: append as a new entry
                merged.add(new int[]{start, end});
            }
        }

        return merged.toArray(new int[merged.size()][]);
    }
}