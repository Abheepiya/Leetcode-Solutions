class Solution:
    def secondHighest(self, s: str) -> int:
        largest = -1
        second_largest = -1

        for c in s:
            if '0'<=c<='9':
                if int(c) > largest:
                    second_largest = largest
                    largest = int(c)
                elif int(c) < largest and int(c) > second_largest:
                    second_largest = int(c)

        return second_largest

        
