#include <stdio.h>
#include <math.h>
bool isPalindrome(int x) {
  if(x<0||(x!=0&&x%10==0))
    return false;
    int mod;
    long long reversed=0;
    int temp=x;
    while(temp){
        mod=temp%10;
        reversed=reversed*10+mod;
        temp=temp/10;
    }
   
return x==reversed;
}
