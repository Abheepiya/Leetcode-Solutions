from collections import Counter
class Solution(object):
    def countStudents(self, students, sandwiches):
        """
        :type students: List[int]
        :type sandwiches: List[int]
        :rtype: int
        """
        # studCount = Counter(students)
        # n = len(sandwiches)
        # for i in range (n):
        #     if(studCount[sandwiches[i]] == 0): break
        #     studCount[sandwiches[i]]-=1
        # else:
        #     i = n
        
        # return n - i

        stud = [0, 0]

        for st in students: stud[st]+=1

        for sa in sandwiches:
            if stud[sa] == 0: break
            stud[sa] -= 1

        return stud[0] + stud[1]
        

        
