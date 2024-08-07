class Solution {
    public int[] findErrorNums(int[] arr) {
        int n=arr.length;
        /*
        //rep miss
        int r[]=new int[2];
        HashMap <Integer,Integer> map=new HashMap<>();
        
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
        /*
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
        */

        //find xor's of arr and n natural
        int xor=0;
        for(int i=0;i<n;i++){
            xor^=arr[i];
            xor^=(i+1);
        }
        //left out will be x^y=xor where x,y are repeating and missing numbers

        //find the bit which makes two numbers different x and y
        //they will be different in atleast 1 bit because x and y are not same

        //at some place there will be a bit with 1 i.e (0^0,1^1=0 but 0^1 is 1=>makes x and y different)

        /*
        int bitPlace=0;
        while(true){
            //find where xor binary is 1
            //1000 & 0001 so on
            if((xor&(1<<bitPlace))==1)
            break;
            bitPlace++;
        }
        */
        int bitPlace = xor & ~(xor - 1);
        //group the element which can be x and elements which can be y
        //xor the group since repeating and missing elements appear odd times they will be left out in   each group

        //for array elements
        int zeros=0,ones=0;
        for(int i=0;i<n;i++){
            //both are 1
            if((arr[i]&bitPlace)!=0)//(arr[i]&(1<<bitPlace))==1
            ones^=arr[i];
            //else they are diffrent hence it should be zeroth bit
            else
            zeros^=arr[i];

        }

        //now for n natural
        for(int i=1;i<=n;i++){
             //both are 1
            if((i&bitPlace)!=0)
            ones^=i;
            //else they are diffrent hence it should be zeroth bit
            else
            zeros^=i;
        }

        //loop through the array and find repeating
        int count=0;
        for(int i=0;i<n;i++){
            if(arr[i]==ones) count++;
        }
        if(count==2)
        return new int[]{ones,zeros};
        else
        return new int[]{zeros,ones};

    }
}
