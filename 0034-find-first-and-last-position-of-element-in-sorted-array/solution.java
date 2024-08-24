class Solution {
    public int[] searchRange(int[] nums, int target) {
        int start=-1,end=-1;
        int low=0,high=nums.length-1;
        //left portion
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                 start=mid; 
                high=mid-1;
            }
            else if(nums[mid]<target)
            low=mid+1;
            else
            high=mid-1;
        }
       
// right portion
            low=start+1;
            high=nums.length-1;
             while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){   
                end=mid;
                low=mid+1;
            }
            else if(nums[mid]<target)
            low=mid+1;
            else
            high=mid-1;
             }

        if(end==-1&&start!=-1){
            end=start;
        }
        
        return new int[]{start,end};
    }
}
 // for(int i=0;i<nums.length;i++){
        //     if(nums[i]==target){
        //         start = i;
        //     }
        //     while(i<nums.length&&nums[i]==target){
        //         end=i;
        //         i++;
        //     }
        // }
/*
int low=0,high=nums.length-1,temp=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                temp=mid;
                break;
            }
            else if(nums[mid]<target)
            low=mid+1;
            else
            high=mid-1;
        }
       
            // left portion
             low=0;
            high=temp-1;
            while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){  
                start=mid; 
                high=mid-1;
            }
            else if(nums[mid]<target)
            low=mid+1;
            else
            high=mid-1;
        }

// right portion
            low=temp+1;
            high=nums.length-1;
             while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){   
                end=mid;
                low=mid+1;
            }
            else if(nums[mid]<target)
            low=mid+1;
            else
            high=mid-1;
             }

        if(start==-1&&temp!=-1){
            start=temp;
        }
        if(end==-1&&temp!=-1){
            end=temp;
        }
        */
