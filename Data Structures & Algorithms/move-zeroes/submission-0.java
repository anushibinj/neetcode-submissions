class Solution {
    public void moveZeroes(int[] nums) {
        int lastZero = -1;
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 0) {
                lastZero = i;
                break;
            }
        }
        if(lastZero == -1) return; // nothing to sort coz there's no zeroes
        int right = lastZero + 1;
        while(right < nums.length) {
            if(nums[right] != 0) {
                nums[lastZero] = nums[right];
                nums[right] = 0;
                lastZero++;
            }
            right++;
        }
    }
}