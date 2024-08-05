class Solution {
    public String kthDistinct(String[] arr, int k) {
        //to maintain ordering of eleements
        HashMap<String,Integer> map=new LinkedHashMap<>();
        for(String s:arr){
            map.put(s,map.getOrDefault(s,0)+1);
        } 
        String result="";
        //loop through map and find kth map item
        int count=0;
        for(String s:map.keySet()){
            if(map.get(s)==1){
                count++;
                if(count==k)
                result=s;
            }
        }
    return result;
    }
}

/*
String first="",second="";
        for(int i=0;i<arr.length-1;i++){
            int j=i+1;
            for(;j<arr.length;j++){
                if(arr[i]==arr[j]) break;
            }
            if(j==arr.length){
                if(first=="")
                first=arr[i];
                else if(first!=""&&second=="")
                second=arr[i];
            }
        }
        return second;*/
