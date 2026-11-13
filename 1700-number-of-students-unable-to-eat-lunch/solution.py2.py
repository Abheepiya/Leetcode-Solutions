from collections import Counter
class Solution(object):
    def countStudents(self, students, sandwiches):
        """
        :type students: List[int]
        :type sandwiches: List[int]
        :rtype: int
        """
        studCount = Counter(students)
        n = len(sandwiches)
        for i in range (n):
            if(studCount[sandwiches[i]] == 0): break
            studCount[sandwiches[i]]-=1
        else:
            i = n
        
        return n - i
        
