class Solution(object):
    def checkString(self, s):
        """
        :type s: str
        :rtype: bool
        """
        sawB = False
        for c in s:
            if c == 'a' and sawB:
                return False
            if c == 'b':
                sawB = True
        
        return True
        
