// class Solution {
//     public int[] frequencySort(int[] nums) {
//         int arr[]=new int[101];
//        int result[]=new int[nums.length];
//         //frequency
//         for(int i=0;i<arr.length;i++){
//             arr[i]=0;
//         }
//          for(int num:nums){
//             arr[num]++;
//         }
//         Arrays.sort(arr);
//         int index=0;
//         for(int i=0;i<arr.length;i++){
//             if(arr[i]!=0){
//                 int low=i,high=i;
//                 while(high<arr.length&&arr[low]==arr[high]){
//                     high++;
//                     i++;
//                 }
//                 while(low<=high){
//                     for(int j=0;j<arr[high-1];j++)
//                      result[index++]=high-1;//those many times fill it 
//                      high--;
                
//                 }
                
//             }
           
//         }
//         return result;
//     }
// }


class Solution {
    public int[] frequencySort(int[] nums) {
        // Step 1: Count the frequency of each number using a HashMap
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Step 2: Create a list from elements of HashMap and sort it
        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(frequencyMap.entrySet());
        Collections.sort(list, (a, b) -> {
            if (a.getValue().equals(b.getValue())) {
                return b.getKey() - a.getKey(); // If frequencies are the same, sort by value in descending order
            } else {
                return a.getValue() - b.getValue(); // Sort by frequency in ascending order
            }
        });

        // Step 3: Build the result array
        int[] result = new int[nums.length];
        int index = 0;
        for (Map.Entry<Integer, Integer> entry : list) {
            int count = entry.getValue();
            int value = entry.getKey();
            for (int i = 0; i < count; i++) {
                result[index++] = value;
            }
        }

        return result;
    }
}
