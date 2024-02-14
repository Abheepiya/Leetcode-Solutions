#include <stdio.h>
#include <math.h>
bool isPalindrome(int x) {
  if(x<0||(x!=0&&x%10==0))
    return false;
    long long reversed=0;
    int original=x;
    while(x!=0){
        reversed=x%10+reversed*10;
        x=x/10;
    }
   
return original==reversed;
}
