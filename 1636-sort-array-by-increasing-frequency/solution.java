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


        // sort the hashmap based on the condition of value and key if values are same
        //use comparator for list
        //convert to list
        List<Map.Entry<Integer,Integer>> list = new ArrayList<>(frequencyMap.entrySet());
        list.sort((a,b)->{
            if(a.getValue().equals(b.getValue()))
            //same value so sort by key in desending 
            //that is if the 2nd item in list is greater swap it with 1st -- > small,greater
            return b.getKey()-a.getKey();
            
            else
            //sort based on frequencyy that is value in ascending
            return a.getValue()-b.getValue();
        });

        int[] result = new int[nums.length];
        int index = 0;
        for(Map.Entry<Integer,Integer> entry:list){
            int num=entry.getKey();
            int freq=entry.getValue();
            for(int i=0;i<freq;i++){
                  result[index++]=num;
            }
          
        }
        return result;
    }
}
