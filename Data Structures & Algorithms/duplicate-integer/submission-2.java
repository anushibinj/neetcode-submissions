class Solution {
    public boolean hasDuplicate(int[] nums) {
        return Arrays.stream(nums).parallel().distinct().count() != nums.length;
    }
}