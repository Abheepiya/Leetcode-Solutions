class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> s = new HashSet<>();

        for(int b: bulbs){
            if(!s.contains(b))
                s.add(b);
            else
                s.remove(b);
        }

        return s.stream().sorted().toList();
    }
}
