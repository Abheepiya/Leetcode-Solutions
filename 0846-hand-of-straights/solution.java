class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
    
      if(hand.length%groupSize!=0)
      return false;

      Arrays.sort(hand);
      //HashMap<Integer,Integer> map=new HashMap<>();
      TreeMap<Integer,Integer> map=new TreeMap<>();
      for(int card:hand){
        map.put(card,map.getOrDefault(card,0)+1);
      }

//check array and hash set parellely
    for(int card:hand){
        /*
        //to skip element which is already been in a group and removed from map
        if(!map.containsKey(card)){
            continue;
        }
        //if you use tree map no need to check for starting number
        while(map.containsKey(card-1)){
            card--;
        }
        */
        if(map.containsKey(card)){
            
               for(int i=0;i<groupSize;i++){
            int currCard=card+i;
            int contains=map.getOrDefault(currCard,0);
            if(contains!=0){//if it is in the map with freq>0 then do this
                map.put(currCard,map.get(currCard)-1);
                if(map.get(currCard)==0)
                map.remove(currCard);
            }
            else{//if consequtive element it not present
                return false;
            }
        }
        }
     
    }

    return true;
    }
}
