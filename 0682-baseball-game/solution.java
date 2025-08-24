class Solution {
    public int calPoints(String[] operations) {
        // int -> record (like push)
        // sum of prev 2 -> + (track prev, either can use array or stack)
        // D double of prev (track -> stack/list)
        // C remove prev score (like pop)

        // last return sum of record

        //operations[i] is "C", "D", "+", or a string representing an integer in range

        Stack<Integer> st = new Stack<>();
        for(String c: operations){
            if(c.equals("C")){
                // pop
                if(!st.isEmpty()) st.pop();
            } else if (c.equals("D")){
                // double prev
                if(!st.isEmpty()){
                    int newRecord = st.peek() * 2;
                    st.push(newRecord);
                }
            } else if (c.equals("+")){
                if(!st.isEmpty() && st.size()>=2){
                    int top1 = st.pop();
                    int newRecord = st.peek() + top1;
                    st.push(top1);
                    st.push(newRecord);
                }
            } else {
                st.push(Integer.valueOf(c));
            }
        }
        int sum = 0;
        while(!st.isEmpty()){
            sum+=st.pop();
        }

        return sum;
    }
}
