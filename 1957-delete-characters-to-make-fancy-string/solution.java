class Solution {
    public String makeFancyString(String s) {
        // String finalString="";
        StringBuilder finalString = new StringBuilder();
        int con=0;
        char prev=s.charAt(0);
        // finalString+=prev;
        finalString.append(prev);
        for(int i =1 ;i<s.length();i++){
            if(s.charAt(i)==prev) con++;
            else con=0;
            // not equal to because 1st one is not considered in count
            if(con<2) {
                // finalString+=s.charAt(i);
                 finalString.append(s.charAt(i)); 
            } 
            // else con=0; -> more than three also can be there so cant
            prev=s.charAt(i);
        }
        // return finalString;
        return finalString.toString();
    }
}
