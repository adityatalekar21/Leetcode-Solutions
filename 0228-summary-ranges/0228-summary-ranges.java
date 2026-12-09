
class Solution {
    public List<String> summaryRanges(int[] nums) {

        List<String> result = new ArrayList<>();

        if (nums.length == 0) {
            return result;
        }

        int a = 0;

        for (int b = 1; b <= nums.length; b++) {

            if (b < nums.length && nums[b] == nums[b - 1] + 1) {
                continue;
            }

            if (a == b - 1) {
                result.add(String.valueOf(nums[a]));
            } else {
                result.add(nums[a] + "->" + nums[b - 1]);
            }

            a = b;
        }

        return result;
    }
}
