
class Solution {
    public int minMoves(int[] nums) {
        int min = nums[0];
        for(int i : nums){
            min = Math.min(min , i);

        }
        int minimalTotal = 0;
        for(int j : nums){
        minimalTotal +=  j - min; 
        }
        return minimalTotal;
    }
}