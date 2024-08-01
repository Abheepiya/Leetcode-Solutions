class Solution {
    public int countSeniors(String[] details) {
        int count=0;
        /*
        for(String d:details){
            char char1 = d.charAt(11);
            char char2 = d.charAt(12);

            // Concatenate the characters to form a string
            String ageString = String.valueOf(char1) + char2;
            // one to string then concate other char = string

            // Parse the concatenated string to an integer
            int age = Integer.parseInt(ageString);
            if(age>60) count++;
        }
        */
        for(String detail:details){
            int digit1=detail.charAt(11)-'0';//ascii conversion when + / - used
            int digit2=detail.charAt(12)-'0';
            int age=digit1*10+digit2;
            if(age>60) count++;
        }
        return count;
    }
}
