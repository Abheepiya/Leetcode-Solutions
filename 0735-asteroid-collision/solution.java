class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for(int ast: asteroids){
            boolean exploded = false;
            int cur = ast;
            while(!st.isEmpty() && st.peek()>0 && cur<0){
                // there is a mismatch
                int top = st.pop();
                if(Math.abs(top) == Math.abs(cur)){
                    exploded = true;
                    break;
                }
                else if(Math.abs(top) > Math.abs(cur)){
                    cur = top;
                }
            }
            if(!exploded){
                st.push(cur);
            }
        }
        int res[] = new int[st.size()];
        for(int i=st.size()-1;i>=0;i--){
            res[i] = st.pop();
        }
        return res;
    }
}

// int newElement = Math.max(Math.abs(top), Math.abs(asteroids[i]));
// newElement = newElement == Math.abs(top)? top : asteroids[i];
/*
    for(int i = asteroids.length-1; i>=0; i--){
            if(st.isEmpty()){
                st.push(asteroids[i]);
                continue;
            } 
            // mismatch direction
            if(st.peek()<0 && asteroids[i]>0){
                // same number -> 2 also gone
                if(Math.abs(st.peek()) == Math.abs(asteroids[i])){
                    st.pop();
                }
                // not same
                else {
                    // pop it
                    int top = st.pop();
                    if(Math.abs(top)>Math.abs(asteroids[i])){
                        st.push(top);
                    } else {
                        st.push(asteroids[i]);
                    }
                }
            } 
            // no mismatch
            else {
                st.push(asteroids[i]);
            }
        }

        ArrayList<Integer> list  = new ArrayList<>();
        // stack is not empty still possiblity of collision
        while(!st.isEmpty()){
            // pop it
            int temp = st.pop();
            if(st.isEmpty()){
                list.add(temp);
            } 
             // mismatch direction
            else if(st.peek()>0 && temp<0){
                // same number -> 2 also gone
                if(Math.abs(st.peek()) == Math.abs(temp)){
                    st.pop();
                }
                // not same
                else {
                    // pop it
                    int top = st.pop();
                    if(Math.abs(top)>Math.abs(temp)){
                        st.push(top);
                    } else {
                        st.push(temp);
                    }
                }
            } 
            // no mismatch add this to the result
            else {
                if(!st.isEmpty() && st.peek()<0 && temp>0) continue;
                list.add(temp);
            }
        }
*/
