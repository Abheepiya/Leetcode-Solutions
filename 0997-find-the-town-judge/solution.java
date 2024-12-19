class Solution {
    public int findJudge(int n, int[][] trust) {
        // identify 1st col val put it in list loop from 1 to n then if val doesnt exists return that
        // 2nd col is the hint of judge since every one trusts them

        // so keep one fake town judge while returning duble check and return 

        // col always 2 so ig no need of 2 loops
        // since the judge trusts nobody the person is not in the list of trust
        // one person should only trust one
        if(n==1) return 1;
        if(trust.length==0)return -1;
       int judge=0;
       // ArrayList<Integer> list = new ArrayList<>();
       HashSet<Integer> set = new HashSet<>();
       int arr[] = new int[n+1];
       for(int i=0;i<arr.length;i++) arr[i]=0;

        for(int i=0;i<trust.length;i++){
            // if(!list.contains(trust[i][0])){
            //     if(trust[i][1]!=judge) return -1;
            //     else judge = trust[i][1];
            //     list.add(trust[i][0]);
            // }
            int temp = trust[i][1];
            // he is the one
            arr[temp]++;
            set.add(trust[i][0]);

        }
        // if(list.size()+1!=n) return -1;
        if(set.size()+1!=n) return -1;

        // identify possible judge
        int maxcount = Integer.MIN_VALUE;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>maxcount){
                judge = i;
                maxcount=arr[i];
            }
        }

        // if map doest contain return
        for(int i=1;i<=n;i++){
            // if(!list.contains(i)){
             if(!set.contains(i)){
                if(judge==i) return i;
            }
        }
        return -1;
    }
}
