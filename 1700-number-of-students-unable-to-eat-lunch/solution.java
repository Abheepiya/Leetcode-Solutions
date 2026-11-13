class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        // snadwiches is stack
        // students is queue

        // instead of using a queue i think we could use pointer
        // modify it to -1 if that person ate
        // go until sand > sandwiches.length and in end of a ieration check wether sand == stud if yes then move the sand ++ unable++
        // two loops is fine outer is sandwiches inner is student, after comming back of that loop ate?

        int n = students.length;
        // int count = 0;
        int sa=0;
        for(;sa<n;sa++){
            boolean ate = false;
            for(int st=0;st<n;st++){
                if(students[st] == -1) continue;
                if(students[st] == sandwiches[sa]){
                    ate = true;
                    students[st] = -1;
                    break;
                }
            }
            if(!ate) break;
        }
        // for(int i=0;i<n;i++) {
        //     if(students[i]!=-1) count++;
        // }
        // return count;
        return n-sa;
    }
}
