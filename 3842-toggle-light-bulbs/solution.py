class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        on = set()

        for num in bulbs:
            if num not in on:
                on.add(num)
            else:
                on.remove(num)
        
        return sorted(on)
        
