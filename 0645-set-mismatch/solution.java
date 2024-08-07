class Solution {
    public int[] findErrorNums(int[] arr) {
        //rep miss
        int r[]=new int[2];
        HashMap <Integer,Integer> map=new HashMap<>();
        int n=arr.length;
        
        for(int i=0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        
        for(Integer item:map.keySet()){
            int value=map.get(item);
            if(value==2) r[0]=item;
        }
        for(int i=1;i<=n;i++){
            if(!map.containsKey(i))
            r[1]=i;
        }
        return r;
    }
}
