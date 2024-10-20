class Solution {
    public int findKthPositive(int[] arr, int k) {
//         int count = 0;
//         HashSet<Integer> set = new HashSet<>();
//         for(int num:arr){
//             set.add(num);
//         }
//        for(int i = 1;i<=arr[arr.length-1];i++){
//         if(!set.contains(i)){
//             count ++;
//             if(count == k)
//             return i;
//         }
//        }
// return -1;
    // int low = arr[0],high=arr[arr.length-1];
 
    int count =0;
    // for(int i=1;i<=10000;i++){
    //     int flag=0;
    //     int low = 0,high=arr.length-1;
    //     // find i in arr
    //     while(low<=high){
    //         int mid = low + (high-low)/2;
    //         // if found break
    //         if(arr[mid] == i) {
    //             flag=1;
    //             break;
    //         }
    //         // if the i element is less than present element decrease search space => go to left
    //         else if(i<arr[mid]) high=mid-1;
    //         // if i element greater than present number increase search space => go to right
    //         else low=mid+1;
    //     }
    //     if(flag!=1){
    //         count++;
    //     }
    //     if(count==k) return i;
    // }
    // return -1;

    int key = k;
    // consider first empty arr kth missing element is k itself
    // if some elements prsent in between missing element psition is shifted
    for(int i=0;i<arr.length;i++){
        if(arr[i]<=key) key++;// skip this element in the array, it is already there  
        else break;
    }
    return key;
    }
}
