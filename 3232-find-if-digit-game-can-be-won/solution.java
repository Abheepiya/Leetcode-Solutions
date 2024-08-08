class Solution {
    public boolean canAliceWin(int[] nums) {
        int singleDigit=0,doubleDigit=0;
        for(int num:nums){
            //2 digit
            if(num>=10) doubleDigit+=num;
            //1 digit
            else singleDigit+=num;
        }
        return (singleDigit==doubleDigit)?false:true;
    }
}
