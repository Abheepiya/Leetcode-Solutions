class Solution(object):
    def longestConsecutive(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        if len(nums) == 0: return 0
        list.sort(nums)
        m = 0
        c = 1
        prev = nums[0]
        for num in nums:
            if num - prev == 1: 
                c+=1
            elif num-prev>1:
                c = 1
            prev = num
            m = max(m, c)

        return m

        
