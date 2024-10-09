class Solution {
    public static int maxPile(int []piles){
        int max=piles[0];
        for(int i=1;i<piles.length;i++){
            max=Math.max(max,piles[i]);
        }
        return max;
    }
    public static int totalHours(int []piles,int speed){
        int hours = 0;
        for(int j=0;j<piles.length;j++){
            hours += Math.ceil((double)piles[j]/(double)speed);
        }
        return hours;
    }
    public int minEatingSpeed(int[] piles, int h) {
        // Arrays.sort(piles);
        // int max = piles[piles.length-1];

        // outer loop for the min speed k
        // inner loop to find total hor required to eat every banana with that speed k
        // if it is less or equal to limit h then thats the answer
        // for(int i=1;i<=max;i++){
        //     int hours = totalHours(piles,i);
        //     if(hours<=h) return i;
        // }
        // return -1;
        int low = 1;
        int high = maxPile(piles);
        while(low<=high){
            int mid = low + (high-low)/2;
            int timeTaken = totalHours(piles , mid);
            //speed is more so time taken is less
            // so decrease speed to find minnest speed required
            if(timeTaken<=h){
                high = mid - 1;
            }
            // speed is less so time taken is more 
            // so increase speed
            else{
                low = mid + 1;
            }
        }
        return low;
    }
}
