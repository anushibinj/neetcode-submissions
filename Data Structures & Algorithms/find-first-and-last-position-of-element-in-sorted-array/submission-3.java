class Solution {
    public int[] searchRange(int[] nums, int target) {
        if(nums.length <= 0) return new int[]{-1, -1};
        // find the limits within which the number exists
        int l = 0;
        int r = nums.length - 1;
        int mid = -1;
        boolean found = false;
        while(l <= r) {
            mid = l + (r - l) / 2;
            if(nums[mid] == target) {
                found = true;
                break;
            }
            if(target > nums[mid]) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        if(!found || mid < 0) return new int[]{-1, -1};
        l = mid;
        while(l > 0 && nums[l - 1] == target) {
            l--;
        }
        r = mid;
        while(r < nums.length - 1 && nums[r + 1] == target) {
            r++;
        }
        return new int[]{l, r};
    }
}