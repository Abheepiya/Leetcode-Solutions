// class Solution {
//     public int myAtoi(String s) {
//         boolean isZero=false;
//         int isNegative = -1;
//         int result = 0;
//         for(int i=0;i<s.length();i++){
//             char c = s.charAt(i);
//             // if first space comes ignore :  while loop/continue
//             if(isNegative==-1 && result == 0 && !isZero && c==' ') continue;
//             else if ((isNegative!=1 || result!=0 || isZero)&& c==' ') break;

//             // if at starting - or + sign comes next should be a number if not break : check if there is a sign at first
//             // if sign in between break
//             if((c=='-'||c=='+') && isNegative==-1 && result==0 && !isZero){
//                 isNegative = c=='-'?1:0;
//                 continue;
//             }
//             // repeated sign i.e isNegative when not set to null -> break next is not number
//             // comes in between number or after the prefix 0 break
//             else if((c=='-'||c=='+') && (isNegative!=-1 || result!=0 || isZero)) break;

            
//             int val = Character.getNumericValue(c);

//             // if starting is 0 then ignore it but after that if char like - comes break; (basically 0 -> ignore)
//            if (val == 0 && result == 0) {
//                 isZero = true;
//                 continue;
//             }
//             // if first char is not int or +/- break (i.e it is word)
//             if (c!='-' && c!='+' && !Character.isDigit(c)) break;

//               // Check for overflow before modifying result
//             if (result > Integer.MAX_VALUE / 10 || (result == Integer.MAX_VALUE / 10 && val > Integer.MAX_VALUE % 10)) {
//                 return isNegative == 1 ? Integer.MIN_VALUE : Integer.MAX_VALUE;
//             }


//             // if you find int add that to the result : result = (result*10) + digit;
            
//                 // if it is already zero there then add that to the result by concatenation, 
//                 // zero came in between previously
//                 // if not zero was dummy so now just append present character val
//                 // make isZero no so that next append doent happen
//                 if(isZero && result!=0){
//                     result = (result*100) + val;
//                     isZero = false; 
//                     continue;
//                 }

//                else{
//                  // add the present number to result
//                 result = (result*10) + val;

//                 // set the isZero to false
//                 isZero = false;  
//                } 

//         }
//         return isNegative==1 ? -result : result;
//     }
// }

// Input "00000-42a1234"
// My output -42
// Expected output 0

// The requirements don't cover this scenario "Ignore leading zeroes until you get a number but if you get a character next that isn't a number then return zero." This is a frustrating puzzle trying to guess how to interpret the requirements.

/*
class Solution {
    public int myAtoi(String s) {
        int isNegative = -1;
        int result = 0;
        int i = 0;
        int n = s.length();
        
        // Ignore leading spaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }
        
        // Handle sign
        if (i < n && (s.charAt(i) == '-' || s.charAt(i) == '+')) {
            isNegative = s.charAt(i) == '-' ? 1 : 0;
            i++;
        }
        
        // Process digits
        while (i < n && Character.isDigit(s.charAt(i))) {
            int val = s.charAt(i) - '0';
            
            // Overflow check
            // if present one itself is greater than the max number leaving beind the 10s place
            // is the present one is equal to the number leaving behind 10's place
            // but adding value will depend upon weather the present val digit is < the 10s place of max integer
            if (result > Integer.MAX_VALUE / 10 || (result == Integer.MAX_VALUE / 10 && val > Integer.MAX_VALUE % 10)) {
                return isNegative == 1 ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            
            result = result * 10 + val;
            i++;
        }
        
        return isNegative == 1 ? -result : result;
    }
}
*/


class Solution {
    public int myAtoi(String s) {
        int i = 0;
        boolean isNeg = false;
        long res = 0;
        // first ignore all leading white spaces (when the ds is empty)
        while(i<s.length() && s.charAt(i) == ' '){
            i++;
        }

        if(i == s.length()) return 0;

        // find the sign if no sign direct number then its positive
        if(s.charAt(i) == '-') {
            isNeg = true;
            i++;
        } else if (s.charAt(i) == '+') i++;

        // skip leading zeros (when the ds is empty)
        while(i<s.length() && s.charAt(i) == '0') i++;

        // convert the char to the int and put it inside the ds
        // do this until end is reached or isDigit returns false
        while(i<s.length() && Character.isDigit(s.charAt(i))){
            int digit = s.charAt(i) - '0';
            if(res > (Integer.MAX_VALUE - digit) / 10){
                return isNeg? Integer.MIN_VALUE: Integer.MAX_VALUE;
            }
            res = res * 10 + digit;
            i++;
        }

        // if integer is out of range (so we need to store in the num only as ds) [-231, 231 - 1] round it to remain in range
        // return the result
        return isNeg? (int) -res : (int) res;
    }
}


 /*
  // ArrayList<Integer> ar = new ArrayList<>();
   // ar.add(s.charAt(i)  - '0');
        int res = 0;
        if(ar.size() == 32){
            if(isNeg) res = Integer.MIN_VALUE;
            else res = Integer.MAX_VALUE;
        }
        else {
            for(int digit:ar){
                res = res*10 + digit;
            }
            if(isNeg) res = -res;
        }
*/

// Overflow check : result * 10 + val <= Integer.MAX_VALUE
//             if (result > (Integer.MAX_VALUE - val) / 10) {
//                 return isNegative == 1 ? Integer.MIN_VALUE : Integer.MAX_VALUE;
//             }
            
