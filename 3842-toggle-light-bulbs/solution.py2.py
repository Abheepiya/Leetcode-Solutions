class Solution(object):
    def toggleLightBulbs(self, bulbs):
        """
        :type bulbs: List[int]
        :rtype: List[int]
        """
        map = {}

        for num in bulbs:
            if num in map:
                map[num] = 1 if map[num] == 0 else 0
            else:
                map[num] = 1
        
        lighted_bulbs = []

        for key,val in map.items():
            if val == 1 and key not in lighted_bulbs:
                lighted_bulbs.append(key)
        
        return sorted(lighted_bulbs)
