class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        boolean inserted = false;
        ArrayList<int []> result = new ArrayList<int[]>();
        for(int i=0;i<intervals.length;i++){
            int curr[] = intervals[i];
            // if curr interval comes before the newInterval, no overlap
            if(curr[1]<newInterval[0]){
                result.add(curr);
            }
            // newInterval comes before curr inteval, no overlap
            else if (newInterval[1]<curr[0]){
                if(!inserted){
                    result.add(newInterval);
                    inserted = true;
                }
                result.add(curr);
            }
            // overlap with the intervals of cur
            else {
                newInterval[0] = Math.min(newInterval[0],curr[0]);
                newInterval[1] = Math.max(newInterval[1],curr[1]);
            }
        }
        if(!inserted){
            result.add(newInterval);
        }
       return result.toArray(new int[result.size()][]);
    }
}

/*
int start = newInterval[0];
        int end = newInterval[1];
if(start>intervals[i][0] && start<=intervals[i][1]){
                if(intervals[i][0]<end)  start = Math.min(start,intervals[i][0]);
                else {
                    start = intervals[i][0];
                    continue;
                }
                end = Math.max(end,intervals[i][1]);
            }
            else {
                start = intervals[i][0];
                end = intervals[i][1];
            }
            result.add(new int[]{start,end});
*/
