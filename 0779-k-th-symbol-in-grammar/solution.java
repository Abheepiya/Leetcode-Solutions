// 1st row with 0, 0 -> 01 1-> 10
// 0, 01, 0110, 01101001..
// n = rows, k = cols

class Solution {
    public int kthGrammar(int n, int k) {
        // return Integer.bitCount(k - 1) % 2;
        if(n==1 || k==1) {
            return 0;
        } 
        int len = (int) Math.pow(2,n-1);
        int mid = len/2;

        // if k is present before the mid it is same as previous row's k value
        if(k<=mid){
            return kthGrammar(n-1,k);
        } 
        // if k is present after mid thhen it is complement of prev value at k
        else {
            // return !kthGrammar(n-1,k-mid); bad operand type int for unary operator '!'
            return 1 - kthGrammar(n-1,k-mid);
        }
    }
}

  // private static HashMap<Integer,Integer> map = new HashMap<>();
    // map.put(0,01);
    // map.put(1,10);
    // private static ArrayList<Integer> list = new ArrayList<>();
    
//         if(n==1) return 0;
//         if(map.containsKey(n)) return map.get(n);
//         int mid = list.size()/2;
        
//         map.put(n,ans);
//         return list[k];

   // ArrayList<Integer> list = new ArrayList<>();
        // list.add(0);

        // for (int i = 1; i < n; i++) {
        //     int size = list.size();
        //     for (int j = 0; j < size; j++) {
        //         int val = list.get(j);
        //         if (val == 0) {
        //             list.add(0);
        //             list.add(1);
        //         } else {
        //             list.add(1);
        //             list.add(0);
        //         }
        //     }
        // }
        // return list.get(k-1);
