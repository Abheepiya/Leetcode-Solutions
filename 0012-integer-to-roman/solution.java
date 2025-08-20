class Solution {
    // GET VALUE
     public int intvalue(char c){
        
        switch(c){
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0; 
        }
    }

    private static String calculateRoman(int num, int index, int length){
        // digits 4->M 3-> D/C to which near 2-> L/X to which near 1-> I/V
        // if number is 4 or 9 smaller then bigger else bigger then smaller

        StringBuilder str = new StringBuilder();

       HashMap<Integer, ArrayList<Character>> map = new HashMap<>();

        map.put(1, new ArrayList<>(Arrays.asList('I', 'V')));
        map.put(2, new ArrayList<>(Arrays.asList('X', 'L')));
        map.put(3, new ArrayList<>(Arrays.asList('C', 'D')));
        map.put(4, new ArrayList<>(Collections.singletonList('M')));

        int l = length-index;
        // num into so many zeros
        // int needed = num;
        // for(int i=0;i<l;i++){
        //     needed*=10;
        // }

        // find which is near to it
        // 10 50 100 500 1000 which can fit from large to small
        // ArrayList<Character> possibleItems = map.get(l);
        // while(needed!=0){
        //     if((intValue(possibleItems.get(0))<=needed) && (num!=9 || num!=4)) {
        //         needed-=intValue(possibleItems.get(0));
        //         str.append(possibleItems.get(0));
        //     } else {
        //        needed-=intValue(possibleItems.get(1));                
        //        str.append(possibleItems.get(1));
        //     }
        // }

        // 4 digit 
        if(l==4){
            while(num --> 0) str.append('M');
            return str.toString();
        }

        char one = map.get(l).get(0);
        char five = map.get(l).get(1);
        // for 9
        char ten = map.containsKey(l+1)? map.get(l+1).get(0):' ';

        if(num == 9){
            // add 10 and 1 before it
            str.append(one).append(ten);
        } else if(num == 4){
            // first 5 and 1 before it
            str.append(one).append(five);
        } else if(num>=5){
            // greater than five has five then ones
            str.append(five);
            for(int i=0; i<num-5; i++) str.append(one);
        } else {
            // if before 4 then ones
            for(int i=0; i<num; i++) str.append(one);
        }

        return str.toString();
    }
    public String intToRoman(int num) {
        // can go upto 4 digits only so
        // first find  the number of digit then intialize

        int digits = 0;
        for(int i=num; i!=0; i/=10){
            digits++;
        }

        int number[] = new int[digits];

        for(int i=num,index = digits-1; i!=0; i/=10){
            int digit = i%10;
            number[index--] = digit;
        }

        StringBuilder str = new StringBuilder();
        // for each number i will pass that to a function
        for(int i =0;i < digits;i++){
            int n = number[i];
            str.append(calculateRoman(n,i,digits));
        }
        return str.toString();
    }
}
