class Solution:
    def helper(self, r):
        if r == 0:
            return [1]
        elif r == 1:
            return [1,1]

        prev_row = self.helper(r-1)
        new_row = []
        for i in range (r+1):
            if i == 0 or i == r:
                new_row.append(1)
            else:
                new_row.append(prev_row[i-1] + prev_row[i])
        return new_row

    def getRow(self, rowIndex: int) -> list[int]:
        # row index row in pt have to return

        # return self.helper(rowIndex)

        # final = [1]
        # row
        # for r in range (1, rowIndex + 1):
        #     temp = [1] * (r+1) # for each row +1 times the 1 comes

        #     for c in range(1, r):
        #         temp[c] = final[c-1]+final[c]
            
        #     final = temp


        final = [1] * (rowIndex + 1)
        for r in range(1,rowIndex+1):
            # we want prev value so shouldnt be overriden hence come from back
            for c in range(r-1, 0, -1):
                final[c] += final[c-1]

        return final
        
