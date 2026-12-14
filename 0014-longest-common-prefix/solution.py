class Solution:
    def longestCommonPrefix(self, strs: list[str]) -> str:
        # based on alphabet how to do comparator
        strings = sorted(strs)

        first = strings[0]
        # last = strings[len(strings)-1]
        last = strings[-1]

        for i in range(len(first)):
            if i>=len(last) or first[i] != last[i]:
                # return first.substring(0,i)
                return first[:i]

        return first
        
