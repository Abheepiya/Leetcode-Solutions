class Solution {
    public int[] plusOne(int[] digits) {
        // can convert to number -> add 1 -> add to array
        // can use array list
        int n = digits.length;

        /*
        int arr[] = new int[n+1];
        int carry = 1;
        for(int i=n-1;i>=0;i--){
            // carry -> /10
            // digit -> %10
            arr[i+1] = (digits[i] + carry) %10;
            carry = (digits[i] + carry) /10;
        }
        if(carry == 1){
            arr[0] = 1;
        } else {
            int res[] = new int[n];
            for(int i=0;i<n;i++){
                res[i] = arr[i+1];
            }
            return res;
        }

        return arr;
        */

        for(int i=n-1;i>=0;i--){
            // possiblity of overflow if incase the digit is 9 only
            if(digits[i]<9){
                digits[i]++;
                // the carry is eaten here so
                return digits;
            }
            digits[i] = 0;
        }
        int res[] = new int[n+1];
        res[0] = 1;
        return res;
    }
}
