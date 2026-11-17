class Solution(object):
    def intersection(self, nums1, nums2):
        """
        :type nums1: List[int]
        :type nums2: List[int]
        :rtype: List[int]
        """
        # l1 = len(nums1)
        # l2 = len(nums2)

        # if l2>l1: return self.intersection(nums2, nums1)

        # l = []
        # s = set()
        # for n in nums1:
        #     s.add(n)
        # for n in nums2:
        #     if n in s:
        #         l.append(n)
        #         s.remove(n)

        # return l
        return list(set(nums1) & set(nums2))
