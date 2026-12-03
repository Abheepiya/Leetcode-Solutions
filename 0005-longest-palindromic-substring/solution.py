class Solution(object):
    def longestPalindrome(self, s):
        """
        :type s: str
        :rtype: str
        """
        start = 0
        end = 0

        def expand(l, r):
            nonlocal start, end

            while l>=0 and r<len(s) and s[l] == s[r]:
                if (r-l) > (end-start):
                    start = l
                    end = r

                l-=1
                r+=1
        
        for i in range(len(s)):
            # disperse from middle, both as even and odd

            # if it is odd, single element is mid
            expand(i,i)

            # if it is even, 2 elements are mid
            expand(i,i+1)
        
        return s[start:end+1]




        
