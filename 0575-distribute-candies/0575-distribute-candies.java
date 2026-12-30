class Solution {
    public int distributeCandies(int[] goliType) {
        HashSet<Integer> set = new HashSet<>();
        for (int i : goliType) {
            set.add(i);
        }

        return Math.min(set.size(), goliType.length / 2);

    }
}