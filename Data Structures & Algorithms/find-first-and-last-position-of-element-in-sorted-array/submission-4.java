class Solution {
    public int[] searchRange(int[] nums, int target) {
        if(nums.length <= 0) return new int[]{-1, -1};
        int left = binarySearch(nums, target, true);
        int right = binarySearch(nums, target, false);
        return new int[]{left, right};
    }

    private int binarySearch(int[] nums, int target, boolean leftBias) {
        int result = -1;
        int l = 0;
        int r = nums.length - 1;
        while(l <= r) {
            int mid = r - (r - l) / 2;
            if(nums[mid] == target) {
                result = mid;
                if(leftBias) r = mid - 1;
                else l = mid + 1;
            } else {
                if(nums[mid] > target) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }
        }
        return result;
    }
}