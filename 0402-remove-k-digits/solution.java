// class Solution {
//     public String removeKdigits(String num, int k) {
//         String min = num;

//         for (int i = 0; i <= num.length() - k; i++) {
//             StringBuilder sb = new StringBuilder(num);
//             sb.delete(i, i + k); // remove k consecutive digits

//             // remove leading zeros
//             while (sb.length() > 0 && sb.charAt(0) == '0') {
//                 sb.deleteCharAt(0);
//             }

//             String candidate = sb.length() == 0 ? "0" : sb.toString();
//             System.out.println(candidate.compareTo(min));
//             if (min == null || candidate.compareTo(min) < 0) {
//                 min = candidate;
//             }
//         }

//         return min;
//     }
// }

class Solution {
    // this is a stack based problem, for each digit in a number you put least one 
    // if you skip/pop k--
    // at each digit place have the min digit of all
    // either stack can be taken or string builder itselfcan be used
    // here I will use string builder similar way you can do with stack as in between ds

    // Flow
    /*
        1. declare string builder
        2. put the char to the string builder
        3. next iteration come back again and check the last char in sb > than present if 
            - this is true, pop the last element and push the present element
            - when poping do k--
        4. if k==0 then push everything after that to the thing 
            (wont happen since 1 <= k <= num.length <= 105)
        5. if k>0  after all then pop last k elements
        6. if first digits/char in sb/ stack is 0 pop it 
        7. if using stack reverse it and return
    */
    public String removeKdigits(String num, int k) { 
        // all should be removed
        if(num.length() == k) return "0";    
        StringBuilder st = new StringBuilder();
        for(int i=0;i<num.length();i++){
            while(k!=0 && st.length()>0 && st.charAt(st.length()-1)>num.charAt(i)){
                st.deleteCharAt(st.length()-1);
                // skipped it 
                k--;
            }
            // add new one
            st.append(num.charAt(i));
        }
       
        // if  k>0 means we need to remove some digits
        // as we keep smallest digit in front so on the last digits need to be removed
        while(st.length()>0 && k>0){
            st.deleteCharAt(st.length()-1);
            k--;
        }
        // if prefix is 0 remove it
        while(st.length()>0 && st.charAt(0) == '0'){
            st.deleteCharAt(0);
        }
        return st.length()==0 ? "0" : st.toString();

    }

}
/*

 // Smallest possible after removing consecutive k digits
        for(int i =0; i<num.length();i++){
            StringBuilder st = new StringBuilder(num);
            for(int j=i;j<i+k && j<nums.length();j++){
                st.deleteCharAt(j);
            }
            // convert string to num find min one
        }
        // convert back to string and return 
*/
