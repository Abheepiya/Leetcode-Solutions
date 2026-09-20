class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        // sort

        HashMap<Integer,ArrayList<Integer>> map = new HashMap<>();
        // for (int i = 0; i < nums.length; i++) {
        //     // map.put(nums[i],map.getOrDefault(nums[i], new ArrayList<>()).add(i));
        //     map.putIfAbsent(nums[i], new ArrayList<>());
        //     map.get(nums[i]).add(i);
        // }
        for (int i = 0; i < nums.length; i++) {
            map.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }

        int arr[] = new int[nums.length];
        Arrays.fill(arr, Integer.MAX_VALUE);
        Arrays.sort(nums);

        for(int i=0;i<nums.length;i++){
            ArrayList<Integer> indexes= map.get(nums[i]);
            for(Integer index: indexes)
                arr[index] = Math.min(arr[index],i);
        }

        return arr;
    }
}
