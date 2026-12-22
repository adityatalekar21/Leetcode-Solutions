  class Solution {
    public long maximumTripletValue(int[] nums) {
        int prefix_max[] = new int[nums.length];
        int suffix_max[] = new int[nums.length];

        prefix_max[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            prefix_max[i] = Math.max(prefix_max[i - 1], nums[i]);
        }

        suffix_max[nums.length - 1] = nums[nums.length - 1];

        for (int i = nums.length - 2; i >= 0; i--) {
            suffix_max[i] = Math.max(suffix_max[i + 1], nums[i]);
        }

        long max = 0;

        for (int j = 1; j < nums.length - 1; j++) {
            long value = (long)(prefix_max[j - 1] - nums[j]) * suffix_max[j + 1];

            max = Math.max(max, value);
        }

        return max;
    }
}

