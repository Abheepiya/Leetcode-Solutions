class Solution(object):
    def wiggleMaxLength(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        if len(nums) == 1: 
            return 1
        i = 0
        j = 1
        s = 0
        count = 0
        while(j<len(nums)):
            temp = 0
            if nums[j] - nums[i] < 0:
                temp = -1
            elif nums[j] - nums[i] > 0:
                temp = 1
            # if temp!=0 and s != temp:
            #     count+=1
            #     s = temp
            #     i = j
            if temp != 0:
                if s != temp:
                    count += 1
                    s = temp
                i = j
            
            j+=1
        return count + 1
        
