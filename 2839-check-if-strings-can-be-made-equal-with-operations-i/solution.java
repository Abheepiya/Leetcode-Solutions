class Solution {
    private void swap(char[]c, int i,int j){
        char t = c[i];
        c[i] = c[j];
        c[j] = t;
    }
    public boolean canBeEqual(String s1, String s2) {
        if(s1.equals(s2)) return true;
        char c1[] = s1.toCharArray();
        // char c2[] = s2.toCharArray();
        //3 condition
        swap(c1,0,2);
        if(new String(c1).equals(s2)){
            return true;
        }
        else    swap(c1,0,2);
        swap(c1,1,3);
        if(new String(c1).equals(s2)){
            return true;
        }
        else    swap(c1,1,3);
        swap(c1,1,3);
        swap(c1,0,2);
if(new String(c1).equals(s2)){
            return true;
        }
        return false;
    }
}
