class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set = new HashSet<>();
        for(int i : bulbs){
            if(!set.contains(i)){
                set.add(i);
            }else{
                set.remove(i);
            }
        }
        return set.stream().sorted().toList();
    }
}