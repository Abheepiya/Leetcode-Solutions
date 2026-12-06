class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        temp = set()
        l = 0
        r = 0
        count = 0

        while r<len(s):
            while temp and s[r] in temp:
                temp.remove(s[l])
                l+=1

            count = max(count, r-l+1)
            temp.add(s[r])
            r+=1

        return count
