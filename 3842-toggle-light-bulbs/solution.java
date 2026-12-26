class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // Set<Integer> s = new HashSet<>();
        Set<Integer> s = new TreeSet<>();

        for(int b: bulbs){
            if(!s.contains(b))
                s.add(b);
            else
                s.remove(b);
        }

        // return s.stream().sorted().toList();
        // return s.stream().toList();
        return new ArrayList(s);
    }
}
