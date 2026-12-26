class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set = new TreeSet<>();

        for(int i : bulbs) {
            if(set.contains(i)) {
                set.remove(i);
            }else {
                set.add(i);
            }
        }

        List<Integer> l = new ArrayList(set);

        return l;
    }
}