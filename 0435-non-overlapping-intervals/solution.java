class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b) -> a[1]-b[1]);
        int nonOverlappingIntervals = 0;

        // have to simultaneously merge also to check next count
        int end = intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]<end){
                nonOverlappingIntervals++;
            }
            else {
                end = intervals[i][1];
            }
        }
        return nonOverlappingIntervals;
    }
}
