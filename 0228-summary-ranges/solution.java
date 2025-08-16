class Solution {
    public List<String> summaryRanges(int[] nums) {
        // should return string list with -> huh??
        // pick a counter, reassign at every range starter
        // if counter and the present number not matching put before element and make new counter intializtion
        List<String> res = new ArrayList<String>();
        if(nums.length == 0) return res;
        if(nums.length == 1){
            res.add(String.valueOf(nums[0]));
            return res;
        }
        int start = nums[0], counter = nums[0]+1;
        for(int i = 1; i < nums.length; i++){
            if(counter!=nums[i]){
                String ans;
                if(start!=nums[i-1])
                    ans = start + "->" + nums[i-1];
                else
                    ans = String.valueOf(start);
                res.add(ans);
                start = nums[i];
                counter = start+1;
            } else {
                counter++;
            }
        }
            String ans;
            if(start!=nums[nums.length-1])
                ans = start + "->" + nums[nums.length-1];
            else
                ans = String.valueOf(start);
            res.add(ans);
        return res;
    }
}
