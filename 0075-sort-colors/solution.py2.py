class Solution(object):
    def sortColors(self, nums):
        """
        :type nums: List[int]
        :rtype: None Do not return anything, modify nums in-place instead.
        """
        for i in range(0,len(nums)):
            m = i
            for j in range (i+1, len(nums)):
                if nums[m]>nums[j]: 
                    m = j
            nums[i], nums[m] = nums[m], nums[i]
        
