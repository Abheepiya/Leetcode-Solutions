class Solution {
    public String[] findWords(String[] words) {
        // isInwhichrow
        String row1 = "qwertyuiop";
        String row2 = "asdfghjkl";
        String row3 = "zxcvbnm";

        ArrayList<String> result = new ArrayList<>();

        // for each char in word check if they fall to same row if they dont skip
        // if they do add to that list return list with most size
        /*
        for(String str:words){
            int i=0;
            int row = -1;
            String lower = str.toLowerCase();
            for(;i<lower.length();i++){
                char c = lower.charAt(i);
                if(row1.indexOf(c) != -1){
                    if(row==-1){
                        row = 1;
                    } else if(row != 1) break;
                } else if(row2.indexOf(c) != -1){
                    if(row==-1){
                        row = 2;
                    } else if(row != 2) break;
                } else if(row3.indexOf(c) != -1){
                    if(row==-1){
                        row = 3;
                    } else if(row != 3) break;
                }
            }
            if(i==str.length()){
                result.add(str);
            }
        }
        */
        for(String str:words){
            boolean isValid=true;
            int row = -1;
            String lower = str.toLowerCase();
            for(int i = 0;i<lower.length();i++){
                int currentRow;
                char c = lower.charAt(i);

                if(row1.indexOf(c) != -1) currentRow = 1;
                else if(row2.indexOf(c) != -1) currentRow = 2;
                else currentRow = 3;

                if(row == -1) row = currentRow;
                else if (row != currentRow) {
                    isValid = false;
                    break;
                }
            }
            if(isValid){
                result.add(str);
            }
        }
        return result.toArray(new String[0]);
    }
}
