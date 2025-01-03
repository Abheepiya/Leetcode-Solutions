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
