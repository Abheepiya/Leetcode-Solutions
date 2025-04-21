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

        if (intervals.length == 1) return intervals;
        List<int[]> result = new ArrayList<>();

        Arrays.sort(intervals, (a,b) -> a[0]-b[0]);
        /*
        Arrays.sort(intervals, Comparator.comparingInt(i -> i[0]));
        int[] newInterval = intervals[0];  // Reference the first interval
        result.add(newInterval);  // Add the first interval to the result list

        for (int i = 1; i < intervals.length; i++) {
            if (newInterval[1] >= intervals[i][0]) {
                // Merge intervals
                newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            } else {
                // New interval, so reassign newInterval and add to result
                newInterval = intervals[i];  // Reference the next interval
                result.add(newInterval);  // Add the new interval to the result list
            }
        }
        */
        int start = intervals[0][0];
        int end = intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]<=end){
                end = Math.max(end,intervals[i][1]);
            }
            else{
                result.add(new int[]{start,end});
                start = intervals[i][0];
                end = intervals[i][1];
            }
        }
        result.add(new int[]{start,end});
        return result.toArray(new int[result.size()][]);
    }
}
