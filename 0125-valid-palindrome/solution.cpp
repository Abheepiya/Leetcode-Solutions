#include<bits/stdc++.h>
class Solution {
public:
    bool isPalindrome(string s) {
        vector<char>str;
        int count=0;
        for(int i=0;i<s.length();i++){
            if(isdigit(s[i])||isalpha(s[i])&&s[i]!=' '){
                str.push_back(tolower(s[i]));
            }
        }
        for(int i=0;i<str.size()/2;i++){
            if(str[i]==str[str.size()-1-i]){
                count++;
            }
        }
        return count==str.size()/2;
    }

};
