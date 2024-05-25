class Solution {
public:
    void moveZeroes(vector<int>& nums) {
        int prev=-1,curr=0;
        for(int i=0;i<nums.size();i++){
            if(nums[i]==0){
            prev=i;
            break;
            }
        }
        if(prev==-1) return;
        for(int i=prev+1;i<nums.size();i++){
            if(nums[i]!=0){
                int temp=nums[i];
                nums[i]=nums[prev];
                nums[prev]=temp;
                prev++;
            }
        }
    }
};
