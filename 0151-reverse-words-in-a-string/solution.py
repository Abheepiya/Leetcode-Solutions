class Solution:
    def reverseWords(self, s: str) -> str:

        l = s.split()
        return " ".join(l[::-1])

        # stack = []
        # # can do this as list, when c is empty char then join the temp: "".join(temp) and append it to stack
        # temp = ""
        # for c in s:
        #     if c==' ' and temp:
        #         stack.append(temp)
        #         temp=""
        #     elif c!=' ':
        #         temp+=c
        
        # if temp:
        #     # if stack:
        #     #     stack.append(' ')
        #     stack.append(temp)
        #     temp=""

        # list.reverse(stack)
        
        # return " ".join(stack)


        
