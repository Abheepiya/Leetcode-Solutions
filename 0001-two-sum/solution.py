class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        d = {}

        for i, n in enumerate(nums):
            complement = target - n

            if d and complement in d:
                    return [d[complement],i]

            d[n] = i

        return [0,0]
        
