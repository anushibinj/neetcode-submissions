class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numMap = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            numMap.put(nums[i], i);
        }
        int idx1 = -1;
        for(int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if(numMap.containsKey(diff)) {
                if (numMap.get(diff) == i) continue;
                return new int[]{i, numMap.get(diff)};
            }
        }
        return new int[]{};
    }
}
