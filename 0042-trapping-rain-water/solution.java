class Solution {
    // find max from left
    private int maxLeft(int index, int[] height){
        int max = Integer.MIN_VALUE;
        for(int i=0;i<index;i++){
            max = Math.max(max,height[i]);
        }
        return max;
    }
    // find max from right
     private int maxRight(int index, int[] height){
        int max = Integer.MIN_VALUE;
        for(int i=height.length-1;i>index;i--){
            max = Math.max(max,height[i]);
        }
        return max;
    }

    // max till that index
    private int[] maxTillthatIndexLeft(int height[]){
        int [] max = new int[height.length];
        max[0] = -1;
        for(int i =1;i<height.length;i++){
            max[i] = Math.max(max[i-1],height[i-1]);
        }
        return max;
    }
    private int[] maxTillthatIndexRight(int height[]){
        int [] max = new int[height.length];
        max[height.length-1] = -1;
        for(int i =height.length-2;i>=0;i--){
            max[i] = Math.max(max[i+1],height[i+1]);
        }
        return max;
    }
    public int trap(int[] height) {
        // highest so far-current
        int water = 0;
        /*
        for(int i=1;i<height.length-1;i++){
           int left = maxLeft(i,height);
           int right = maxRight(i,height);
            if (left>height[i] && right>height[i])
            water+=Math.min(left,right) - height[i];
        }
        */
        /*
        int left[] = maxTillthatIndexLeft(height);
        int right[] = maxTillthatIndexRight(height);
        for(int i=1;i<height.length;i++){
            if (left[i]>height[i] && right[i]>height[i])
            water+=Math.min(left[i],right[i]) - height[i];
        }
        */
        int leftMax = height[0];
        int rightMax = height[height.length-1];

        int left = 0;
        int right = height.length-1;

        while(left<right){
            // which is smaller make it count
           if(height[left]<height[right]){
                // if the current height is smaller than prev maxleft
                if(height[left]<=leftMax){
                    water+=leftMax-height[left];
                }
                else {
                    leftMax = height[left];
                }
                left++;
            }
            else {
                if(height[right]<=rightMax){
                    water+=rightMax-height[right];
                } else {
                    rightMax = height[right];
                }
                right--;
            }
        }
        return water;
    }
}
