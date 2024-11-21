class Solution {
    public String reverseWords(String s) {

        // ************* string = stack ****************

        // add letter by letter to form word until u find a space
        // when a space is found add that word to stack re assign the temp word to empty
        // repeat until whole string is covered

        // after that pop elements from top of stack and assign it in a new string variable
        // upon each pop add a space do not add space if it is last one in stack

        // Stack<String> st = new Stack<String>();
        StringBuilder temp = new StringBuilder();
        StringBuilder ans = new StringBuilder();

        // for (int i=0;i<s.length();i++){
        //     char strChar = s.charAt(i);
        //     if(strChar!=' '){
        //         temp.append(strChar);
        //     }
        //     else if(temp.length()>0) {
        //         st.push(temp.toString());
        //         temp.setLength(0);
        //     }
        // }
        // // last word 
        //  if (temp.length() > 0) {
        //     st.push(temp.toString());
        // }
        // // until last
        // while(!st.isEmpty()){
        //     ans.append(st.pop());
        //     if(!st.isEmpty()) ans.append(" ");
        // }


        // make the string reverse on spot
        for(int i=0;i<s.length();i++){
            char strChar = s.charAt(i);
            if(strChar!=' '){
                temp.append(strChar);
            }
            else if(temp.length()>0){
                // if there is a word before this word then add space in between
                if(ans.length()>0){
                    // ans.append(temp.toString()+" "+ans);
                    ans.insert(0, " "); // Add a space before the word
                }
                // only one word/starting word
                // else {
                //     ans.append(temp.toString());
                // }
                ans.insert(0,temp.toString());
                temp.setLength(0);
            }
        }

        // if some more word is left
        if(temp.length()>0){
            if(ans.length()>0){
             ans.insert(0," ");
            }
            // only one word
           ans.insert(0,temp.toString());
            temp.setLength(0);
        }
        return ans.toString();
    }
}

 // boolean blanck = false;
   // for(int i=0;i<s.length();i++){
        //     char strChar = s.charAt(i);
        //     // its a char in between after space
        //     if(!(strChar == ' ') && blanck && !(ans.length() == 0)){
        //         ans.append(" ");
        //         ans.append(strChar);
        //         blanck = false;
        //     }
        //     // start and preceding char in word
        //     else if(!(strChar== ' ') && !blanck){
        //         ans.append(strChar);
        //     }

        //     // else if it is blanck then set the blank
        //     else if(strChar== ' '&&!(ans.length() == 0)) blanck = true;

        // }
        // String filteredString = ans.reverse().toString();
        // return filteredString;
