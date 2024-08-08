class Solution {
    public boolean canAliceWin(int[] nums) {
        int singleDigit=0,doubleDigit=0;
        for(int num:nums){
            //1 digit
            if(num<10) singleDigit+=num;
            //2 digit
            else doubleDigit+=num;
        }
        return (singleDigit==doubleDigit)?false:true;
    }
}
