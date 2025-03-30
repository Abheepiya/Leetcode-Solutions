class Solution {
    private static long convertToNumber(ArrayList<Integer> arr){
        long res = 0;
        for(int num : arr){
            res = res * 10 + num;
        }
        return res;
    }
    public long smallestNumber(long num) {
        // if number is neg sort in desc order
        // 0 else at 2nd place else
        if(num==0) return 0;
        ArrayList<Integer> arr = new ArrayList<>();
        long temp = Math.abs(num);
        while(temp!=0){
            // int unit = (int) temp%10;
            // arr.add(unit);
            arr.add((int) (temp % 10));
            temp/=10;
        }
        if(num<0){
            Collections.sort(arr,Collections.reverseOrder());
            return -convertToNumber(arr);
        }
        Collections.sort(arr);
        if(arr.get(0) == 0){
            int index = 0;
            while(arr.get(index) == 0) index++;
            // arr.set(index, arr.get(index) ^arr.get(0));
            // arr.set(0, arr.get(index) ^arr.get(0));
            // arr.set(index, arr.get(index) ^arr.get(0));
            Collections.swap(arr, 0, index);
        }
        return convertToNumber(arr);
    }
}
