class Solution {
    public int maxArea(int[] height) {
        int left = 0, right = height.length-1;
        int max = 0;
        // max area explore all possiblity
        // while(left<right){
        //     // check the current height is smaller than next if yes then only move
        //     if((height[left]<height[right]) && (height[left] <height[left + 1] && left+1!=right)){
        //         left++;
        //     } else if(height[right]<height[left] && (height[right]<height[right - 1] && right-1!=left)){
        //         right--;
        //     } else {
        //         break;
        //     }
        // }
        // int area = (right - left) * Math.min(height[left],height[right]);
        // return area;
        while(left<right){
            int area = (right-left) * Math.min(height[left], height[right]);
            max = Math.max(max,area);
            if(height[left]<height[right]){
                left++;
            } else {
                right--;
            }
        }
        return max;
    }
}
