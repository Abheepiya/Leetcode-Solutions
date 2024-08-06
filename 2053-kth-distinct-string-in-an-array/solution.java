class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        ArrayList<String> distinct=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int j=0;
            for(;j<arr.length;j++){
                if(arr[i].equals(arr[j])&&i!=j){
                    break;
                }
            }
            if(j==arr.length){
                distinct.add(arr[i]);
                //k--;
            }
            // if(k==0)return arr[i];
        }
        // return "";
        if(distinct.size()<k) return "";
        else
        return distinct.get(k-1);
        

        //hash set
        /*
        HashSet<String> distinct=new HashSet<>();
        HashSet<String> duplicate=new HashSet<>();

        for(String s:arr){
            if(duplicate.contains(s))
            continue;
            else if(distinct.contains(s)){
                duplicate.add(s);
                distinct.remove(s);
            }
            else//not in distinct as well in duplicate
            distinct.add(s);
        }
        for(String s:arr){
            if(distinct.contains(s))
            k--;
            if(k==0)
            return s;
        }
        return "";
        */


        //to maintain ordering of elements
       /* HashMap<String,Integer> map=new LinkedHashMap<>();
        for(String s:arr){
            map.put(s,map.getOrDefault(s,0)+1);
        } 
        String result="";
        //loop through map and find kth map item which is distinct
        int count=0;
        for(String s:map.keySet()){
            if(map.get(s)==1){
                count++;
                if(count==k)
                result=s;
            }
        }
    return result;
    */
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
