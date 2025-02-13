class Solution {
    private static int digitExtractorSum(int n){
        int temp = n;
        int sum=0;
        while(temp!=0){
            int unit = temp%10;
            sum+= unit*unit;
            temp/=10;
        }
        return sum;
    }
    public boolean isHappy(int n) {
        int result = n;
        HashSet<Integer> seen = new HashSet<>();
        while(result!=1){
            // to avoid unhappy number loop
            seen.add(result);
            result=digitExtractorSum(result);
            if(seen.contains(result)) return false;
        }
        return result==1;
    }
}
