class Solution:
    def maxSlidingWindow(self, nums: list[int], k: int) -> list[int]:
        n = len(nums)
        ans = []

        q = deque()

        for i in range(n):
            # out of window then remove item from the left
            if(q and q[0] <= i-k):
                q.popleft()
            
            # add it in desc order
            while(q and nums[q[-1]]<=nums[i]):
                q.pop()

            # add the item after validation
            q.append(i)

            # for a valid window add max(front) to ans i.e first till k it is not later everytime it is
            if i >= k-1:
                ans.append(nums[q[0]])

        return ans
