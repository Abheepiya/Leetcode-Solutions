class Solution {
    public int[] findErrorNums(int[] arr) {
        /*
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
        */
         long n=(long)arr.length;
         long  sumOfNatural=(long )((n*(n+1))/2);
       long sumOfSquare=(long)((n*(n+1)*(2*n+1))/6);
        
       long  sumArrayNatural=0,sumArraySquare=0;
        for(int i=0;i<n;i++){
            sumArrayNatural+=arr[i];
            sumArraySquare+=(long )arr[i]*arr[i];
        }
        long naturalDifference=sumOfNatural-sumArrayNatural;//x-y
        long squareDifference=sumOfSquare-sumArraySquare;//x^2-y^2
        
       long  valueNaturalComplement=squareDifference/naturalDifference;//x+y
        
       long x=(naturalDifference+valueNaturalComplement)/2;
       long  y=x-naturalDifference;
        int flag=0;
        for(int i=0;i<n;i++){
            if(x==arr[i]){
                flag=1;
                break;
            }
        }
        if (flag == 1) {
            return new int[]{(int)x, (int)y};
        } else {
            return new int[]{(int)y, (int)x};
        }
    }
}
