class Solution {
    public int longestMountain(int[] arr) {
        int count=0,max=0,mountain=0;
        for(int i=1;i<arr.length;i++){
            int j=i-1;
            if(mountain==0){
            if(arr[j]<arr[i])
            count++;
            else if(arr[j]>arr[i]&& count > 0){
                count++;
                mountain=1;
            }
            else{
                count=0;
            }
            }
            else if(mountain==1){
                if(arr[i]<arr[j])
                count++;
                if(arr[i]>arr[j]){
                if(count>max)
                max=count;
               
                count = 1; // Start a new sequence
                    mountain = 0; // Reset mountain flag
            }
            }else {
                    // Sequence broke, reset everything
                    if (count > max) {
                        max = count;
                    }
                    count = 0;
                    mountain = 0;
                }
            }
        
        if (mountain == 1 && count > max) {
            max = count;
        }
        return max >= 2 ? max + 1 : 0;
    }
}
