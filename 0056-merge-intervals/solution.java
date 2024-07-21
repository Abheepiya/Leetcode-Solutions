import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int[][] merge(int[][] intervals) {
        // List<List<Integer>> r = new ArrayList<>();
        // List<Integer> checker = new ArrayList<>();

        // for (int i = 0; i < intervals.length; i++) {
        //     checker.add(intervals[i][0]);
        //     checker.add(intervals[i][1]);
        // }

        // int row = 0, col = 0;

        // // Initialize r with empty lists
        // for (int i = 0; i < intervals.length; i++) {
        //     r.add(new ArrayList<>(Arrays.asList(0, 0)));
        // }

        // for (int i = 0; i < intervals.length; i++) {
        //     for (int j = i + 1; j < intervals.length; j++) { // for the checker
        //         if (checker.get(j) <= checker.get(i)) {
        //             int ele = checker.get(i);
        //             checker.removeIf(value -> value == ele);
        //         } else {
        //             r.get(row).set(col, checker.get(j));
        //             col++;
        //             if (col == 2) {
        //                 row++;
        //                 col = 0;
        //             }
        //         }
        //     }
        // }

        // int[][] result = new int[row][2];
        // for (int i = 0; i < row; i++) {
        //     result[i][0] = r.get(i).get(0);
        //     result[i][1] = r.get(i).get(1);
        // }
        // return result;
        if (intervals.length <= 1)
      return intervals;

    // Sort by ascending starting point
    Arrays.sort(intervals, Comparator.comparingInt(i -> i[0]));

    List<int[]> result = new ArrayList<>();

    int[] newInterval = intervals[0];
    result.add(newInterval);

    for (int[] interval : intervals) {
      if (interval[0] <= newInterval[1])
        // Overlapping intervals,
        // update the end if needed
        newInterval[1] = Math.max(newInterval[1], interval[1]);
      else {
        // Disjoint intervals,
        // add the new interval to the list
        newInterval = interval;
        result.add(newInterval);
      }
    }

    return result.toArray(new int[result.size()][]);
    }
}
