class Solution {
    public int repeatedStringMatch(String a, String b) {
      // first append until assumption is possibly true(can be substring)
      StringBuilder str = new StringBuilder(a);
      int count = 1;
      while(str.length()<b.length()){
        str.append(a);
        count++;
      }

      // once length is met check whether b is in it
      if(str.toString().contains(b)) return count;
      // may be add one more could work out
      str.append(a);
      if(str.toString().contains(b)) return count + 1;
      return -1;
    }
}

/*
  // b sould come inside a
        if(a.length()>b.length() && !a.contains(b)) return -1;
        else if(a.length()>b.length() && a.contains(b)) return 1;
        else if(!b.contains(a)) return -1;
        // append until got but wait what is totally diff left and right in b
        // all char from b shuld be in a

        Set<Character> set = new HashSet<>();
        for(Character c: a.toCharArray()){
            set.add(c);
        }

        for(Character c: b.toCharArray()){
            if(!set.contains(c)){
                return -1;
            }
        }

        StringBuilder str = new StringBuilder(a);
        int count = 1;
        while(!str.toString().contains(b)){
            str.append(a);
            count++;
        }
        return count;
*/        
