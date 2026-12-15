class Solution {
    public boolean canJump(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            int possibleJumps = nums[i];
            if (possibleJumps == 0) {
                if (i == nums.length - 1)
                    return true; // we are on the last cell with 0
                if (i < nums.length - 1)
                    return false; // we are on any non-last cell with 0
            }
            int max = Integer.MIN_VALUE;
            int possibleNextI = 0;
            while (possibleJumps > 0) {
                if (i + possibleJumps >= nums.length)
                    return true; // we are already past the array. exit early.
                if (max < nums[i + possibleJumps] + possibleJumps) {
                    max = nums[i + possibleJumps] + possibleJumps;
                    possibleNextI = i + possibleJumps;
                }
                possibleJumps--;
            }
            i = possibleNextI;
        }
        return false;
    }
}
