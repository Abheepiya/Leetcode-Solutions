class Solution {
    public int[] shuffle(int[] nums, int n) {
        // x1,y1 x2,y2
        int arr[] = new int[2*n];
        int a1 = 0;
        int a2 = n;
        int index = 0;
        while(a1<n && a2<2*n){
            arr[index++] = nums[a1++];
            arr[index++] = nums[a2++];
        }
        return arr;
    }
}
