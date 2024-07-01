class Solution {
    public boolean threeConsecutiveOdds(int[] arr) {
        int count=1,left=0,right=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2!=0){
                while(i+1<arr.length&&arr[i+1]%2!=0){
                    count++;
                    i++;
                }
                if(count>=3) return true;
                count=1;
            }
        }
        return false;
    }
}
