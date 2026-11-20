class Solution(object):
    def longestConsecutive(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        if len(nums) == 0: return 0
        # list.sort(nums)
        # m = 0
        # c = 1
        # prev = nums[0]
        # for num in nums:
        #     if num - prev == 1: 
        #         c+=1
        #     elif num-prev>1:
        #         c = 1
        #     prev = num
        #     m = max(m, c)

        # return m

        s = set(nums)

        # for num in nums: s.add(num)

        m = float('-inf')

        # for num in nums:
        for num in s:
            # j = 0
            count = 1
            
            if num - 1 not in s:
                # while(j<len(nums) and num+j in s):
                while num + count in s:
                    count += 1
                    # j += 1

            m = max(m,count)
        
        return m

        
