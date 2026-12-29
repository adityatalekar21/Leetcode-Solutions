class Solution {
    public int minMoves(int[] nums) {
        int max = 0;
        for(int i : nums){
            max = Math.max(max , i);

        }
        int minimalTotal = 0;
        for(int j : nums){
        minimalTotal += max - j; 
        }
        return minimalTotal;
    }
}