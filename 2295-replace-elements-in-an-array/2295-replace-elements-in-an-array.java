class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int i = 0;
        for(int num : nums){
            map.put(num , i);
            i++;
        }

        for(int[] inner : operations){
            int pair1 = inner[0];
            int pair2 = inner[1];

            int replace = map.get(pair1);
            nums[replace] = pair2;

              map.remove(pair1);
              map.put(pair2, replace);
        }
        return nums;
    }
}