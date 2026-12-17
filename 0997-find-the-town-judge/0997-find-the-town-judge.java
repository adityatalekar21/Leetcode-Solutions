class Solution {
    public int findJudge(int n, int[][] trust) {
        HashSet<Integer> set = new HashSet<>();
        int [] arr = new int[n + 1];

        for (int i = 0; i < trust.length; i++) {
            int inner = trust[i][0];
            int trusted = trust[i][1];
            set.add(inner);
            arr[trusted]++;

        }
        for (int i = 1; i <= n; i++) {
            if (!set.contains(i)  && arr[i] == n - 1) {
                return i;
            }
        }
        return -1;
    }
}