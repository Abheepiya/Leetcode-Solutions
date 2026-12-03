class Solution(object):
    def longestPalindrome(self, s):
        """
        :type s: str
        :rtype: str
        """
        start = 0
        end = 0
        
        for i in range(len(s)):
            # disperse from middle, both as even and odd

            # if it is odd, single element is mid
            l,r = i,i
            while l>=0 and r<len(s) and s[l] == s[r]:
                if (r-l) > (end-start):
                    start = l
                    end = r

                l-=1
                r+=1

            # if it is even, 2 elements are mid
            l,r = i,i+1
            while l>=0 and r<len(s) and s[l] == s[r]:
                if (r-l) > (end-start):
                    start = l
                    end = r

                l-=1
                r+=1
            

        # # m = float('-inf')
        # for i in range(0, len(s)-1):
        #     for j in range(i+1,len(s)):
        #         # substring
        #         l = i
        #         r = j
        #         while r>l:
        #             if s[r] != s[l]:
        #                 break
        #             l+=1
        #             r-=1
        #         # if r<=l and m<j-i+1:
        #         if r<=l and end-start<j-i:
        #             start = i
        #             end = j
        #             # m = j-i+1
        
        return s[start:end+1]




        
