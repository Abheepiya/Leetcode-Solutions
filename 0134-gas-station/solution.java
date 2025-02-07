class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
       // we check if one can get a circuit then, all other after it will get it
       // if one is not possible, all before stations are not possible
       int totalGas = 0, totalCost = 0, tank = 0, start = 0;
       for(int i = 0; i<gas.length; i++){
            totalGas += gas[i];
            totalCost += cost[i];
            tank = tank - cost[i] + gas[i];
            
            if(tank<0) {
                start = i+1;
                tank = 0;
            }
       }
       return totalCost>totalGas? -1 : start;
    }
}
/*
 int n = gas.length;
        for(int i=0;i<gas.length;i++){
            int tank = gas[i],start = i;
            boolean flag = false;
            while(tank>=cost[start]){
                flag = true;
                tank = tank - cost [start] + gas [(start+1)%n];
                start = (start+1)%n;
                if(start == i) break;
            }
            if(start == i && flag)
                return start;
        }
        return -1;
*/
