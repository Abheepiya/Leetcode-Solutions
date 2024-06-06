import java.util.HashSet; 
class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet <Integer> temp=new HashSet<>();
        int count=0,max=0;
        for(int i=0;i<nums.length;i++){
            temp.add(nums[i]);
        }
        for(int i=0;i<nums.length;i++){
            if(!temp.contains(nums[i]-1)){
                int j=0;
                while(j<nums.length&&temp.contains(nums[i]+j)){
                    count++;
                    j++;
                }
                if(count>max)
                max=count;
                count=0;
            }
            
        }
        if(count>max)
            max=count;
    return max;
    }
}
