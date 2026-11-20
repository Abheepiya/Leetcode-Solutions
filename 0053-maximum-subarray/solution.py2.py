class Solution(object):
    def maxSubArray(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        # principle is more the numbers more the sum but since it has neg number we might neeed to break
        maximum = float('-inf')
        current_sum = 0

        for num in nums:
            current_sum += num

            maximum = max(current_sum, maximum)

            if current_sum<0:
                current_sum = 0
        
        return maximum

#    MIN_INT_32 = -2**31       # -2,147,483,648
#         MAX_INT_32 = 2**31 - 1    #  2,147,483,647

#         l = 0
#         r = 0
#         # max = float('-inf')
#         maximum = MIN_INT_32
#         sum = 0

#         while r<len(nums):
#             temp = sum
#             temp += nums[r]
#             if(temp<sum):
#                 l = r
#                 sum = nums[r]
#             else:
#                 sum += nums[r]
#                 maximum = max(maximum,sum)
#             r+=1    
