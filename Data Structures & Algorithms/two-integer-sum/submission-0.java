class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if(map.containsKey(target - nums[i])) {
                int[] x = {map.get(target - nums[i]), i};
                return x;
            }
            map.put(nums[i], i);
        }
        int[] x = {0,0};
        return x;
    }
}
