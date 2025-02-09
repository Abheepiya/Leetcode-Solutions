class Solution {
    private static void lessenAndRemove(int key,HashMap<Integer,Integer> map,int count ){
            map.put(key,map.get(key)-count);
            if(map.get(key) == 0)
            map.remove(key);
    }
    public boolean lemonadeChange(int[] bills) {
        if(bills.length==0) return false;
        if(bills.length==1 && bills[0]!=5) return false;
        /*
        HashMap<Integer,Integer> map =new HashMap<>();
        for(int i=0;i<bills.length;i++){
            int bill = bills[i];
            
            map.put(bill,map.getOrDefault(bill,0)+1);
            if(bill==10){
                if(map.containsKey(5))
                 lessenAndRemove(5,map,1);
                else
                return false;
            }
            else if(bill==20){
                if(map.containsKey(10) && map.containsKey(5)){
                 lessenAndRemove(10,map,1);
                 lessenAndRemove(5,map,1);
                }
                else if(map.containsKey(5) && map.get(5)>=3){
                    lessenAndRemove(5,map,3);
                }
                else
                return false;
            }
           
        }
        */
        int fiveCount=0,tenCount=0,twentyCount=0;
        for(int i=0;i<bills.length;i++){
            if(bills[i] == 5)
            fiveCount++;
            else if(bills[i] == 10){
                if(fiveCount>0) 
                    fiveCount--;
                else
                    return false;
                tenCount++;
            }
            else if(bills[i] == 20){
                if(fiveCount>0 && tenCount>0){
                    fiveCount--;
                    tenCount--;
                }
                else if(fiveCount>=3){
                    fiveCount-=3;
                }
                else
                    return false;
                twentyCount++;
            }
        }
        return true;
    }
}
