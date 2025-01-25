class Solution {
    public int maxScore(int[] cardPoints, int k) {
      int left,right=cardPoints.length-1;
      int maxSum = 0,sum=0;
      for(left=0;left<k;left++){
        sum += cardPoints[left];
      }
      maxSum = Math.max(maxSum,sum);
      for(int i=0;i<k&&left>=0&&left<=right;i++){
        sum-=cardPoints[--left];
        sum+=cardPoints[right--];
        maxSum = Math.max(maxSum,sum);

      }
      return maxSum;
    }
}

//   int sum1=0,sum2=0;
//         for(int i=0;i<cardPoints.length-k-1;i++){
//             sum1+=cardPoints[i];
//         }
//         for(int i=cardPoints.length-1;i>cardPoints.length-k-1;i--){
//             sum2+=cardPoints[i];
//         }
//         return Math.max(sum1,sum2);
