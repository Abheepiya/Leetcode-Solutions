class Solution {
    public String addBinary(String a, String b) {
        // carry concept
        StringBuilder str = new StringBuilder();
        int i = 0;
        int carry =0;
        while(i<a.length() || i<b.length()){
            int c1 = i<a.length()? a.charAt(a.length()-1-i)-'0':0;
            int c2 = i<b.length()? b.charAt(b.length()-1-i)-'0':0;

            int sum = c1 + c2 + carry;
            str.insert(0,(char)((sum%2)+'0'));
            carry = sum/2;
            i++;
        }
       
        if(carry==1) str.insert(0,'1');
        return str.toString();
    }
}

/*
if(!(c1==1 && c2==1)) {
                str.insert(0,(char)c1|c2|carry);
                carry=0;
            }
            else if(c1==1 && c2==1){
                if(carry==1){
                    str.insert(0,'1');
                }
                else {
                    str.insert(0,'0');
                }
                carry=1;
            }
 while(i<a.length()){
            int c = a.charAt(a.length() - 1 - i) - '0';
            if(c==1&&carry==1) str.insert(0,'0');
            else{
                str.insert(0, c);
                carry=0;
            }
            
            i++;
        }
          while(i<b.length()){
             int c = b.charAt(b.length() - 1 - i) - '0';
            if(c==1&&carry==1) str.insert(0,'0');
            else{
                str.insert(0, c);
                carry=0;
            }
            i++;
        }*/
